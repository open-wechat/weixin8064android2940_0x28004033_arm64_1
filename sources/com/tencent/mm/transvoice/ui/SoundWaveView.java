package com.tencent.mm.transvoice.ui;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import vv4.a;
import vv4.b;
import vv4.c;
import vv4.d;
import vv4.e;
import vv4.f;
import vv4.g;
import vv4.h;
import vv4.i;
import vv4.j;
import vv4.k;

/* loaded from: classes7.dex */
public class SoundWaveView extends View {
    public double A;
    public final Runnable B;
    public int C;
    public final h D;

    /* renamed from: d, reason: collision with root package name */
    public k f184847d;

    /* renamed from: e, reason: collision with root package name */
    public i f184848e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f184849f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f184850g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f184851h;

    /* renamed from: i, reason: collision with root package name */
    public final List f184852i;

    /* renamed from: m, reason: collision with root package name */
    public final List f184853m;

    /* renamed from: n, reason: collision with root package name */
    public Interpolator f184854n;

    /* renamed from: o, reason: collision with root package name */
    public Paint f184855o;

    /* renamed from: p, reason: collision with root package name */
    public int f184856p;

    /* renamed from: q, reason: collision with root package name */
    public int f184857q;

    /* renamed from: r, reason: collision with root package name */
    public int f184858r;

    /* renamed from: s, reason: collision with root package name */
    public int f184859s;

    /* renamed from: t, reason: collision with root package name */
    public int f184860t;

    /* renamed from: u, reason: collision with root package name */
    public int f184861u;

    /* renamed from: v, reason: collision with root package name */
    public int f184862v;

    /* renamed from: w, reason: collision with root package name */
    public int f184863w;

    /* renamed from: x, reason: collision with root package name */
    public int f184864x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f184865y;

    /* renamed from: z, reason: collision with root package name */
    public int f184866z;

    public SoundWaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getActiveBundleIndex() {
        int i16 = this.C;
        h hVar = this.D;
        if (-1 == i16) {
            int iNextInt = new Random().nextInt((hVar.f386989b - hVar.f386988a) + 1) + hVar.f386988a;
            this.C = iNextInt;
            return iNextInt;
        }
        int iNextInt2 = new Random().nextInt(3);
        if (1 == iNextInt2) {
            int i17 = this.C - 1;
            if (!c(i17)) {
                return i17;
            }
            int i18 = this.C + 1;
            if (!c(i18)) {
                return i18;
            }
            m2.j("MicroMsg.NewTrans2Txt.SoundWaveView", "getActiveBundleIndex, keep! %s %s", Integer.valueOf(this.C), hVar);
            return this.C;
        }
        if (2 != iNextInt2) {
            return this.C;
        }
        int i19 = this.C + 1;
        if (!c(i19)) {
            return i19;
        }
        int i26 = this.C - 1;
        if (!c(i26)) {
            return i26;
        }
        m2.j("MicroMsg.NewTrans2Txt.SoundWaveView", "getActiveBundleIndex, keep! %s %s", Integer.valueOf(this.C), hVar);
        return this.C;
    }

    private int getBundleCount() {
        float[] fArr = j.f386994a;
        return k.MINI == this.f184847d ? 2 : 5;
    }

    private int getVolumeItemCount() {
        int bundleCount = getBundleCount();
        float[] fArr = j.f386994a;
        return bundleCount * 5;
    }

    public final void a() {
        int bundleCount = getBundleCount();
        int i16 = bundleCount / 2;
        int i17 = i16 - 1;
        if (i17 < 0) {
            i17 = 0;
        }
        int i18 = i16 + 1;
        if (i18 >= bundleCount) {
            i18 = bundleCount - 1;
        }
        h hVar = this.D;
        hVar.f386988a = i17;
        hVar.f386989b = i18;
        m2.j("MicroMsg.NewTrans2Txt.SoundWaveView", "initBaseBundleGroupInfo: %s", hVar.toString());
    }

