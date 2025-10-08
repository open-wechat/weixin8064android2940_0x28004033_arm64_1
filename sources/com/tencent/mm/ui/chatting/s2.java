package com.tencent.mm.ui.chatting;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;

/* loaded from: classes10.dex */
public class s2 extends Animation {

    /* renamed from: d, reason: collision with root package name */
    public float f190108d;

    /* renamed from: e, reason: collision with root package name */
    public float f190109e;

    /* renamed from: f, reason: collision with root package name */
    public float f190110f;

    /* renamed from: g, reason: collision with root package name */
    public float f190111g;

    /* renamed from: h, reason: collision with root package name */
    public float f190112h;

    /* renamed from: i, reason: collision with root package name */
    public float f190113i;

    /* renamed from: m, reason: collision with root package name */
    public float f190114m;

    /* renamed from: n, reason: collision with root package name */
    public float f190115n;

    /* renamed from: o, reason: collision with root package name */
    public float f190116o;

    /* renamed from: p, reason: collision with root package name */
    public float f190117p;

    /* renamed from: q, reason: collision with root package name */
    public final int f190118q;

    /* renamed from: r, reason: collision with root package name */
    public final int f190119r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f190120s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f190121t = false;

    /* renamed from: u, reason: collision with root package name */
    public final View.OnLayoutChangeListener f190122u = new r2(this);

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ ChattingAnimFrame f190123v;

    public s2(ChattingAnimFrame chattingAnimFrame, int i16, int i17) {
        this.f190123v = chattingAnimFrame;
        this.f190118q = 0;
        this.f190119r = 0;
        this.f190120s = false;
        this.f190118q = i16;
        this.f190119r = i17;
        this.f190120s = false;
    }

    public void a() {
        float f16 = this.f190108d;
        ChattingAnimFrame chattingAnimFrame = this.f190123v;
        int i16 = chattingAnimFrame.f186567h;
        this.f190112h = f16 * i16;
        this.f190113i = this.f190109e * i16;
        int i17 = this.f190118q;
        if (i17 == 2) {
            float f17 = this.f190110f;
            int i18 = chattingAnimFrame.f186568i;
            this.f190114m = f17 * i18;
            this.f190115n = this.f190111g * i18;
            return;
        }
        if (i17 != 3) {
            if (i17 == 4) {
                float f18 = this.f190110f;
                int i19 = chattingAnimFrame.f186568i;
                this.f190114m = f18 * i19;
                this.f190115n = this.f190111g * i19;
                return;
            }
            float f19 = this.f190110f;
            int i26 = chattingAnimFrame.f186569m;
            this.f190114m = f19 * i26;
            this.f190115n = this.f190111g * i26;
            return;
        }
        float f26 = this.f190110f;
        int i27 = chattingAnimFrame.f186569m;
        this.f190114m = i27 * f26;
        float f27 = this.f190111g;
        this.f190115n = i27 * f27;
        if (chattingAnimFrame.f186574r) {
            int i28 = chattingAnimFrame.f186575s;
            this.f190114m = (f26 * i27) - i28;
            this.f190115n = (f27 * i27) - i28;
        }
        if (this.f190115n < 0.0f) {
            this.f190115n = 0.0f;
        }
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        int i16 = this.f190118q;
        if (f16 > 0.0f && !this.f190121t) {
            if (i16 == 1) {
                float f17 = this.f190110f;
                int i17 = this.f190123v.f186568i;
                this.f190114m = f17 * i17;
                this.f190115n = this.f190111g * i17;
            }
            this.f190121t = true;
        }
        float f18 = this.f190112h;
        float f19 = this.f190114m;
        float f26 = this.f190113i;
        if (f18 != f26) {
            f18 += (f26 - f18) * f16;
        }
        float f27 = this.f190115n;
        if (f19 != f27) {
            f19 += (f27 - f19) * f16;
            if (i16 == 2) {
                f19 -= this.f190119r;
            }
        }
        transformation.getMatrix().setTranslate(f18, f19);
        float f28 = this.f190116o;
        float f29 = this.f190117p;
        if (f28 == f29 || 3 != i16) {
            return;
        }
        float f36 = f28 + ((f29 - f28) * f16);
        transformation.getMatrix().postScale(f36, f36);
    }

    @Override // android.view.animation.Animation
    public void finalize() throws Throwable {
        super.finalize();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "finalize!", null);
        this.f190123v.removeOnLayoutChangeListener(this.f190122u);
    }

    @Override // android.view.animation.Animation
    public void initialize(int i16, int i17, int i18, int i19) {
        super.initialize(i16, i17, i18, i19);
        ChattingAnimFrame chattingAnimFrame = this.f190123v;
        int i26 = this.f190118q;
        if (i26 == 1) {
            float fA = ChattingAnimFrame.a(0.1f, 0.9f);
            this.f190108d = fA;
            this.f190109e = ChattingAnimFrame.a(fA - 0.25f, fA + 0.25f);
            this.f190110f = 1.1f;
            this.f190111g = -0.2f;
            setInterpolator(new LinearInterpolator());
        } else if (i26 == 2) {
            this.f190108d = 0.0f;
            this.f190109e = 0.0f;
            this.f190110f = 0.0f;
            this.f190111g = 1.0f;
            setInterpolator(new lw4.a());
        } else if (i26 == 3) {
            this.f190108d = 0.0f;
            this.f190109e = 0.0f;
            this.f190110f = 1.5f;
            if (this.f190120s) {
                this.f190111g = ChattingAnimFrame.a(0.4f, 0.55f);
            } else {
                this.f190111g = ChattingAnimFrame.a(0.54999995f, 0.85f);
            }
            setInterpolator(new lw4.b(0.5f));
        } else if (i26 == 4) {
            int i27 = this.f190119r;
            float fA2 = ChattingAnimFrame.a(0.0f, 1.0f - ((i27 * 1.0f) / chattingAnimFrame.f186568i));
            this.f190108d = 1.0f;
            this.f190109e = 0.0f - ((i27 * 1.0f) / chattingAnimFrame.f186567h);
            this.f190110f = fA2;
            this.f190111g = fA2;
            setInterpolator(new LinearInterpolator());
        } else if (i26 != 999) {
            float fA3 = ChattingAnimFrame.a(0.1f, 0.9f);
            this.f190108d = fA3;
            this.f190109e = ChattingAnimFrame.a(fA3 - 0.5f, fA3 + 0.5f);
            this.f190110f = -0.2f;
            this.f190111g = 1.1f;
            setInterpolator(new LinearInterpolator());
        } else {
            float fA4 = ChattingAnimFrame.a(0.1f, 0.9f);
            this.f190108d = fA4;
            this.f190109e = ChattingAnimFrame.a(fA4 - 0.5f, fA4 + 0.5f);
            this.f190110f = 0.0f;
            this.f190111g = 0.0f;
            this.f190116o = 0.8f;
            this.f190117p = 1.1f;
            setInterpolator(new LinearInterpolator());
        }
        if (i26 != 0 && i26 != 1) {
            chattingAnimFrame.addOnLayoutChangeListener(this.f190122u);
        }
        a();
    }

    public s2(ChattingAnimFrame chattingAnimFrame, int i16, int i17, boolean z16) {
        this.f190123v = chattingAnimFrame;
        this.f190118q = 0;
        this.f190119r = 0;
        this.f190120s = false;
        this.f190118q = i16;
        this.f190119r = i17;
        this.f190120s = z16;
    }
}
