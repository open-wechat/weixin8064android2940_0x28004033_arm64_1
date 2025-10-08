package com.tencent.mm.plugin.luckymoney.f2f.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import w13.a;

/* loaded from: classes7.dex */
public class LuckyAvatarParticleView extends View {

    /* renamed from: d */
    public final List f136396d;

    /* renamed from: e */
    public final List f136397e;

    /* renamed from: f */
    public final List f136398f;

    /* renamed from: g */
    public long f136399g;

    /* renamed from: h */
    public final Paint f136400h;

    public LuckyAvatarParticleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f136396d = new ArrayList();
        this.f136397e = new ArrayList();
        this.f136398f = new ArrayList();
        this.f136400h = new Paint();
    }

    public static void a(LuckyAvatarParticleView luckyAvatarParticleView, int i16) {
        luckyAvatarParticleView.getClass();
        int i17 = i16 / 2;
        for (int i18 = 0; i18 < i17; i18++) {
            int iRandom = (int) (Math.random() * luckyAvatarParticleView.getHeight());
            int randomRectWidth = luckyAvatarParticleView.getRandomRectWidth();
            ((ArrayList) luckyAvatarParticleView.f136396d).add(new Rect(0, iRandom, randomRectWidth, iRandom + randomRectWidth));
            ((ArrayList) luckyAvatarParticleView.f136397e).add(Integer.valueOf(luckyAvatarParticleView.getRandomVelocity()));
            int iAbs = (int) ((((r4 * 1.0f) * Math.abs(iRandom - 0)) / Math.abs(0)) + 0.5d);
            if (iAbs == 0) {
                iAbs = 1;
            }
            ((ArrayList) luckyAvatarParticleView.f136398f).add(Integer.valueOf(iAbs));
        }
        if (i17 >= i16) {
            return;
        }
        Math.random();
        luckyAvatarParticleView.getHeight();
        luckyAvatarParticleView.getRandomRectWidth();
        throw null;
    }

    private int getRandomRectWidth() {
        return 0 + ((int) (Math.random() * 0));
    }

    private int getRandomVelocity() {
        return 0 + ((int) (Math.random() * 0));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i16 = 0;
        while (true) {
            List list = this.f136396d;
            if (i16 >= ((ArrayList) list).size()) {
                return;
            }
            canvas.drawRect((Rect) ((ArrayList) list).get(i16), this.f136400h);
            i16++;
        }
    }

    public void setColor(int i16) {
        Paint paint = this.f136400h;
        paint.setColor(i16);
        paint.setStyle(Paint.Style.FILL);
    }

    public void setDuration(long j16) {
        this.f136399g = j16;
        ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.f136399g).addUpdateListener(new a(this));
    }
}
