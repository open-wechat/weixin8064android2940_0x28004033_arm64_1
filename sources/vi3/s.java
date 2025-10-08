package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.Range;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import tw4.u7;

/* loaded from: classes13.dex */
public final class s implements ki3.r2, View.OnClickListener {
    public Range A;
    public View B;
    public TextView C;
    public int D;
    public boolean E;
    public boolean F;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f382692d;

    /* renamed from: e, reason: collision with root package name */
    public final li3.a f382693e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f382694f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f382695g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f382696h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f382697i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f382698m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f382699n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f382700o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f382701p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f382702q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f382703r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f382704s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f382705t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f382706u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f382707v;

    /* renamed from: w, reason: collision with root package name */
    public final Drawable f382708w;

    /* renamed from: x, reason: collision with root package name */
    public final HashMap f382709x;

    /* renamed from: y, reason: collision with root package name */
    public float f382710y;

    /* renamed from: z, reason: collision with root package name */
    public float f382711z;

    public s(ViewGroup parent, ui3.z status, li3.a kitContext) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        this.f382692d = parent;
        this.f382693e = kitContext;
        this.f382694f = oh5.h.a(new c(this));
        this.f382695g = oh5.h.a(new d(this));
        this.f382696h = oh5.h.a(new e(this));
        this.f382697i = oh5.h.a(new f(this));
        this.f382698m = oh5.h.a(new q(this));
        this.f382699n = oh5.h.a(new r(this));
        this.f382700o = oh5.h.a(new k(this));
        this.f382701p = oh5.h.a(new l(this));
        this.f382702q = oh5.h.a(new m(this));
        this.f382703r = oh5.h.a(new n(this));
        this.f382704s = oh5.h.a(new o(this));
        this.f382705t = oh5.h.a(new p(this));
        this.f382706u = oh5.h.a(new i(this));
        this.f382707v = oh5.h.a(new j(this));
        this.f382708w = is4.a.i(parent.getContext(), R.drawable.f37730fj);
        this.f382709x = new HashMap();
    }

    public static final void a(s sVar, View view) {
        sVar.getClass();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "showIndicator", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "showIndicator", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.animate().alpha(1.0f).start();
    }

    public final View b() {
        Object value = ((oh5.n) this.f382694f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View c() {
        Object value = ((oh5.n) this.f382695g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View d() {
        Object value = ((oh5.n) this.f382697i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final String e() {
        if (this.f382711z % ((float) 1) == 0.0f) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append((int) this.f382711z);
            sb6.append('x');
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.f382711z);
        sb7.append('x');
        return sb7.toString();
    }

    public final View f() {
        Object value = ((oh5.n) this.f382706u).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View g() {
        Object value = ((oh5.n) this.f382700o).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View h() {
        Object value = ((oh5.n) this.f382702q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View i() {
        Object value = ((oh5.n) this.f382704s).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View j() {
        Object value = ((oh5.n) this.f382698m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void k() {
        View view = this.B;
        if (view != null) {
            view.setBackground(null);
        }
        Float f16 = (Float) this.f382709x.get(Integer.valueOf(this.D));
        if (f16 != null) {
            TextView textView = this.C;
            if (textView != null) {
                float fFloatValue = f16.floatValue();
                textView.setText(fFloatValue < 1.0f ? String.valueOf(fFloatValue) : String.valueOf((int) fFloatValue));
            }
            TextView textView2 = this.C;
            if (textView2 == null) {
                return;
            }
            textView2.setTypeface(Typeface.defaultFromStyle(0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l() {
        /*
            r18 = this;
            r0 = r18
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "showIndicatorFoldCenter >> "
            r1.<init>(r2)
            float r2 = r0.f382711z
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.CameraKitIndicatorPlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            android.util.Range r1 = r0.A
            r2 = 0
            if (r1 == 0) goto L2c
            float r3 = r0.f382711z
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            boolean r1 = r1.contains(r3)
            r3 = 1
            if (r1 != r3) goto L2c
            goto L2d
        L2c:
            r3 = r2
        L2d:
            if (r3 == 0) goto Ld4
            oh5.g r1 = r0.f382696h
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.String r3 = "getValue(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0.m(r1)
            android.view.View r1 = r18.c()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r11.add(r3)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r4 = r11.toArray()
            java.lang.String r5 = "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin"
            java.lang.String r6 = "showIndicatorFoldCenter"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setAlpha"
            java.lang.String r10 = "(F)V"
            r3 = r1
            ie0.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r3 = r11.get(r2)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            r1.setAlpha(r3)
            java.lang.String r4 = "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin"
            java.lang.String r5 = "showIndicatorFoldCenter"
            java.lang.String r6 = "()V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setAlpha"
            java.lang.String r9 = "(F)V"
            r3 = r1
            ie0.a.f(r3, r4, r5, r6, r7, r8, r9)
            android.view.View r1 = r18.c()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r3.add(r4)
            java.util.Collections.reverse(r3)
            java.lang.Object[] r11 = r3.toArray()
            java.lang.String r12 = "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin"
            java.lang.String r13 = "showIndicatorFoldCenter"
            java.lang.String r14 = "()V"
            java.lang.String r15 = "android/view/View_EXEC_"
            java.lang.String r16 = "setVisibility"
            java.lang.String r17 = "(I)V"
            r10 = r1
            ie0.a.d(r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.Object r2 = r3.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setVisibility(r2)
            java.lang.String r11 = "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin"
            java.lang.String r12 = "showIndicatorFoldCenter"
            java.lang.String r13 = "()V"
            java.lang.String r14 = "android/view/View_EXEC_"
            java.lang.String r15 = "setVisibility"
            java.lang.String r16 = "(I)V"
            ie0.a.f(r10, r11, r12, r13, r14, r15, r16)
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vi3.s.l():void");
    }

    public final void m(TextView textView) {
        if (textView != null) {
            textView.setText(e());
            textView.setTypeface(Typeface.defaultFromStyle(this.f382711z >= 100.0f ? 0 : 1));
        }
    }

    public final void n() {
        int iIntValue;
        HashMap map = this.f382709x;
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                iIntValue = -1;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((Number) entry.getValue()).floatValue() >= this.f382711z) {
                iIntValue = ((Number) entry.getKey()).intValue();
                break;
            }
        }
        if (iIntValue == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CameraKitIndicatorPlugin", "no find select type", null);
            return;
        }
        if (iIntValue == this.D) {
            m(this.C);
            return;
        }
        View view = this.B;
        if (view != null) {
            view.setBackground(null);
        }
        Float f16 = (Float) map.get(Integer.valueOf(this.D));
        if (f16 != null) {
            TextView textView = this.C;
            if (textView != null) {
                float fFloatValue = f16.floatValue();
                textView.setText(fFloatValue < 1.0f ? String.valueOf(fFloatValue) : String.valueOf((int) fFloatValue));
            }
            TextView textView2 = this.C;
            if (textView2 != null) {
                textView2.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
        this.D = iIntValue;
        if (iIntValue == 1) {
            Object value = ((oh5.n) this.f382699n).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            this.C = (TextView) value;
            this.B = j();
        } else if (iIntValue == 2) {
            Object value2 = ((oh5.n) this.f382701p).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            this.C = (TextView) value2;
            this.B = g();
        } else if (iIntValue == 3) {
            this.B = h();
            Object value3 = ((oh5.n) this.f382703r).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            this.C = (TextView) value3;
        } else if (iIntValue == 4) {
            this.B = i();
            Object value4 = ((oh5.n) this.f382705t).getValue();
            kotlin.jvm.internal.o.f(value4, "getValue(...)");
            this.C = (TextView) value4;
        } else if (iIntValue == 5) {
            this.B = f();
            Object value5 = ((oh5.n) this.f382707v).getValue();
            kotlin.jvm.internal.o.f(value5, "getValue(...)");
            this.C = (TextView) value5;
        }
        View view2 = this.B;
        if (view2 != null) {
            view2.setBackground(this.f382708w);
        }
        m(this.C);
    }

    @Override // ki3.r2
    public void onAttach() {
        if (d().getVisibility() == 0 && this.E) {
            View viewD = d();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "resetIndicator", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewD, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "resetIndicator", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.F = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        int id6 = v16.getId();
        if (id6 == R.id.hca) {
            n();
            View viewC = c();
            viewC.animate().alpha(0.0f).withEndAction(new a(viewC)).start();
            View viewD = d();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewD, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "showUnFoldIndicatorWithAni", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewD, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "showUnFoldIndicatorWithAni", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(d(), "scaleX", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(d(), "alpha", 0.0f, 1.0f);
            this.f382710y = d().getWidth() / 2.0f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitIndicatorPlugin", "showUnFoldIndicatorWithAni >> " + this.f382710y, null);
            d().setPivotX(this.f382710y);
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.start();
        } else {
            HashMap map = this.f382709x;
            Drawable drawable = this.f382708w;
            li3.a aVar = this.f382693e;
            ViewGroup viewGroup = this.f382692d;
            if (id6 == R.id.mkb) {
                if (this.D != 1) {
                    Float f16 = (Float) map.get(1);
                    if (f16 == null || !aVar.f298283e.g(f16.floatValue())) {
                        u7.m(viewGroup.getContext(), is4.a.r(viewGroup.getContext(), R.string.hmk));
                    } else {
                        j().setBackground(drawable);
                        k();
                        this.D = 1;
                        Object value = ((oh5.n) this.f382699n).getValue();
                        kotlin.jvm.internal.o.f(value, "getValue(...)");
                        this.C = (TextView) value;
                        this.B = j();
                        this.f382711z = f16.floatValue();
                        m(this.C);
                    }
                }
            } else if (id6 == R.id.mjm) {
                if (this.D != 2) {
                    Float f17 = (Float) map.get(2);
                    if (f17 == null || !aVar.f298283e.g(f17.floatValue())) {
                        u7.m(viewGroup.getContext(), is4.a.r(viewGroup.getContext(), R.string.hmk));
                    } else {
                        g().setBackground(drawable);
                        k();
                        this.D = 2;
                        Object value2 = ((oh5.n) this.f382701p).getValue();
                        kotlin.jvm.internal.o.f(value2, "getValue(...)");
                        this.C = (TextView) value2;
                        this.B = g();
                        this.f382711z = f17.floatValue();
                        m(this.C);
                    }
                }
            } else if (id6 == R.id.f43082mk5) {
                if (this.D != 3) {
                    Float f18 = (Float) map.get(3);
                    if (f18 == null || !aVar.f298283e.g(f18.floatValue())) {
                        u7.m(viewGroup.getContext(), is4.a.r(viewGroup.getContext(), R.string.hmk));
                    } else {
                        h().setBackground(drawable);
                        k();
                        this.D = 3;
                        Object value3 = ((oh5.n) this.f382703r).getValue();
                        kotlin.jvm.internal.o.f(value3, "getValue(...)");
                        this.C = (TextView) value3;
                        this.B = h();
                        this.f382711z = f18.floatValue();
                        m(this.C);
                    }
                }
            } else if (id6 == R.id.mk8) {
                if (this.D != 4) {
                    Float f19 = (Float) map.get(4);
                    if (f19 == null || !aVar.f298283e.g(f19.floatValue())) {
                        u7.m(viewGroup.getContext(), is4.a.r(viewGroup.getContext(), R.string.hmk));
                    } else {
                        i().setBackground(drawable);
                        k();
                        this.D = 4;
                        Object value4 = ((oh5.n) this.f382705t).getValue();
                        kotlin.jvm.internal.o.f(value4, "getValue(...)");
                        this.C = (TextView) value4;
                        this.B = i();
                        this.f382711z = f19.floatValue();
                        m(this.C);
                    }
                }
            } else if (id6 == R.id.f43072mj3 && this.D != 5) {
                Float f26 = (Float) map.get(5);
                if (f26 == null || !aVar.f298283e.g(f26.floatValue())) {
                    u7.m(viewGroup.getContext(), is4.a.r(viewGroup.getContext(), R.string.hmk));
                } else {
                    f().setBackground(drawable);
                    k();
                    this.D = 5;
                    Object value5 = ((oh5.n) this.f382707v).getValue();
                    kotlin.jvm.internal.o.f(value5, "getValue(...)");
                    this.C = (TextView) value5;
                    this.B = f();
                    this.f382711z = f26.floatValue();
                    m(this.C);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onDetach() {
        this.F = true;
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        c().setOnClickListener(this);
        this.f382693e.D3(10, new g(this));
        d().setOnClickListener(h.f382549d);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.E) {
            View viewB = b();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (i16 == 0) {
                View viewB2 = b();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewB2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewB2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewB2, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                View viewD = d();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(viewD, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewD.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewD, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                l();
            }
        }
    }
}
