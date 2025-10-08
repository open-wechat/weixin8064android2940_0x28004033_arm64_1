package com.tencent.mm.plugin.scanner.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONException;
import tw4.e1;

/* loaded from: classes13.dex */
public final class d0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f150558d;

    public d0(t0 t0Var) {
        this.f150558d = t0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() throws JSONException {
        String string;
        t0 t0Var = this.f150558d;
        AnimatorSet animatorSet = t0Var.T;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        t0Var.f150619p0 = false;
        if (t0Var.K && t0Var.G != null && t0Var.f150616J) {
            String str = t0Var.f150617o;
            t0Var.x(21);
            t0Var.B = false;
            t0Var.F = false;
            t0Var.L = true;
            Map<String, String> scanDetailMsgMap = t0Var.getScanDetailMsgMap();
            string = scanDetailMsgMap != null ? scanDetailMsgMap.get("lean_back") : null;
            if (x8.K0(string)) {
                string = t0Var.getContext().getString(R.string.f49389lk4);
            }
            TextView textView = t0Var.S;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = t0Var.S;
            if (textView2 != null) {
                textView2.setText(string);
            }
            t0Var.f150628x0 = true;
            TextView textView3 = t0Var.f150623t;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = t0Var.S;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            RelativeLayout relativeLayout = t0Var.R;
            if (relativeLayout != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(1000L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relativeLayout, "rotationX", 0.0f, -10.0f);
                objectAnimatorOfFloat2.setDuration(2000L);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(relativeLayout, "rotationX", -10.0f);
                objectAnimatorOfFloat3.setDuration(1000L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                animatorSet2.addListener(new o0(t0Var, relativeLayout, animatorSet2));
                animatorSet2.start();
            }
            t0Var.getClass();
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_passport_scan_lean_back_timeout_value, 10);
            e4 e4Var = t0Var.P;
            if (e4Var != null) {
                long j16 = iSa * 1000;
                e4Var.c(j16, j16);
            }
            e4 e4Var2 = t0Var.I;
            if (e4Var2 != null) {
                e4Var2.d();
            }
        } else {
            String str2 = t0Var.f150617o;
            t0Var.x(20);
            t0Var.f150626w = false;
            AnimatorSet animatorSet3 = t0Var.T;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            Map<String, String> scanDetailMsgMap2 = t0Var.getScanDetailMsgMap();
            string = scanDetailMsgMap2 != null ? scanDetailMsgMap2.get("scan_timeout") : null;
            if (x8.K0(string)) {
                string = t0Var.getContext().getString(R.string.n3c);
            }
            com.tencent.mm.ui.widget.dialog.g0 g0VarZ = e1.z(t0Var.getContext(), string, "", t0Var.getContext().getString(R.string.f49386n33), t0Var.getContext().getString(R.string.n37), new b0(t0Var), new c0(t0Var));
            if (g0VarZ != null) {
                g0VarZ.setCanceledOnTouchOutside(false);
            }
        }
        return true;
    }
}
