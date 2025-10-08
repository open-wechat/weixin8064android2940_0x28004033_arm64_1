package wq3;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import bv3.m;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import mx3.t0;
import uq3.t;
import uq3.w;

/* loaded from: classes4.dex */
public class g implements vq3.a {

    /* renamed from: a, reason: collision with root package name */
    public Bitmap f394317a;

    /* renamed from: b, reason: collision with root package name */
    public SnsAdSphereAnimView f394318b;

    /* renamed from: c, reason: collision with root package name */
    public t f394319c;

    /* renamed from: d, reason: collision with root package name */
    public Animator.AnimatorListener f394320d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f394321e = new Handler(Looper.getMainLooper());

    @Override // vq3.a
    public void a(Context context, w wVar, ViewGroup viewGroup, Animator.AnimatorListener animatorListener) {
        String strC;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        this.f394320d = animatorListener;
        this.f394319c = wVar.randomSpriteAnimInfo;
        SnsAdSphereAnimView snsAdSphereAnimView = new SnsAdSphereAnimView(context);
        this.f394318b = snsAdSphereAnimView;
        viewGroup.addView(snsAdSphereAnimView, new ViewGroup.LayoutParams(-1, -1));
        t tVar = this.f394319c;
        if (tVar == null) {
            d();
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
            return;
        }
        String str = tVar.spriteImageUrl;
        SnsMethodCalculate.markStartTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        m2.j("RandomSpriteAnimScene", "loadSpriteImage:" + str, null);
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        } else {
            try {
                strC = c(str);
            } catch (Throwable th6) {
                m2.e("RandomSpriteAnimScene", "loadLongSpriteImage, exp=" + th6.toString(), null);
            }
            if (TextUtils.isEmpty(strC)) {
                m2.e("RandomSpriteAnimScene", "loadLongSpriteImage, !fileExists, start download", null);
                SnsMethodCalculate.markStartTimeMs("doDownloadSpriteImg", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
                t0.b("adId", str, true, 0, 0, new f(this, str));
                SnsMethodCalculate.markEndTimeMs("doDownloadSpriteImg", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
                g0.INSTANCE.y(1572, 19);
                SnsMethodCalculate.markEndTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
            } else {
                Bitmap bitmapF = x.F(strC, null);
                if (bitmapF != null) {
                    this.f394317a = bitmapF;
                    g0.INSTANCE.y(1572, 18);
                    m2.j("RandomSpriteAnimScene", "loadLongSpriteImage succ", null);
                    SnsMethodCalculate.markEndTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
                } else {
                    m2.e("RandomSpriteAnimScene", "loadLongSpriteImage, bitmap==null", null);
                    g0.INSTANCE.y(1572, 19);
                    SnsMethodCalculate.markEndTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
                }
            }
        }
        Bitmap bitmap = this.f394317a;
        if (bitmap == null) {
            d();
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        } else {
            SnsAdSphereAnimView snsAdSphereAnimView2 = this.f394318b;
            t tVar2 = this.f394319c;
            snsAdSphereAnimView2.j(bitmap, tVar2.f375029a, tVar2.f375031c, tVar2.f375030b);
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        }
    }

    @Override // vq3.a
    public void b() {
        SnsMethodCalculate.markStartTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        SnsAdSphereAnimView snsAdSphereAnimView = this.f394318b;
        if (snsAdSphereAnimView != null) {
            SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
            m2.j("SnsAdSphereAnimView", "start", null);
            snsAdSphereAnimView.invalidate();
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
            this.f394321e.postDelayed(new e(this), this.f394319c.f375031c + 50);
        } else {
            d();
        }
        SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
    }

    public final String c(String str) {
        SnsMethodCalculate.markStartTimeMs("getLocalImgPath", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        if (TextUtils.isEmpty(str)) {
            m2.j("RandomSpriteAnimScene", "url empty", null);
            SnsMethodCalculate.markEndTimeMs("getLocalImgPath", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
            return "";
        }
        String strE = m.e(str);
        if (w6.k(strE)) {
            m2.j("RandomSpriteAnimScene", "pathForImgMM exists", null);
            SnsMethodCalculate.markEndTimeMs("getLocalImgPath", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
            return strE;
        }
        String strK = t0.k(str);
        if (w6.k(strK)) {
            m2.j("RandomSpriteAnimScene", "pathForImg exists", null);
            SnsMethodCalculate.markEndTimeMs("getLocalImgPath", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
            return strK;
        }
        m2.j("RandomSpriteAnimScene", "no local imgFile", null);
        SnsMethodCalculate.markEndTimeMs("getLocalImgPath", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        return "";
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("notifyAnimEnd", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        Animator.AnimatorListener animatorListener = this.f394320d;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(null);
        }
        SnsMethodCalculate.markEndTimeMs("notifyAnimEnd", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
    }

    @Override // vq3.a
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        this.f394318b.g();
        this.f394321e.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
    }
}
