package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.security.NoSuchAlgorithmException;
import wq4.au0;
import wq4.kc2;
import wq4.kv0;
import wq4.un2;

/* loaded from: classes9.dex */
public abstract class s5 extends UIComponent {

    /* renamed from: g, reason: collision with root package name */
    public static String f127727g = "";

    /* renamed from: h, reason: collision with root package name */
    public static String f127728h = "";

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f127729d;

    /* renamed from: e, reason: collision with root package name */
    public qp2.f f127730e;

    /* renamed from: f, reason: collision with root package name */
    public String f127731f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127731f = "";
    }

    public static /* synthetic */ void L3(s5 s5Var, View view, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report25496");
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        s5Var.K3(view, str, z16);
    }

    public abstract int B3();

    public final void C3() {
        Intent intent = new Intent();
        fz.e(jz.f126821y1, getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
        intent.putExtra("key_create_scene", 16);
        intent.putExtra("key_router_to_profile", false);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sb(getActivity(), intent, B3());
    }

    public void D3() throws NoSuchAlgorithmException {
        String string;
        TextView textView;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(getContext());
        this.f127729d = v1Var;
        f5 f5Var = new f5(this);
        Dialog dialog = v1Var.f198616d;
        if (dialog != null) {
            dialog.setOnCancelListener(f5Var);
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var2 = this.f127729d;
        if (v1Var2 != null) {
            v1Var2.j(R.layout.b5n);
            View rootView = v1Var2.f198618f;
            kotlin.jvm.internal.o.f(rootView, "rootView");
            K3(rootView, "finder_create_account_half_view", false);
            v1Var2.f198624o = true;
            un2 un2Var = (un2) k12.b.f285577e.u1().d().getCustom(22);
            if (un2Var == null || (string = un2Var.getString(0)) == null) {
                string = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseCreateAccountHalfScreenUIC", "wording: ".concat(string), null);
            if ((string.length() > 0) && (textView = (TextView) v1Var2.f198618f.findViewById(R.id.ebe)) != null) {
                textView.setText(string);
            }
            View view = v1Var2.f198618f;
            if (view != null) {
                ImageView imageView = (ImageView) view.findViewById(R.id.eay);
                TextView textView2 = (TextView) view.findViewById(R.id.f41016eb2);
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, nt0.w1.s());
                if (f127727g.length() == 0) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                    String strG = com.tencent.mm.modelavatar.b1.da().g(nt0.w1.s(), false);
                    f127727g = strG;
                    if (((int) com.tencent.mm.vfs.w6.l(strG)) == 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseCreateAccountHalfScreenUIC", "WX avatar file size is zero", null);
                        f127727g = "";
                    }
                }
                String strM = f127728h;
                if (strM.length() == 0) {
                    strM = nt0.w1.m();
                }
                f127728h = strM;
                textView2.setText(strM);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseCreateAccountHalfScreenUIC", "lastAvatarPath: " + f127727g + ", lastNickName: " + f127728h, null);
                com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
                if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.L0).getValue()).p()).intValue() == 1) {
                    ma5.g gVarJ = new g32.l2(1).j();
                    AppCompatActivity activity = getActivity();
                    kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    gVarJ.m((MMActivity) activity);
                    gVarJ.K(new e5(textView2, this));
                }
            }
            View viewFindViewById = v1Var2.f198618f.findViewById(R.id.f41014eb0);
            viewFindViewById.setOnClickListener(new g5(this));
            L3(this, viewFindViewById, "half_create_account_page_edit_button", false, 4, null);
            TextView textView3 = (TextView) v1Var2.f198618f.findViewById(R.id.g4d);
            com.tencent.mm.plugin.finder.assist.i8 i8Var = com.tencent.mm.plugin.finder.assist.i8.f96776a;
            Activity context = getContext();
            kotlin.jvm.internal.o.d(textView3);
            i8Var.e(context, textView3, "Finder.FinderBaseCreateAccountHalfScreenUIC");
            View viewFindViewById2 = v1Var2.f198618f.findViewById(R.id.g4a);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new h5(this, viewFindViewById2));
            }
            Button button = (Button) v1Var2.f198618f.findViewById(R.id.eaz);
            button.setOnClickListener(new i5(this));
            L3(this, button, "half_create_account_page_create_post_button", false, 4, null);
            View viewFindViewById3 = v1Var2.f198618f.findViewById(R.id.f41015eb1);
            viewFindViewById3.setOnClickListener(new j5(this));
            L3(this, viewFindViewById3, "half_create_account_page_not_create_button", false, 4, null);
        }
    }

    public void E3() {
    }

    public void F3() {
    }

    public void G3() {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I3() {
        /*
            r3 = this;
            java.lang.String r0 = com.tencent.mm.plugin.finder.viewmodel.component.s5.f127727g
            int r0 = r0.length()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto Lc
            r0 = r1
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 == 0) goto L1d
            java.lang.String r0 = com.tencent.mm.plugin.finder.viewmodel.component.s5.f127728h
            int r0 = r0.length()
            if (r0 <= 0) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = r2
        L1a:
            if (r0 == 0) goto L1d
            goto L1e
        L1d:
            r1 = r2
        L1e:
            if (r1 == 0) goto L28
            com.tencent.mm.ui.widget.dialog.v1 r0 = r3.f127729d
            if (r0 == 0) goto L2b
            r0.q()
            goto L2b
        L28:
            r3.C3()
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.s5.I3():void");
    }

    public void J3(kv0 kv0Var) throws Resources.NotFoundException {
        kc2 kc2Var;
        String string;
        qp2.f fVar = this.f127730e;
        if (fVar != null) {
            fVar.b();
        }
        if (kv0Var == null || (kc2Var = (kc2) kv0Var.getCustom(2)) == null) {
            return;
        }
        String string2 = getString(R.string.ev6);
        String string3 = kc2Var.getString(1);
        if (!(string3 == null || string3.length() == 0) && (string = kc2Var.getString(1)) != null) {
            string2 = string;
        }
        tw4.u7.m(getContext(), string2);
    }

    public final void K3(View view, String str, boolean z16) {
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, str);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(view, new k5(this));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, z16 ? 40 : 32, 25496);
    }

    public final void M3(String str) {
        nt0.na naVarA = nt0.na.a();
        au0 au0Var = new au0();
        au0 au0Var2 = new au0();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        f0Var2.f292775d = 1;
        au0Var.set(3, Integer.valueOf(naVarA.f314349b));
        if (naVarA.f314349b == 0) {
            f0Var.f292775d = 1;
        }
        String str2 = naVarA.f314354g;
        if (!(str2 == null || str2.length() == 0)) {
            String str3 = naVarA.f314356i;
            if (!(str3 == null || str3.length() == 0)) {
                String str4 = naVarA.f314355h;
                if (!(str4 == null || str4.length() == 0)) {
                    f0Var2.f292775d = 0;
                    au0Var.set(0, naVarA.f314354g);
                    au0Var.set(1, naVarA.f314356i);
                    au0Var.set(2, naVarA.f314355h);
                }
            }
        }
        d05.e.launch$default(this, null, null, new r5(str, au0Var, au0Var2, f0Var, f0Var2, this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseCreateAccountHalfScreenUIC", "requestCode: " + i16 + ", resultCode: " + i17, null);
        if (i16 == B3() && i17 == 1) {
            F3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        String strE = np2.c.e(getActivity());
        kotlin.jvm.internal.o.g(strE, "<set-?>");
        this.f127731f = strE;
        D3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f127729d;
        if (v1Var != null) {
            v1Var.f198624o = false;
        }
        if (v1Var != null) {
            v1Var.o();
        }
    }
}
