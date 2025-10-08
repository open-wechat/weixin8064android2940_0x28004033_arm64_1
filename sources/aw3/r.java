package aw3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class r extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TwistCoverView f10182a;

    public r(TwistCoverView twistCoverView) {
        this.f10182a = twistCoverView;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws JSONException {
        String str;
        String str2;
        String str3;
        boolean z16;
        String str4;
        float f16;
        float f17;
        String str5;
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$1");
        int i16 = message.what;
        String str6 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView";
        if (i16 != 1) {
            if (i16 == 2) {
                TwistCoverView twistCoverView = this.f10182a;
                float f18 = message.arg1 / 1000.0f;
                int i17 = TwistCoverView.C;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                twistCoverView.getClass();
                SnsMethodCalculate.markStartTimeMs("onTwistDegreeChange", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                twistCoverView.f154128d.setProgress(f18);
                if (Math.abs(f18) >= 1.0f && !twistCoverView.f154136o) {
                    m2.j("TwistCoverView", "onTwistActionSucc by degree", null);
                    twistCoverView.f();
                    twistCoverView.setSensorEnabled(false);
                    twistCoverView.f154146y.removeMessages(2);
                    twistCoverView.f154146y.removeMessages(1);
                    if (twistCoverView.f154133i != null) {
                        twistCoverView.h(1, false, twistCoverView.f154133i.f156375h);
                    } else {
                        m2.e("TwistCoverView", "onTwistDegreeChange, mAdTwistInfo==null", null);
                    }
                    twistCoverView.e();
                }
                SnsMethodCalculate.markEndTimeMs("onTwistDegreeChange", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            } else if (i16 == 3) {
                TwistCoverView twistCoverView2 = this.f10182a;
                int i18 = TwistCoverView.C;
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                twistCoverView2.getClass();
                SnsMethodCalculate.markStartTimeMs("onLargeAcceleration", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                if (!twistCoverView2.f154136o) {
                    m2.j("TwistCoverView", "onTwistActionSucc by acceleration", null);
                    twistCoverView2.f();
                    twistCoverView2.setSensorEnabled(false);
                    Handler handler = twistCoverView2.f154146y;
                    handler.removeMessages(2);
                    handler.removeMessages(1);
                    twistCoverView2.f154128d.setProgress(1.0f);
                    twistCoverView2.h(1, true, 0.0f);
                    twistCoverView2.e();
                }
                SnsMethodCalculate.markEndTimeMs("onLargeAcceleration", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            } else if (i16 == 4) {
                TwistCoverView twistCoverView3 = this.f10182a;
                int i19 = TwistCoverView.C;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                AnimatorSet animatorSet = twistCoverView3.f154135n;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                if (animatorSet != null) {
                    TwistCoverView twistCoverView4 = this.f10182a;
                    SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                    AnimatorSet animatorSet2 = twistCoverView4.f154135n;
                    SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                    if (!animatorSet2.isRunning()) {
                        TwistCoverView twistCoverView5 = this.f10182a;
                        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                        AnimatorSet animatorSet3 = twistCoverView5.f154135n;
                        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                        animatorSet3.start();
                    }
                }
            }
            str2 = "handleMessage";
            str5 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$1";
        } else {
            TwistCoverView twistCoverView6 = this.f10182a;
            long j16 = message.arg1;
            int i26 = TwistCoverView.C;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            twistCoverView6.getClass();
            SnsMethodCalculate.markStartTimeMs("doOnVideoPlay", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
            if (twistCoverView6.f154133i == null) {
                m2.e("TwistCoverView", "checkShow\uff0c mAdTwistInfo==null", null);
                twistCoverView6.a();
                SnsMethodCalculate.markEndTimeMs("doOnVideoPlay", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView");
                str4 = "access$000";
                str2 = "handleMessage";
                str3 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$1";
            } else {
                if (j16 < twistCoverView6.f154133i.f156371d || j16 > twistCoverView6.f154133i.f156372e) {
                    if (twistCoverView6.d()) {
                        twistCoverView6.setSensorEnabled(false);
                    }
                    twistCoverView6.f154143v = false;
                    if (twistCoverView6.f154142u) {
                        twistCoverView6.f154142u = false;
                        if (!twistCoverView6.f154144w) {
                            twistCoverView6.h(2, false, twistCoverView6.f154147z);
                        }
                    }
                    twistCoverView6.f154141t = true;
                } else {
                    if (!twistCoverView6.d() && !twistCoverView6.f154139r) {
                        twistCoverView6.i();
                        twistCoverView6.setSensorEnabled(true);
                    }
                    twistCoverView6.f154143v = true;
                    if (twistCoverView6.f154141t) {
                        twistCoverView6.f154141t = false;
                        twistCoverView6.f154144w = false;
                        twistCoverView6.h(3, false, 0.0f);
                    }
                    twistCoverView6.f154142u = true;
                }
                if (j16 < twistCoverView6.f154133i.f156373f || j16 > twistCoverView6.f154133i.f156374g) {
                    str = "access$000";
                    str2 = "handleMessage";
                    str3 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$1";
                    str6 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView";
                    twistCoverView6.b();
                } else if (twistCoverView6.f154138q && twistCoverView6.getVisibility() == 0) {
                    twistCoverView6.j();
                    str = "access$000";
                    str2 = "handleMessage";
                    str3 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$1";
                    z16 = false;
                    str6 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView";
                    twistCoverView6.f154138q = z16;
                    SnsMethodCalculate.markEndTimeMs("doOnVideoPlay", str6);
                    str4 = str;
                } else {
                    str6 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView";
                    SnsMethodCalculate.markStartTimeMs("show", str6);
                    if (twistCoverView6.f154137p) {
                        SnsMethodCalculate.markEndTimeMs("show", str6);
                        str = "access$000";
                        str2 = "handleMessage";
                        str3 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$1";
                    } else {
                        m2.j("TwistCoverView", "show", null);
                        twistCoverView6.f154137p = true;
                        if (twistCoverView6.getVisibility() != 0) {
                            twistCoverView6.setVisibility(0);
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(twistCoverView6, "alpha", 0.0f, 1.0f);
                            objectAnimatorOfFloat.setDuration(250L);
                            objectAnimatorOfFloat.start();
                            SnsMethodCalculate.markStartTimeMs("initIconAnim", str6);
                            if (twistCoverView6.f154133i == null) {
                                m2.e("TwistCoverView", "initIconAnim err, info==null", null);
                                SnsMethodCalculate.markEndTimeMs("initIconAnim", str6);
                                str = "access$000";
                                str2 = "handleMessage";
                                str3 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$1";
                            } else {
                                if (twistCoverView6.f154133i.f156376i) {
                                    f16 = 45.0f;
                                    f17 = -5.0f;
                                } else {
                                    f16 = -45.0f;
                                    f17 = 5.0f;
                                }
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(twistCoverView6.f154129e, "rotation", 0.0f, 0.0f);
                                objectAnimatorOfFloat2.setDuration(100L);
                                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(twistCoverView6.f154129e, "rotation", 0.0f, f16);
                                objectAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
                                str2 = "handleMessage";
                                str3 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$1";
                                objectAnimatorOfFloat3.setDuration(700L);
                                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(twistCoverView6.f154129e, "rotation", f16, f16);
                                objectAnimatorOfFloat4.setDuration(200L);
                                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(twistCoverView6.f154129e, "rotation", f16, f17);
                                objectAnimatorOfFloat5.setDuration(200L);
                                float f19 = -f17;
                                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(twistCoverView6.f154129e, "rotation", f17, f19);
                                str = "access$000";
                                objectAnimatorOfFloat6.setDuration(200L);
                                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(twistCoverView6.f154129e, "rotation", f19, 0.0f);
                                objectAnimatorOfFloat7.setDuration(200L);
                                AnimatorSet animatorSet4 = new AnimatorSet();
                                twistCoverView6.f154135n = animatorSet4;
                                animatorSet4.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7);
                                twistCoverView6.f154135n.addListener(new u(twistCoverView6));
                                SnsMethodCalculate.markEndTimeMs("initIconAnim", str6);
                            }
                            twistCoverView6.k();
                        } else {
                            str = "access$000";
                            str2 = "handleMessage";
                            str3 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView$1";
                        }
                        if (twistCoverView6.f154133i != null) {
                            twistCoverView6.f154130f.setText(twistCoverView6.f154133i.f156377m);
                            twistCoverView6.f154131g.setText(twistCoverView6.f154133i.f156378n);
                            twistCoverView6.f154128d.setShowMode(twistCoverView6.f154133i.f156376i ? 1 : 0);
                        }
                        SnsMethodCalculate.markEndTimeMs("show", str6);
                    }
                }
                z16 = false;
                twistCoverView6.f154138q = z16;
                SnsMethodCalculate.markEndTimeMs("doOnVideoPlay", str6);
                str4 = str;
            }
            SnsMethodCalculate.markEndTimeMs(str4, str6);
            str5 = str3;
        }
        SnsMethodCalculate.markEndTimeMs(str2, str5);
    }
}
