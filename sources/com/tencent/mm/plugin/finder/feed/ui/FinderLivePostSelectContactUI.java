package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import wq4.s62;
import wq4.wl5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLivePostSelectContactUI;", "Lcom/tencent/mm/ui/contact/MMBaseSelectContactUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderLivePostSelectContactUI extends MMBaseSelectContactUI {
    public static final /* synthetic */ int P = 0;

    /* renamed from: J, reason: collision with root package name */
    public int f103612J;
    public int N;
    public final ArrayList D = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final ArrayList F = new ArrayList();
    public final ArrayList G = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ArrayList M = new ArrayList();

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            ArrayList arrayList = this.H;
            ph5.h0.A(arrayList, new qb(str));
            ArrayList arrayList2 = this.F;
            ph5.h0.A(arrayList2, new rb(str));
            ArrayList arrayList3 = this.D;
            ph5.h0.A(arrayList3, new sb(str));
            S6().notifyDataSetChanged();
            o7();
            n7();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "select_contact_step2-2,onSelectChange selectRoom:" + arrayList2 + ", selectUser:" + arrayList + ", selectAllContact:" + arrayList3, null);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.z4 Q6() {
        return new od2.g6(this, null, true, false);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.n4 R6() {
        return new od2.k6(this, null, true);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131075, 131072};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        String string = getString(R.string.ekg);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        com.tencent.mm.ui.contact.item.a aVar;
        com.tencent.mm.storage.d3 d3Var;
        String str;
        Object[] objArr;
        Object[] objArr2;
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "offsetPosition is Smaller than 0, offsetPosition=%d | position=%s", Integer.valueOf(headerViewsCount), Integer.valueOf(i16));
            return;
        }
        com.tencent.mm.ui.contact.item.d item = S6().getItem(headerViewsCount);
        if (item == null || !(item instanceof com.tencent.mm.ui.contact.item.a) || (d3Var = (aVar = (com.tencent.mm.ui.contact.item.a) item).A) == null || d3Var.L0() == 1) {
            return;
        }
        if (m5(item)) {
            if (this.K.contains(aVar.f193927r)) {
                tw4.u7.i(this, getString(R.string.ehb), R.raw.icons_filled_error);
                return;
            }
            return;
        }
        com.tencent.mm.storage.d3 d3Var2 = aVar.A;
        boolean zE4 = com.tencent.mm.storage.d3.E4(d3Var2.h1());
        ArrayList arrayList = this.D;
        ArrayList arrayList2 = this.G;
        ArrayList arrayList3 = this.F;
        ArrayList arrayList4 = this.H;
        if (zE4) {
            String strH1 = d3Var2.h1();
            str = strH1 != null ? strH1 : "";
            d3Var2.S0();
            P6();
            this.f193526i.d(str);
            if (arrayList3.contains(str)) {
                arrayList3.remove(str);
                ah0.v.a0(arrayList2, new tb(str));
                objArr2 = null;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "remove room:" + ((Object) d3Var2.C2) + ',' + arrayList3, null);
            } else {
                arrayList3.add(str);
                wl5 wl5Var = new wl5();
                wl5Var.set(0, str);
                String strH12 = d3Var2.h1();
                if (!(strH12 == null || strH12.length() == 0)) {
                    p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                    String strH13 = d3Var2.h1();
                    ((o53.a) u0Var).getClass();
                    wl5Var.set(1, nt0.x1.a(d3Var2, strH13));
                }
                arrayList2.add(wl5Var);
                objArr2 = null;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "add room:" + ((Object) d3Var2.C2) + ',' + arrayList3, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "before select room,selectAllContact:" + arrayList, objArr2);
            if (arrayList.contains(str)) {
                arrayList.remove(str);
            } else {
                arrayList.add(str);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "after select room,selectAllContact:" + arrayList, null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "select_contact_step2-1,onSelectRoom selectRoom:" + arrayList3 + ", selectUser:" + arrayList4 + ", selectAllContact:" + arrayList, null);
            o7();
        } else {
            String strH14 = d3Var2.h1();
            str = strH14 != null ? strH14 : "";
            P6();
            this.f193526i.d(str);
            if (arrayList4.contains(str)) {
                arrayList4.remove(str);
                ah0.v.a0(arrayList2, new wb(str));
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "remove room:" + ((Object) d3Var2.C2) + ',' + arrayList4, null);
            } else {
                arrayList4.add(str);
                wl5 wl5Var2 = new wl5();
                wl5Var2.set(0, str);
                String strH15 = d3Var2.h1();
                if (!(strH15 == null || strH15.length() == 0)) {
                    p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
                    String strH16 = d3Var2.h1();
                    ((o53.a) u0Var2).getClass();
                    wl5Var2.set(1, nt0.x1.a(d3Var2, strH16));
                }
                arrayList2.add(wl5Var2);
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "add room:" + ((Object) d3Var2.C2) + ',' + arrayList3, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "before select room,selectAllContact:" + arrayList, objArr);
            if (arrayList.contains(str)) {
                arrayList.remove(str);
            } else {
                arrayList.add(str);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "after select user, selectAllContact:" + arrayList, null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "select_contact_step2-1,onSelectRoom selectRoom:" + arrayList3 + ", selectUser:" + arrayList4 + ", selectAllContact:" + arrayList, null);
            o7();
        }
        this.f193524g.notifyDataSetChanged();
        o7();
        n7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [ph5.p0] */
    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.f103612J = getIntent().getIntExtra("KEY_PARAMS_MAX_USER_COUNT", 0);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_PARAMS_WHITE_LIST");
        ArrayList arrayList = this.H;
        ArrayList arrayList2 = this.F;
        ArrayList arrayList3 = this.D;
        if (byteArrayExtra != null) {
            s62 s62Var = new s62();
            s62Var.parseFrom(byteArrayExtra);
            arrayList3.addAll(s62Var.getList(2));
            this.E.addAll(s62Var.getList(2));
            arrayList2.addAll(s62Var.getList(0));
            arrayList.addAll(s62Var.getList(1));
        }
        ArrayList arrayList4 = this.K;
        arrayList4.clear();
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("KEY_PARAMS_LUCKY_MONEY_LIST");
        ?? r36 = ph5.p0.f327427d;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = r36;
        }
        arrayList4.addAll(stringArrayListExtra);
        ArrayList arrayList5 = this.L;
        arrayList5.clear();
        ArrayList<String> stringArrayListExtra2 = getIntent().getStringArrayListExtra("KEY_PARAMS_CHOSEN_WHITE_LIST");
        if (stringArrayListExtra2 == null) {
            stringArrayListExtra2 = r36;
        }
        arrayList5.addAll(stringArrayListExtra2);
        ArrayList arrayList6 = this.M;
        arrayList6.clear();
        ArrayList<String> stringArrayListExtra3 = getIntent().getStringArrayListExtra("KEY_PARAMS_CHOSEN_USER_LIST");
        ArrayList<String> arrayList7 = r36;
        if (stringArrayListExtra3 != null) {
            arrayList7 = stringArrayListExtra3;
        }
        arrayList6.addAll(arrayList7);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "select_contact_step1,init selectRoom:" + arrayList2 + ", selectUser:" + arrayList + ", selectAllContact:" + arrayList3 + ", luckyMoneyAlwaysSelectList:" + ph5.n0.e0(arrayList4, ",", null, null, 0, null, null, 62, null) + ", outerChosenRoomList:" + ph5.n0.e0(arrayList5, ",", null, null, 0, null, null, 62, null) + ", outerChosenUserList:" + ph5.n0.e0(arrayList6, ",", null, null, 0, null, null, 62, null), null);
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
        return R.layout.avs;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        View viewFindViewById = findViewById(R.id.tuc);
        if (viewFindViewById != null) {
            viewFindViewById.post(new pb(viewFindViewById, this));
        }
        this.f193532r.setBackgroundColor(getResources().getColor(R.color.BW_93));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        if (dVar != null) {
            return this.K.contains(dVar.f193927r) || this.L.contains(dVar.f193927r) || this.M.contains(dVar.f193927r);
        }
        return false;
    }

    public final void n7() {
        findViewById(R.id.tuc);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "before init view holderView height:" + this.f193532r.getLayoutParams().height, null);
        ViewGroup.LayoutParams layoutParams = this.f193532r.getLayoutParams();
        int i16 = this.N;
        ArrayList arrayList = this.D;
        layoutParams.height = i16 + (arrayList == null || arrayList.isEmpty() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36531dc) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36540dk));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "after init view holderView height:" + this.f193532r.getLayoutParams().height, null);
        this.f193532r.requestLayout();
    }

    public final void o7() {
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        enableOptionMenu(1, this.E.size() != arrayList.size() ? true : !arrayList.containsAll(r2));
        if (size > 0) {
            updateOptionMenuText(1, getString(R.string.noi, Integer.valueOf(size)));
        } else {
            updateOptionMenuText(1, getString(R.string.noj));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 2) {
            List listO1 = com.tencent.mm.sdk.platformtools.x8.O1(intent != null ? intent.getStringExtra("Select_Contact") : null, ",");
            if (listO1 != null) {
                LinkedList linkedList = new LinkedList(listO1);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "select user:" + linkedList, null);
                if (linkedList.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "select user empty, return", null);
                    return;
                }
                ArrayList arrayList = this.H;
                ph5.h0.A(arrayList, new ub(linkedList));
                arrayList.addAll(linkedList);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "before select user, userList:" + linkedList, null);
                StringBuilder sb6 = new StringBuilder("before select user,selectAllContact:");
                ArrayList arrayList2 = this.D;
                sb6.append(arrayList2);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", sb6.toString(), null);
                ph5.h0.A(arrayList2, new vb(this));
                arrayList2.addAll(arrayList);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "after select user,selectAllContact:" + arrayList2, null);
                this.f193526i.e(arrayList2);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", "select_contact_step3,onSelectChange selectRoom:" + this.F + ", selectUser:" + arrayList + ", selectAllContact:" + arrayList2, null);
                o7();
                this.f193524g.notifyDataSetChanged();
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        addTextOptionMenu(1, getString(R.string.noj), new mb(this), null, com.tencent.mm.ui.xa.FINDER_LIVE);
        o7();
        setBackBtnVisible(false);
        getController().y0(getString(R.string.nob), new nb(this));
        this.f193526i.e(this.D);
        MultiSelectContactView multiSelectContactView = this.f193526i;
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.addAll(this.L);
        arrayList.addAll(this.M);
        multiSelectContactView.setForBidDelContactList(arrayList);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d item) {
        kotlin.jvm.internal.o.g(item, "item");
        if (!item.d() || item.f193927r == null) {
            return false;
        }
        ArrayList arrayList = this.D;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (com.tencent.mm.sdk.platformtools.x8.D0((String) obj, item.f193927r)) {
                arrayList2.add(obj);
            }
        }
        return !arrayList2.isEmpty();
    }
}
