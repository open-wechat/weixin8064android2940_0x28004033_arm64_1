package ep1;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.pt;

/* loaded from: classes10.dex */
public abstract class y2 {
    /* JADX WARN: Removed duplicated region for block: B:72:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap a(android.content.Context r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, boolean r33, int r34, s20.e r35, boolean r36, int r37, float r38, boolean r39, double r40) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ep1.y2.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, boolean, int, s20.e, boolean, int, float, boolean, double):android.graphics.Bitmap");
    }

    public static void b(int i16, b3 b3Var, b3 b3Var2, a3 a3Var, a3 a3Var2, Context context) {
        float fB = is4.a.b(context, 32);
        if (i16 == 2) {
            float f16 = -fB;
            g(b3Var2, a3Var2, 0.0f, a3Var2.f222673y, 90.0f, 270.0f, 0.0f, 1.0f, f16, 0.0f);
            b3Var2.f222683c.setBackgroundResource(R.drawable.pz);
            b3Var2.f222681b.setBackgroundResource(R.drawable.px);
            g(b3Var, null, a3Var.f222673y, 0.0f, 270.0f, 450.0f, 1.0f, 0.0f, 0.0f, f16);
            b3Var.f222683c.setBackgroundResource(R.drawable.p6);
            b3Var.f222681b.setBackgroundResource(R.drawable.p4);
            return;
        }
        float f17 = -fB;
        g(b3Var, null, 0.0f, a3Var.f222673y, 90.0f, 270.0f, 0.0f, 1.0f, f17, 0.0f);
        b3Var.f222683c.setBackgroundResource(R.drawable.pz);
        b3Var.f222681b.setBackgroundResource(R.drawable.px);
        g(b3Var2, null, a3Var2.f222673y, 0.0f, 270.0f, 450.0f, 1.0f, 0.0f, 0.0f, f17);
        b3Var2.f222683c.setBackgroundResource(R.drawable.p6);
        b3Var2.f222681b.setBackgroundResource(R.drawable.p4);
    }

    public static void c(a3 a3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeLogic", "[getMchConfig]", null);
        pt ptVar = new pt();
        String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.USERINFO_WX_PAY_COLLECT_QRCODE_MCH_CONFIG_STRING_SYNC, null);
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeLogic", "getConfig failed", null);
        } else {
            try {
                ptVar.parseFrom(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeLogic", "getConfig success", null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeLogic", "parse fail, " + e16.getLocalizedMessage(), null);
            }
        }
        c3.a(a3Var, null, ptVar);
    }

    public static void d(b3 b3Var) {
        RelativeLayout relativeLayout = b3Var.V;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(8);
        b3Var.X.clearAnimation();
        b3Var.W.setVisibility(8);
    }

    public static void e(b3 b3Var, a3 a3Var, String str, Context context) {
        RelativeLayout relativeLayout = b3Var.V;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(0);
        b3Var.Y.setVisibility(0);
        TextView textView = b3Var.Z;
        if (x8.K0(str)) {
            str = context.getString(R.string.l0g);
        }
        textView.setText(str);
        b3Var.X.clearAnimation();
        b3Var.W.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) b3Var.Y.getLayoutParams();
        if (b3Var.f222681b.getVisibility() == 0) {
            layoutParams.topMargin = is4.a.b(context, 96);
        } else {
            layoutParams.topMargin = is4.a.b(context, 124);
        }
        b3Var.Y.setLayoutParams(layoutParams);
        b3Var.V.post(new u2(b3Var, a3Var));
    }

    public static void f(b3 b3Var, a3 a3Var, Context context) {
        if (b3Var.V == null) {
            return;
        }
        float fB = is4.a.b(context, 25) / 2;
        b3Var.V.setVisibility(0);
        b3Var.W.setVisibility(0);
        b3Var.Y.setVisibility(8);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 0, fB, 0, fB);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        b3Var.X.startAnimation(rotateAnimation);
        b3Var.V.post(new t2(b3Var, a3Var));
    }

    public static void g(b3 b3Var, a3 a3Var, float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new o2(b3Var));
        if (f17 > 0.0f) {
            valueAnimatorOfFloat.addListener(new q2(b3Var, a3Var));
        }
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f26, f27);
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.addUpdateListener(new r2(b3Var));
        valueAnimatorOfFloat2.start();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f18, f19);
        valueAnimatorOfFloat3.setDuration(300L);
        valueAnimatorOfFloat3.addUpdateListener(new s2(b3Var));
        valueAnimatorOfFloat3.start();
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, f28, f29);
        translateAnimation.setDuration(300L);
        b3Var.f222696j.startAnimation(translateAnimation);
    }
}
