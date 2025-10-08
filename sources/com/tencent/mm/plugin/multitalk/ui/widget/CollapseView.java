package com.tencent.mm.plugin.multitalk.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import k83.i1;
import k83.k;
import k83.l;
import k83.o;
import k83.p;
import k83.r;
import k83.s;
import k83.t;

/* loaded from: classes10.dex */
public class CollapseView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f141499d;

    /* renamed from: e, reason: collision with root package name */
    public final long f141500e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f141501f;

    /* renamed from: g, reason: collision with root package name */
    public RelativeLayout f141502g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f141503h;

    /* renamed from: i, reason: collision with root package name */
    public RelativeLayout f141504i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f141505m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f141506n;

    /* renamed from: o, reason: collision with root package name */
    public View f141507o;

    /* renamed from: p, reason: collision with root package name */
    public View f141508p;

    /* renamed from: q, reason: collision with root package name */
    public final float f141509q;

    /* renamed from: r, reason: collision with root package name */
    public String f141510r;

    /* renamed from: s, reason: collision with root package name */
    public ImageButton f141511s;

    /* renamed from: t, reason: collision with root package name */
    public float f141512t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f141513u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f141514v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f141515w;

    /* renamed from: x, reason: collision with root package name */
    public float f141516x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f141517y;

    public CollapseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f141500e = 200L;
        this.f141509q = 0.7f;
        this.f141513u = false;
        this.f141514v = false;
        this.f141515w = false;
        this.f141516x = 0.0f;
        this.f141517y = true;
        this.f141499d = context;
        LayoutInflater.from(context).inflate(R.layout.c39, this);
        this.f141505m = (TextView) findViewById(R.id.f43751p80);
        ImageView imageView = (ImageView) findViewById(R.id.i2s);
        this.f141506n = imageView;
        imageView.setImageDrawable(gk.e(a3.f181960a, R.raw.icons_filled_arrow, -1));
        this.f141504i = (RelativeLayout) findViewById(R.id.cgn);
        this.f141503h = (RelativeLayout) findViewById(R.id.gwx);
        ImageView imageView2 = (ImageView) findViewById(R.id.jqn);
        this.f141501f = imageView2;
        imageView2.setBackground(gk.e(context, R.raw.icons_filled_arrow, -1));
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.jqx);
        this.f141502g = relativeLayout;
        int i16 = i1.f287439k;
        View view = (View) relativeLayout.getParent();
        view.post(new l(relativeLayout, i16, view));
        this.f141502g.setOnClickListener(new k(this));
        this.f141501f.setRotation(270.0f);
        this.f141504i.setVisibility(4);
    }

    public final void a(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(oj.h(this.f141499d).x, 1073741824), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        int measuredHeight = view.getMeasuredHeight();
        View view2 = this.f141507o;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "collapse", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "collapse", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        r rVar = new r(this, view, measuredHeight);
        rVar.setDuration(this.f141500e);
        view.startAnimation(rVar);
    }

    public void b(View view) {
        int i16 = i1.f287443o;
        int i17 = i1.f287439k + ((int) ((i16 - r1) * this.f141516x));
        view.getLayoutParams().height = i17;
        view.getLayoutParams().width = i17;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        int i18 = i1.f287435g;
        layoutParams.bottomMargin = ((int) ((i1.f287436h - i18) * this.f141516x)) + i18;
        ((RelativeLayout.LayoutParams) view.getLayoutParams()).topMargin = (int) (i18 * (1.0f - this.f141516x));
        view.requestLayout();
        this.f141511s.setTag(Boolean.valueOf(i17 != i16));
    }

    public final void c(View view, float f16) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f141507o;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(oj.h(this.f141499d).x, 1073741824), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        float f17 = view.getLayoutParams().height + f16;
        float measuredHeight = view.getMeasuredHeight();
        if (f17 >= measuredHeight) {
            f17 = measuredHeight;
        } else if (f17 <= 0.0f) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f17 = 0.0f;
        }
        float f18 = f17 / measuredHeight;
        this.f141516x = f18;
        float f19 = this.f141509q;
        if (f18 >= f19) {
            View view3 = this.f141507o;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f141507o;
            float f26 = this.f141516x;
            float f27 = (((double) (f26 - f19)) + 0.1d) * 2.5d >= 1.0d ? 1.0f : 2.5f * ((f26 - f19) + 0.1f);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(Float.valueOf(f27));
            Collections.reverse(arrayList5);
            a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList5.get(0)).floatValue());
            a.f(view4, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView", "expandManual", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        ((LinearLayout.LayoutParams) view.getLayoutParams()).topMargin = (int) (this.f141516x * i1.f287438j);
        ((LinearLayout.LayoutParams) view.getLayoutParams()).bottomMargin = (int) (this.f141516x * i1.f287433e);
        view.getLayoutParams().height = (int) f17;
        view.requestLayout();
    }

    public void d(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.f141513u) {
                return;
            }
            this.f141512t = motionEvent.getRawY();
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            float rawY = motionEvent.getRawY() - this.f141512t;
            if (this.f141513u || Math.abs(rawY) >= 5.0f) {
                this.f141512t = motionEvent.getRawY();
                if (Math.abs(rawY) > 1.0f) {
                    c(this.f141504i, -rawY);
                    b(this.f141511s);
                    h();
                    if (rawY > 0.0f) {
                        this.f141513u = true;
                        this.f141515w = true;
                        this.f141514v = false;
                        return;
                    } else {
                        if (rawY < 0.0f) {
                            this.f141513u = true;
                            this.f141514v = true;
                            this.f141515w = false;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        float f16 = this.f141516x;
        float f17 = this.f141509q;
        if (f16 > f17 && f16 < 1.0f) {
            this.f141514v = true;
            this.f141515w = false;
        } else if (f16 < 1.0f - f17 && f16 > 0.0f) {
            this.f141514v = false;
            this.f141515w = true;
        } else if (f16 != 0.0f && f16 != 1.0f) {
            this.f141514v = !this.f141514v;
            this.f141515w = !this.f141515w;
        }
        if (this.f141514v && this.f141513u) {
            this.f141514v = false;
            c(this.f141504i, 9999.0f);
            b(this.f141511s);
            h();
        } else if (this.f141515w && this.f141513u) {
            this.f141515w = false;
            c(this.f141504i, -9999.0f);
            b(this.f141511s);
            h();
        }
        this.f141513u = false;
    }

    public void e() {
        if (this.f141511s.getTag() == null || this.f141511s.getTag().equals(Boolean.TRUE)) {
            f();
        }
        if (this.f141501f.getTag() == null || this.f141501f.getTag().equals(Boolean.TRUE)) {
            g();
        }
    }

    public final void f() {
        ImageButton imageButton = this.f141511s;
        if (imageButton != null) {
            Object tag = imageButton.getTag();
            long j16 = this.f141500e;
            if (tag != null) {
                Object tag2 = this.f141511s.getTag();
                Boolean bool = Boolean.TRUE;
                if (!tag2.equals(bool)) {
                    this.f141511s.setTag(bool);
                    ImageButton imageButton2 = this.f141511s;
                    p pVar = new p(this, imageButton2, i1.f287443o - i1.f287439k);
                    pVar.setDuration(j16);
                    imageButton2.startAnimation(pVar);
                    return;
                }
            }
            this.f141511s.setTag(Boolean.FALSE);
            ImageButton imageButton3 = this.f141511s;
            int i16 = i1.f287443o;
            imageButton3.measure(i16, i16);
            o oVar = new o(this, imageButton3, i16 - i1.f287439k);
            oVar.setDuration(j16);
            imageButton3.startAnimation(oVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ui.widget.CollapseView.g():void");
    }

    public void h() {
        this.f141501f.setRotation((int) (270 + (this.f141516x * 180.0f)));
        this.f141501f.setTag(Boolean.valueOf(this.f141516x == 0.0f));
        this.f141501f.requestLayout();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        d(motionEvent);
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getAction();
        d(motionEvent);
        return true;
    }

    public void setLinkToAutoMobileListener(t tVar) {
        if (findViewById(R.id.k6o) != null) {
            findViewById(R.id.k6o).setOnClickListener(new s(this, tVar));
        }
    }

    public void setRoomKey(String str) {
        this.f141510r = str;
    }
}
