package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveSelectRoomForLuckMoneyUI;", "Lcom/tencent/mm/ui/contact/MMBaseSelectContactUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderLiveSelectRoomForLuckMoneyUI extends MMBaseSelectContactUI {
    public static final /* synthetic */ int G = 0;
    public MultiSelectContactView D;
    public final HashSet E = new HashSet();
    public int F;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            kotlin.jvm.internal.m0.a(this.E).remove(str);
            S6().notifyDataSetChanged();
            o7();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.z4 Q6() {
        od2.c8 c8Var = new od2.c8(this, null, true, false);
        c8Var.f194114f = true;
        return c8Var;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.n4 R6() {
        return new od2.d8(this, null, true);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131075};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        String string = getContext().getString(R.string.ecg);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        com.tencent.mm.ui.contact.item.a aVar;
        com.tencent.mm.storage.d3 d3Var;
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSelectRoomForLuckMoneyUI", "offsetPosition is Smaller than 0, offsetPosition=%d | position=%s", Integer.valueOf(headerViewsCount), Integer.valueOf(i16));
            return;
        }
        com.tencent.mm.ui.contact.item.d item = S6().getItem(headerViewsCount);
        if (item == null || !(item instanceof com.tencent.mm.ui.contact.item.a) || (d3Var = (aVar = (com.tencent.mm.ui.contact.item.a) item).A) == null || d3Var.L0() == 1) {
            return;
        }
        com.tencent.mm.storage.d3 d3Var2 = aVar.A;
        kotlin.jvm.internal.o.d(d3Var2);
        String strH1 = d3Var2.h1();
        if (strH1 == null) {
            strH1 = "";
        }
        P6();
        HashSet hashSet = this.E;
        if (hashSet.contains(strH1)) {
            hashSet.remove(strH1);
            this.f193526i.d(strH1);
        } else if (hashSet.size() < this.F) {
            hashSet.add(strH1);
            this.f193526i.d(strH1);
        }
        P6();
        this.f193524g.notifyDataSetChanged();
        o7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.F = getIntent().getIntExtra("KEY_LUCKY_MONEY_CHAT_ROOM_MAX_COUNT", 0);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_LUCKY_MONEY_CHAT_ROOM_USERNAME");
        HashSet hashSet = this.E;
        hashSet.clear();
        if (stringArrayListExtra != null) {
            for (String str : stringArrayListExtra) {
                if (!(str == null || str.length() == 0)) {
                    hashSet.add(str);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSelectRoomForLuckMoneyUI", "initData maxRoomCount:" + this.F + ",selectUserSet size:" + hashSet.size(), null);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ayw;
    }

    public final void o7() {
        HashSet hashSet = this.E;
        if (hashSet == null || hashSet.isEmpty()) {
            updateOptionMenuText(1, getString(R.string.eh7));
        } else {
            updateOptionMenuText(1, getContext().getResources().getString(R.string.eh8, Integer.valueOf(hashSet.size())));
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        addTextOptionMenu(1, getString(R.string.eh7), new lc(this), null, com.tencent.mm.ui.xa.FINDER_LIVE);
        o7();
        this.D = (MultiSelectContactView) findViewById(R.id.cek);
        this.f193526i.e(new ArrayList(this.E));
        if (getMMSubTitle() != null) {
            setMMSubTitle(getString(R.string.ecf));
        }
        MultiSelectContactView multiSelectContactView = this.D;
        if (multiSelectContactView != null) {
            multiSelectContactView.post(new mc(this));
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        if (dVar == null || !dVar.d() || dVar.f193927r == null) {
            return false;
        }
        HashSet hashSet = this.E;
        ArrayList arrayList = new ArrayList();
        for (Object obj : hashSet) {
            if (com.tencent.mm.sdk.platformtools.x8.D0((String) obj, dVar.f193927r)) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }
}
