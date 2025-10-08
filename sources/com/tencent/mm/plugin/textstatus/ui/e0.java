package com.tencent.mm.plugin.textstatus.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.ok;

/* loaded from: classes10.dex */
public abstract class e0 extends Dialog {

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f163888d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context) {
        super(context, R.style.f49796il);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y1 y1Var = (y1) this;
        Window window = y1Var.getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.f50141rr);
        }
        View viewInflate = LayoutInflater.from(y1Var.getContext()).inflate(R.layout.f44396pd, (ViewGroup) null, false);
        y1Var.setContentView(viewInflate);
        if (viewInflate instanceof RelativeLayout) {
            ((RelativeLayout) viewInflate).addView(new c0(y1Var, y1Var.getContext()));
        }
        y1Var.f163888d = (LinearLayout) y1Var.findViewById(R.id.hw_);
        y1Var.findViewById(R.id.cz9).setOnClickListener(new d0(y1Var));
        ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).sa();
        ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).ga();
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        qo3.e eVar2 = new qo3.e(e64.p0.class, 9, true);
        Context context = y1Var.f164450e;
        ((y80.e) eVar).Ca(context, eVar2);
        e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 9, e64.p0.class);
        if (p0Var != null) {
            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
            p0Var.f219286d = es2.n.k(1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.MultipleTextStatusCardDialog", "initUI: " + context, null);
        t1 t1Var = new t1(y1Var.f164450e, null, new w1(y1Var), "SCENE_MULTIPLE_DIALOG", null, false, 50, null);
        LinearLayout linearLayout = y1Var.f163888d;
        if (linearLayout != null) {
            linearLayout.addView(t1Var, -1, -2);
        }
        int iA = is4.a.a(context, 12.0f);
        View contentView$plugin_textstatus_release = t1Var.getContentView$plugin_textstatus_release();
        float f16 = iA;
        if (contentView$plugin_textstatus_release != null) {
            contentView$plugin_textstatus_release.setOutlineProvider(new p64.z1(true, true, f16));
        }
        if (contentView$plugin_textstatus_release != null) {
            contentView$plugin_textstatus_release.setClipToOutline(true);
        }
        j54.a aVarH = r44.f0.f341985a.H();
        String str = y1Var.f164451f;
        t1Var.k(aVarH.n(str));
        LinearLayout linearLayout2 = y1Var.f163888d;
        if (linearLayout2 != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.topMargin += nk.a(y1Var.getContext()) + (ok.g() ? 0 : com.tencent.mm.ui.n9.b(y1Var.getContext()));
            }
            linearLayout2.setBackground(null);
            linearLayout2.post(new v1(t1Var, linearLayout2));
        }
        MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
        if (mMFragmentActivity != null) {
            y1Var.f164452g.U(mMFragmentActivity);
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((j64.m) zVar.a((AppCompatActivity) context).a(j64.m.class)).C3((ViewGroup) t1Var.findViewById(R.id.hwd), str);
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        Window window = getWindow();
        if (window != null) {
            window.addFlags(67108864);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.5f);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        super.show();
    }
}
