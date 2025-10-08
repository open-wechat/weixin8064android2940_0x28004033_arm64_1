package wv3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Message;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ShakeCoverAnimView;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes4.dex */
public class s extends Handler {

    /* renamed from: a */
    public final /* synthetic */ ShakeCoverView f417628a;

    public s(ShakeCoverView shakeCoverView) {
        this.f417628a = shakeCoverView;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Object[] objArr;
        boolean z16;
        tr3.f fVarT;
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$2");
        if (message.what != 1) {
            str4 = "handleMessage";
            str5 = "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$2";
        } else {
            long j16 = message.arg1;
            int i16 = ShakeCoverView.C;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            ShakeCoverView shakeCoverView = this.f417628a;
            shakeCoverView.getClass();
            SnsMethodCalculate.markStartTimeMs("doOnVideoPlay", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            boolean z17 = shakeCoverView.f154051p;
            if (shakeCoverView.f154049n == null || z17) {
                str = "access$100";
                str2 = "handleMessage";
                str3 = "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$2";
                SnsMethodCalculate.markEndTimeMs("doOnVideoPlay", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            } else {
                if (j16 < r11.f417597f || j16 > r11.f417598g) {
                    str = "access$100";
                    str2 = "handleMessage";
                    str3 = "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$2";
                    str6 = "doOnVideoPlay";
                    shakeCoverView.h(false);
                    shakeCoverView.g();
                } else {
                    SnsMethodCalculate.markStartTimeMs("spreadUp", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
                    if (shakeCoverView.f154060y) {
                        SnsMethodCalculate.markEndTimeMs("spreadUp", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
                        str = "access$100";
                        str2 = "handleMessage";
                        str3 = "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$2";
                        str6 = "doOnVideoPlay";
                    } else {
                        shakeCoverView.f154060y = true;
                        m2.j("ShakeCoverView", "spreadUp", null);
                        shakeCoverView.A = true;
                        shakeCoverView.e();
                        shakeCoverView.f154046h.setVisibility(0);
                        ShakeCoverAnimView shakeCoverAnimView = shakeCoverView.f154046h;
                        shakeCoverAnimView.getClass();
                        SnsMethodCalculate.markStartTimeMs("spreadUp", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ShakeCoverAnimView");
                        m2.j("ShakeCoverAnimView", "spreadUp, scale=" + shakeCoverAnimView.f153801e, null);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(shakeCoverAnimView.f153800d, "alpha", 0.7f, 0.7f);
                        str2 = "handleMessage";
                        str3 = "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$2";
                        long j17 = TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE;
                        objectAnimatorOfFloat.setDuration(j17);
                        str = "access$100";
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(shakeCoverAnimView.f153800d, "scaleX", 1.0f, shakeCoverAnimView.f153801e);
                        objectAnimatorOfFloat2.setDuration(j17);
                        str6 = "doOnVideoPlay";
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(shakeCoverAnimView.f153800d, "scaleY", 1.0f, shakeCoverAnimView.f153801e);
                        objectAnimatorOfFloat3.setDuration(j17);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
                        animatorSet.start();
                        SnsMethodCalculate.markEndTimeMs("spreadUp", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ShakeCoverAnimView");
                        SnsMethodCalculate.markStartTimeMs("showTipLayout", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
                        shakeCoverView.f154045g.setVisibility(0);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(shakeCoverView.f154045g, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat4.setDuration(500L);
                        objectAnimatorOfFloat4.addListener(new t(shakeCoverView));
                        objectAnimatorOfFloat4.start();
                        SnsMethodCalculate.markEndTimeMs("showTipLayout", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
                        SnsMethodCalculate.markEndTimeMs("spreadUp", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
                    }
                    if (shakeCoverView.A && !shakeCoverView.f154061z) {
                        shakeCoverView.e();
                    }
                }
                a aVar = shakeCoverView.f154049n;
                if (j16 < aVar.f417595d || j16 > aVar.f417596e) {
                    shakeCoverView.f();
                    shakeCoverView.f154058w = false;
                    if (shakeCoverView.f154057v) {
                        m2.j("ShakeCoverView", "out shake zone", null);
                        shakeCoverView.f154057v = false;
                        if (!shakeCoverView.f154059x) {
                            m.b(shakeCoverView.f154048m, 2, shakeCoverView.f154053r);
                        }
                    }
                    shakeCoverView.f154056u = true;
                } else {
                    SnsMethodCalculate.markStartTimeMs("startListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
                    if (shakeCoverView.f154051p || shakeCoverView.f154052q) {
                        objArr = null;
                        m2.s("ShakeCoverView", "startListenShake, isUIPaused=" + shakeCoverView.f154052q + ", isDestroyed=" + shakeCoverView.f154051p, null);
                        SnsMethodCalculate.markEndTimeMs("startListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
                        z16 = true;
                    } else {
                        if (shakeCoverView.f154050o == null) {
                            shakeCoverView.f154050o = new b0(shakeCoverView.f154047i);
                        }
                        if (shakeCoverView.f154050o.c()) {
                            g0.INSTANCE.y(1572, 3);
                            if (!shakeCoverView.f154050o.b()) {
                                a aVar2 = shakeCoverView.f154049n;
                                int i17 = aVar2.f417603o;
                                int i18 = aVar2.f417604p;
                                if (i17 < 6) {
                                    i17 = 6;
                                }
                                if (i18 < 9) {
                                    i18 = 9;
                                }
                                vz3.r rVar = shakeCoverView.f154054s;
                                if (rVar != null) {
                                    SnsMethodCalculate.markStartTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
                                    if (rVar.f387548n != 0 || (fVarT = rVar.t()) == null) {
                                        SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
                                    } else {
                                        rVar.i();
                                        fVarT.D3(rVar, 100.0f);
                                        SnsMethodCalculate.markEndTimeMs("checkMultipleShakeAd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
                                    }
                                }
                                m2.j("ShakeCoverView", "startListenShake\uff0c min=" + i17 + ", max=" + i18, null);
                                shakeCoverView.f154050o.d(new y(shakeCoverView, i17, i18));
                            }
                            SnsMethodCalculate.markEndTimeMs("startListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
                        } else {
                            m2.e("ShakeCoverView", "sensor not support", null);
                            g0.INSTANCE.y(1572, 4);
                            SnsMethodCalculate.markEndTimeMs("startListenShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
                        }
                        z16 = true;
                        objArr = null;
                    }
                    shakeCoverView.f154058w = z16;
                    if (shakeCoverView.f154056u) {
                        m2.j("ShakeCoverView", "in shake zone", objArr);
                        shakeCoverView.f154056u = false;
                        shakeCoverView.f154059x = false;
                        m.b(shakeCoverView.f154048m, 3, shakeCoverView.f154053r);
                    }
                    shakeCoverView.f154057v = true;
                }
                SnsMethodCalculate.markEndTimeMs(str6, "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            }
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            str4 = str2;
            str5 = str3;
        }
        SnsMethodCalculate.markEndTimeMs(str4, str5);
    }
}
