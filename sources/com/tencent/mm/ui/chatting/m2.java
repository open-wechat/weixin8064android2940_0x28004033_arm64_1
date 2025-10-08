package com.tencent.mm.ui.chatting;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.plugin.gif.MMAnimateView;

/* loaded from: classes10.dex */
public class m2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingAnimFrame f189718d;

    public m2(ChattingAnimFrame chattingAnimFrame) {
        this.f189718d = chattingAnimFrame;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        ChattingAnimFrame chattingAnimFrame = this.f189718d;
        if (chattingAnimFrame.Q) {
            if (chattingAnimFrame.I == null) {
                chattingAnimFrame.I = new LinearInterpolator();
            }
            if (chattingAnimFrame.f186562J == null) {
                chattingAnimFrame.f186562J = new LinearInterpolator();
            }
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i16 = chattingAnimFrame.K;
            if (i16 == 2) {
                chattingAnimFrame.H = chattingAnimFrame.f186568i - chattingAnimFrame.L;
            } else if (i16 == 3) {
                float f16 = chattingAnimFrame.f186568i;
                chattingAnimFrame.G = chattingAnimFrame.C * f16;
                chattingAnimFrame.H = f16 * chattingAnimFrame.D;
            }
            float f17 = chattingAnimFrame.E;
            float interpolation = f17 + ((chattingAnimFrame.F - f17) * chattingAnimFrame.I.getInterpolation(fFloatValue));
            float f18 = chattingAnimFrame.G;
            float interpolation2 = f18 + ((chattingAnimFrame.H - f18) * chattingAnimFrame.f186562J.getInterpolation(fFloatValue));
            MMAnimateView mMAnimateView = chattingAnimFrame.f186577u;
            if (mMAnimateView != null) {
                mMAnimateView.setX(interpolation);
                chattingAnimFrame.f186577u.setY(interpolation2);
                boolean z16 = chattingAnimFrame.f186581y;
                float f19 = chattingAnimFrame.f186580x;
                if (!z16 && fFloatValue > f19) {
                    chattingAnimFrame.f186581y = true;
                    if (chattingAnimFrame.f186577u != null && (objectAnimator2 = chattingAnimFrame.T) != null && chattingAnimFrame.Q) {
                        objectAnimator2.start();
                    }
                }
                if (chattingAnimFrame.f186582z || fFloatValue <= f19 * 3.0f) {
                    return;
                }
                chattingAnimFrame.f186582z = true;
                if (chattingAnimFrame.f186577u == null || (objectAnimator = chattingAnimFrame.T) == null || !chattingAnimFrame.Q) {
                    return;
                }
                objectAnimator.start();
            }
        }
    }
}