    public final void b() {
        this.f184851h.clear();
        int volumeItemCount = getVolumeItemCount();
        for (int i16 = 0; i16 < volumeItemCount; i16++) {
            AnimatorSet animatorSet = new AnimatorSet();
            float[] fArr = j.f386994a;
            animatorSet.setStartDelay(100 * i16);
            animatorSet.setInterpolator(new LinearInterpolator());
            f fVar = new f(this, i16);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f184859s, this.f184861u);
            long j16 = 500;
            valueAnimatorOfInt.setDuration(j16);
            valueAnimatorOfInt.addUpdateListener(fVar);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.f184861u, this.f184859s);
            valueAnimatorOfInt2.setDuration(j16);
            valueAnimatorOfInt2.addUpdateListener(fVar);
            int i17 = this.f184859s;
            ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(i17, i17);
            valueAnimatorOfInt3.setDuration(1000);
            valueAnimatorOfInt3.addUpdateListener(fVar);
            animatorSet.addListener(new g(this, i16));
            animatorSet.playSequentially(valueAnimatorOfInt, valueAnimatorOfInt2, valueAnimatorOfInt3);
            this.f184851h.add(animatorSet);
        }
    }

    public final boolean c(int i16) {
        h hVar = this.D;
        return !(i16 >= hVar.f386988a && i16 <= hVar.f386989b);
    }

    public void d() {
        Iterator it = ((ArrayList) this.f184852i).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            List list = (List) it.next();
            for (int i16 = 0; i16 < list.size(); i16++) {
                list.set(i16, Float.valueOf(this.f184859s));
            }
        }
        Iterator it5 = ((ArrayList) this.f184853m).iterator();
        while (it5.hasNext()) {
            List list2 = (List) it5.next();
            for (int i17 = 0; i17 < list2.size(); i17++) {
                list2.set(i17, Float.valueOf(this.f184859s));
            }
        }
        this.f184848e = i.WAITING;
        this.C = -1;
        f();
        Iterator it6 = this.f184851h.iterator();
        while (it6.hasNext()) {
            ((AnimatorSet) it6.next()).end();
        }
        Iterator it7 = this.f184851h.iterator();
        while (it7.hasNext()) {
            ((AnimatorSet) it7.next()).start();
        }
    }

    public final void e() {
        int bundleCount = getBundleCount();
        for (int i16 = 0; i16 < bundleCount; i16++) {
            this.f184849f.set(i16, Integer.valueOf(this.f184859s));
        }
    }

    public final void f() {
        int volumeItemCount = getVolumeItemCount();
        for (int i16 = 0; i16 < volumeItemCount; i16++) {
            this.f184850g.set(i16, Integer.valueOf(this.f184859s));
        }
    }

    public final void g(float f16, List list) {
        float[] fArr = j.f386994a;
        for (int i16 = 0; i16 < 5; i16++) {
            float[] fArr2 = j.f386994a;
            int i17 = 2 - i16;
            float fPow = (float) (f16 * Math.pow(0.8f, Math.abs(i17)));
            if (2 == Math.abs(i17)) {
                postDelayed(new d(this, list, i16, fPow), 320L);
            } else if (1 == Math.abs(i17)) {
                postDelayed(new e(this, list, i16, fPow), 160L);
            } else if (Math.abs(i17) == 0) {
                list.set(i16, Float.valueOf(fPow));
            }
        }
    }

    public void h(k kVar) {
        this.f184847d = kVar;
        e();
        f();
        a();
        b();
        m2.j("MicroMsg.NewTrans2Txt.SoundWaveView", "update style %s", this.f184847d);
        requestLayout();
        d();
    }

    public void i(int i16) {
        float f16 = i16 / 100.0f;
        double d16 = f16;
        double d17 = this.A;
        Runnable runnable = this.B;
        i iVar = i.JUDGING;
        i iVar2 = i.REACTING;
        if (d16 > d17) {
            if (iVar == this.f184848e) {
                m2.j("MicroMsg.NewTrans2Txt.SoundWaveView", "cancel judging!!!", null);
                this.f184848e = iVar2;
                removeCallbacks(runnable);
            }
            if (i.WAITING == this.f184848e) {
                m2.j("MicroMsg.NewTrans2Txt.SoundWaveView", "active reacting!!!", null);
                this.f184848e = iVar2;
                Iterator it = this.f184851h.iterator();
                while (it.hasNext()) {
                    ((AnimatorSet) it.next()).end();
                }
            }
        } else if (iVar2 == this.f184848e) {
            this.f184848e = iVar;
            postDelayed(runnable, 300);
        }
        i iVar3 = this.f184848e;
        if (iVar2 == iVar3 || iVar == iVar3) {
            e();
            int interpolation = (int) (this.f184854n.getInterpolation(f16) * this.f184860t);
            int activeBundleIndex = getActiveBundleIndex();
            this.f184849f.set(activeBundleIndex, Integer.valueOf(interpolation));
            int iNextInt = new Random().nextInt(2);
            h hVar = this.D;
            int i17 = hVar.f386988a;
            float[] fArr = j.f386994a;
            if (i17 == activeBundleIndex) {
                float f17 = interpolation;
                this.f184849f.set(hVar.f386989b, Integer.valueOf((int) (fArr[iNextInt] * f17)));
                int i18 = hVar.f386989b;
                if (i18 - 1 != hVar.f386988a) {
                    this.f184849f.set(i18 - 1, Integer.valueOf((int) (f17 * fArr[1 - iNextInt])));
                }
            } else if (hVar.f386989b == activeBundleIndex) {
                float f18 = interpolation;
                this.f184849f.set(i17, Integer.valueOf((int) (fArr[iNextInt] * f18)));
                int i19 = hVar.f386988a + 1;
                if (i19 != hVar.f386989b) {
                    this.f184849f.set(i19, Integer.valueOf((int) (f18 * fArr[1 - iNextInt])));
                }
            } else {
                float f19 = interpolation;
                this.f184849f.set(i17, Integer.valueOf((int) (fArr[iNextInt] * f19)));
                this.f184849f.set(hVar.f386989b, Integer.valueOf((int) (f19 * fArr[iNextInt])));
            }
            int bundleCount = getBundleCount();
            int iNextInt2 = new Random().nextInt(2);
            List list = this.f184853m;
            float[] fArr2 = j.f386995b;
            int i26 = 0;
            if (bundleCount == 5) {
                int i27 = bundleCount / 2;
                while (i26 < bundleCount) {
                    if (c(i26)) {
                        this.f184849f.set(i26, Integer.valueOf((int) (interpolation * fArr2[iNextInt2])));
                        iNextInt2 = 1 - iNextInt2;
                    }
                    int i28 = i27 - i26;
                    if (2 == Math.abs(i28)) {
                        postDelayed(new b(this, i26), 320L);
                    } else if (1 == Math.abs(i28)) {
                        postDelayed(new c(this, i26), 160L);
                    } else if (Math.abs(i28) == 0) {
                        g(((Integer) this.f184849f.get(i26)).intValue(), (List) ((ArrayList) list).get(i26));
                    }
                    i26++;
                }
            } else {
                while (i26 < bundleCount) {
                    if (c(i26)) {
                        this.f184849f.set(i26, Integer.valueOf((int) (interpolation * fArr2[iNextInt2])));
                        iNextInt2 = 1 - iNextInt2;
                    }
                    g(((Integer) this.f184849f.get(i26)).intValue(), (List) ((ArrayList) list).get(i26));
                    i26++;
                }
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        List list;
        super.onDraw(canvas);
        i iVar = i.REACTING;
        i iVar2 = this.f184848e;
        int i16 = 0;
        if (iVar == iVar2 || i.JUDGING == iVar2) {
            int bundleCount = getBundleCount();
            for (int i17 = 0; i17 < bundleCount; i17++) {
                ((Integer) this.f184849f.get(i17)).intValue();
                float[] fArr = j.f386994a;
                int i18 = 0;
                while (true) {
                    list = this.f184852i;
                    if (i18 >= 5) {
                        break;
                    }
                    float fFloatValue = ((Float) ((List) ((ArrayList) this.f184853m).get(i17)).get(i18)).floatValue();
                    ArrayList arrayList = (ArrayList) list;
                    float fFloatValue2 = ((Float) ((List) arrayList.get(i17)).get(i18)).floatValue();
                    ((List) arrayList.get(i17)).set(i18, Float.valueOf(fFloatValue2 + ((fFloatValue - fFloatValue2) / 6.0f)));
                    i18++;
                }
                int i19 = (this.f184862v * i17) + (this.f184857q * i17);
                for (int i26 = 0; i26 < 5; i26++) {
                    int i27 = (this.f184856p * i26) + (this.f184857q * i26) + i19;
                    float fFloatValue3 = ((Float) ((List) ((ArrayList) list).get(i17)).get(i26)).floatValue();
                    float f16 = this.f184859s;
                    if (fFloatValue3 < f16) {
                        fFloatValue3 = f16;
                    }
                    float f17 = this.f184860t;
                    if (fFloatValue3 > f17) {
                        fFloatValue3 = f17;
                    }
                    float f18 = (this.f184864x - fFloatValue3) / 2.0f;
                    float f19 = i27;
                    float f26 = this.f184856p + i27;
                    float f27 = this.f184858r;
                    canvas.drawRoundRect(f19, f18, f26, f18 + fFloatValue3, f27, f27, this.f184855o);
                }
            }
        } else if (i.WAITING == iVar2) {
            int volumeItemCount = getVolumeItemCount();
            while (i16 < volumeItemCount) {
                int i28 = i16 + 1;
                int i29 = (this.f184863w - (this.f184856p * i28)) - (this.f184857q * i16);
                int iIntValue = (this.f184864x - ((Integer) this.f184850g.get(i16)).intValue()) / 2;
                int i36 = this.f184856p + i29;
                float fIntValue = ((Integer) this.f184850g.get(i16)).intValue() + iIntValue;
                int i37 = this.f184858r;
                canvas.drawRoundRect(i29, iIntValue, i36, fIntValue, i37, i37, this.f184855o);
                i16 = i28;
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (k.MINI == this.f184847d) {
            this.f184863w = lk.a(getContext(), j.f386998e);
        } else if (this.f184865y) {
            this.f184863w = lk.a(getContext(), this.f184866z);
        } else {
            this.f184863w = lk.a(getContext(), j.f386997d);
        }
        setMeasuredDimension(this.f184863w, this.f184864x);
    }

    public void setStyle(k kVar) {
        this.f184847d = kVar;
        m2.j("MicroMsg.NewTrans2Txt.SoundWaveView", "set style %s", kVar);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 == 0) {
            d();
        }
    }

    public void setVolumeChange(double d16) {
        this.A = d16;
    }

    public void setWaveColor(int i16) {
        Paint paint = this.f184855o;
        if (paint != null) {
            paint.setColor(i16);
            invalidate();
        }
    }

    public SoundWaveView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        k kVar = k.NORMAL;
        this.f184847d = kVar;
        this.f184848e = i.WAITING;
        this.f184852i = new ArrayList();
        this.f184853m = new ArrayList();
        int i17 = 0;
        this.f184865y = false;
        this.A = 0.05d;
        this.B = new a(this);
        this.C = -1;
        this.D = new h(this, null);
        float[] fArr = j.f386994a;
        int color = Color.parseColor("#000000");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vc0.a.f380928a, 0, 0);
            int i18 = typedArrayObtainStyledAttributes.getInt(1, 0);
            if (i18 == 0) {
                this.f184847d = kVar;
            } else if (i18 == 1) {
                this.f184847d = k.MINI;
            } else {
                m2.e("MicroMsg.NewTrans2Txt.SoundWaveView", "style err! %s", Integer.valueOf(i18));
            }
            int color2 = typedArrayObtainStyledAttributes.getColor(0, Color.parseColor("#000000"));
            typedArrayObtainStyledAttributes.recycle();
            m2.j("MicroMsg.NewTrans2Txt.SoundWaveView", "init style %s", this.f184847d);
            color = color2;
        }
        this.f184856p = lk.a(getContext(), 2);
        this.f184857q = lk.a(getContext(), 1);
        this.f184858r = lk.a(getContext(), 1);
        this.f184859s = lk.a(getContext(), 4);
        this.f184860t = lk.a(getContext(), 34);
        this.f184861u = lk.a(getContext(), 10);
        this.f184862v = lk.a(getContext(), j.f386996c);
        this.f184863w = lk.a(getContext(), j.f386997d);
        this.f184864x = lk.a(getContext(), 34);
        this.f184849f = new ArrayList();
        int i19 = 0;
        while (true) {
            float[] fArr2 = j.f386994a;
            if (i19 >= 5) {
                break;
            }
            this.f184849f.add(Integer.valueOf(this.f184859s));
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i26 = 0;
            while (true) {
                float[] fArr3 = j.f386994a;
                if (i26 < 5) {
                    arrayList.add(Float.valueOf(this.f184859s));
                    arrayList2.add(Float.valueOf(this.f184859s));
                    i26++;
                }
            }
            this.f184852i.add(arrayList);
            this.f184853m.add(arrayList2);
            i19++;
        }
        this.f184850g = new ArrayList();
        while (true) {
            float[] fArr4 = j.f386994a;
            if (i17 >= 25) {
                e();
                f();
                this.f184851h = new ArrayList(25);
                this.f184854n = i4.a.b(0.0f, 0.5f, 0.2f, 1.0f);
                a();
                b();
                Paint paint = new Paint(1);
                this.f184855o = paint;
                paint.setColor(color);
                this.f184855o.setAlpha(128);
                return;
            }
            this.f184850g.add(Integer.valueOf(this.f184859s));
            i17++;
        }
    }
}
