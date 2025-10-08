package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.k21;
import wq4.k22;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class ug implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f103318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ah f103319e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k21 f103320f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f103321g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f103322h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MMActivity f103323i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f103324m;

    public ug(int i16, ah ahVar, k21 k21Var, String str, String str2, MMActivity mMActivity, String str3) {
        this.f103318d = i16;
        this.f103319e = ahVar;
        this.f103320f = k21Var;
        this.f103321g = str;
        this.f103322h = str2;
        this.f103323i = mMActivity;
        this.f103324m = str3;
    }

    public static final void a(kotlin.jvm.internal.h0 h0Var, MMActivity mMActivity, tg tgVar, k21 k21Var, int i16, String str) {
        String username;
        h0Var.f292782d = com.tencent.mm.ui.widget.dialog.r3.g(mMActivity.getContext(), mMActivity.getContext().getString(R.string.f46576zq), true, 3, null);
        rg0.j1.d().a(6276, tgVar);
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.qa qaVar = (dz0.qa) mVarC;
        FinderContact finderContact = (FinderContact) k21Var.getCustom(3);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        String str2 = username;
        rv1 rv1Var = (rv1) k21Var.getCustom(1);
        String string = rv1Var != null ? rv1Var.getString(4) : null;
        kotlin.jvm.internal.o.d(string);
        rg0.j1.d().g(dz0.qa.wg(qaVar, str2, string, i16, null, null, 201, null, null, null, null, null, str, 2000, null));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLiveForMiniAppLauncher$refreshContentView$6$refreshReserveBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        int i16 = this.f103318d;
        MMActivity mMActivity = this.f103323i;
        ah ahVar = this.f103319e;
        tg tgVar = new tg(h0Var, i16, mMActivity, ahVar);
        if (i16 == 1) {
            a(h0Var, mMActivity, tgVar, this.f103320f, i16, this.f103324m);
            ah ahVar2 = this.f103319e;
            yc2.n4 n4Var = yc2.n4.f434173f;
            k21 k21Var = this.f103320f;
            FinderContact finderContact = (FinderContact) k21Var.getCustom(3);
            String str = (finderContact == null || (username = finderContact.getUsername()) == null) ? "" : username;
            k22 k22Var = (k22) k21Var.getCustom(2);
            long j16 = k22Var != null ? k22Var.getLong(2) : 0L;
            k22 k22Var2 = (k22) k21Var.getCustom(2);
            int i17 = 0;
            if (k22Var2 != null && k22Var2.getInteger(3) == 2) {
                i17 = 1;
            }
            int i18 = i17 ^ 1;
            String str2 = this.f103321g;
            rv1 rv1Var = (rv1) k21Var.getCustom(1);
            ahVar2.c(n4Var, str, j16, i18, str2, (rv1Var == null || (string = rv1Var.getString(4)) == null) ? "" : string, this.f103322h);
            ahVar.getClass();
            ah.f100399c = 6;
        } else {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f103323i.getContext(), 1, true);
            ah ahVar3 = this.f103319e;
            MMActivity mMActivity2 = this.f103323i;
            i1Var.f198461i = new rg(ahVar3, mMActivity2);
            i1Var.f198469q = new sg(ahVar3, this.f103320f, this.f103321g, this.f103322h, h0Var, mMActivity2, tgVar, this.f103318d, this.f103324m);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLiveForMiniAppLauncher$refreshContentView$6$refreshReserveBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
