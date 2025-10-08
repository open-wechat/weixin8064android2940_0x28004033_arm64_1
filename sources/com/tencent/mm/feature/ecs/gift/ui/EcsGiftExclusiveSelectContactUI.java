package com.tencent.mm.feature.ecs.gift.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import ao1.f;
import bv4.n0;
import c90.z0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.d5;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.z4;
import d90.j1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w1;
import nt0.x1;
import p53.u0;
import ph5.p1;
import tw4.e1;
import yx.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/feature/ecs/gift/ui/EcsGiftExclusiveSelectContactUI;", "Lcom/tencent/mm/ui/contact/MMBaseSelectContactUI;", "<init>", "()V", "plugin-gift_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class EcsGiftExclusiveSelectContactUI extends MMBaseSelectContactUI {
    public static final /* synthetic */ int G = 0;
    public String D = "";
    public List E = new ArrayList();
    public String[] F;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        yx.a aVar = new yx.a();
        String strC1 = x8.c1(this.E, ",");
        o.f(strC1, "listToString(...)");
        aVar.f440172b = strC1;
        String str = this.D;
        o.g(str, "<set-?>");
        aVar.f440173c = str;
        aVar.f440171a = true;
        return new c(this, null, true, false, aVar);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        j1 j1Var = (j1) n0.c(j1.class);
        String str = this.D;
        HashSet hashSetB = p1.b(w1.s());
        ((z0) j1Var).getClass();
        return new d5(this, str, 11, false, hashSetB);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return "";
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        boolean z16;
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            return;
        }
        m2.j("MicroMsg.EcsGiftExclusiveSelectContactUI", "handle item click, position:" + i16 + ", offsetPosition:" + headerViewsCount, null);
        d item = S6().getItem(headerViewsCount);
        if (item == null) {
            m2.s("MicroMsg.EcsGiftExclusiveSelectContactUI", "select item is empty, position:" + i16, null);
            return;
        }
        String str = item.f193927r;
        if (str == null) {
            m2.s("MicroMsg.EcsGiftExclusiveSelectContactUI", "select item contactUsername is empty, position:" + i16, null);
            return;
        }
        m2.j("MicroMsg.EcsGiftExclusiveSelectContactUI", "select item user:" + str + ", select item viewType:" + item.f193910a, null);
        o.d(str);
        u0 u0Var = (u0) n0.c(u0.class);
        String str2 = this.D;
        ((o53.a) u0Var).getClass();
        String strD = x1.d(str, str2);
        Iterator it = this.E.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            String str3 = (String) it.next();
            if (!o.b(str3, str)) {
                u0 u0Var2 = (u0) n0.c(u0.class);
                String str4 = this.D;
                ((o53.a) u0Var2).getClass();
                String strD2 = x1.d(str3, str4);
                if (strD2.equals(strD)) {
                    m2.j("MicroMsg.EcsGiftExclusiveSelectContactUI", "hasSameDisplayUserName, find same, itemUserName:" + str3 + ", itemDisplayName:" + strD2 + ", selectUserName:" + str + ", selectedDisplayName:" + strD, null);
                    z16 = true;
                    break;
                }
            }
        }
        if (z16) {
            e1.F(getContext(), getString(R.string.nc9), "", false, new xx.a(this, str));
        } else {
            n7(str);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        String[] strArr = this.F;
        if (strArr != null) {
            o.d(strArr);
            if (!(strArr.length == 0)) {
                this.f193523f.setAlphabet(this.F);
            }
        }
    }

    public final void n7(String str) {
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.EcsGiftExclusiveSelectContactUI", "", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Select_Contact", str);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.D = stringExtra;
        List listD1 = ((zn1.a) ((f) rg0.j1.s(f.class))).a().d1(this.D);
        o.f(listD1, "getMemberListByChatroomName(...)");
        this.E = listD1;
        listD1.remove(w1.s());
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
