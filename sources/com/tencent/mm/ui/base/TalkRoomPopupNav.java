package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import nx4.c;
import rt.z;
import tw4.d9;
import tw4.e9;
import tw4.f9;
import tw4.g9;
import tw4.h9;
import tw4.i9;

/* loaded from: classes7.dex */
public class TalkRoomPopupNav extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public i9 f186091d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f186092e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f186093f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f186094g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f186095h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f186096i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f186097m;

    /* renamed from: n, reason: collision with root package name */
    public View f186098n;

    /* renamed from: o, reason: collision with root package name */
    public Button f186099o;

    /* renamed from: p, reason: collision with root package name */
    public WeImageView f186100p;

    /* renamed from: q, reason: collision with root package name */
    public WeImageView f186101q;

    /* renamed from: r, reason: collision with root package name */
    public View f186102r;

    /* renamed from: s, reason: collision with root package name */
    public View f186103s;

    /* renamed from: t, reason: collision with root package name */
    public WeImageView f186104t;

    /* renamed from: u, reason: collision with root package name */
    public c f186105u;

    /* renamed from: v, reason: collision with root package name */
    public int f186106v;

    /* renamed from: w, reason: collision with root package name */
    public Animation f186107w;

    public TalkRoomPopupNav(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        b();
    }

    public void a() {
        View view = this.f186102r;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/TalkRoomPopupNav", "hideTipsBarBackground", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/ui/base/TalkRoomPopupNav", "hideTipsBarBackground", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void b() {
        View.inflate(getContext(), getInitViewLayout(), this);
        this.f186103s = findViewById(R.id.aun);
        this.f186092e = (LinearLayout) findViewById(R.id.f42447k54);
        this.f186093f = (LinearLayout) findViewById(R.id.f42448k55);
        this.f186094g = (LinearLayout) findViewById(R.id.czs);
        this.f186095h = (LinearLayout) findViewById(R.id.h9u);
        this.f186096i = (LinearLayout) findViewById(R.id.h9w);
        this.f186097m = (LinearLayout) findViewById(R.id.h9v);
        this.f186098n = findViewById(R.id.f40186b02);
        this.f186099o = (Button) findViewById(R.id.b08);
        this.f186104t = (WeImageView) findViewById(R.id.a4f);
        this.f186100p = (WeImageView) findViewById(R.id.nxz);
        WeImageView weImageView = (WeImageView) findViewById(R.id.f43412ny0);
        this.f186101q = weImageView;
        weImageView.setVisibility(8);
        this.f186092e.setOnClickListener(new d9(this));
        View view = this.f186102r;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/TalkRoomPopupNav", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/ui/base/TalkRoomPopupNav", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i16 = this.f186092e.getLayoutParams().height;
        int i17 = this.f186094g.getLayoutParams().height;
        ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay().getMetrics(new DisplayMetrics());
        this.f186106v = (int) Math.floor((r0.widthPixels - lk.a(getContext(), 56)) / lk.a(getContext(), 48));
    }

    public void c(int i16, int i17) {
        if (i16 < 0) {
            WeImageView weImageView = this.f186101q;
            if (weImageView != null) {
                weImageView.setVisibility(8);
                return;
            }
            return;
        }
        WeImageView weImageView2 = this.f186101q;
        if (weImageView2 != null) {
            weImageView2.setImageResource(i16);
            this.f186101q.setIconColor(i17);
            this.f186101q.setVisibility(0);
        }
    }

    public void d(List list) {
        boolean z16;
        LinearLayout linearLayout = this.f186095h;
        boolean z17 = true;
        int i16 = 0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            z16 = false;
        } else {
            this.f186095h.removeAllViews();
            z16 = true;
        }
        LinearLayout linearLayout2 = this.f186096i;
        if (linearLayout2 != null && linearLayout2.getVisibility() == 0) {
            this.f186096i.removeAllViews();
            z16 = true;
        }
        LinearLayout linearLayout3 = this.f186097m;
        if (linearLayout3 == null || linearLayout3.getVisibility() != 0) {
            z17 = z16;
        } else {
            this.f186097m.removeAllViews();
        }
        if (z17) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ImageView imageView = new ImageView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(is4.a.b(a3.f181960a, 40), is4.a.b(a3.f181960a, 40));
                layoutParams.rightMargin = is4.a.b(a3.f181960a, 8);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setLayoutParams(layoutParams);
                int i17 = this.f186106v;
                if (i16 < i17) {
                    this.f186095h.addView(imageView);
                } else if (i16 >= i17 && i16 < i17 * 2) {
                    this.f186096i.addView(imageView);
                } else if (i16 >= i17 * 2 && i16 < i17 * 3) {
                    this.f186097m.addView(imageView);
                }
                ((w) ((z) n0.c(z.class))).aa(imageView, str);
                i16++;
            }
        }
    }

    public final void e(boolean z16) {
        View view = this.f186102r;
        if (view != null) {
            if (!z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/TalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view, "com/tencent/mm/ui/base/TalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f186103s;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/base/TalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    a.f(view2, "com/tencent/mm/ui/base/TalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                LinearLayout linearLayout = this.f186092e;
                if (linearLayout != null) {
                    linearLayout.setBackgroundResource(R.drawable.b7a);
                }
                WeImageView weImageView = this.f186104t;
                if (weImageView != null) {
                    weImageView.setVisibility(0);
                    return;
                }
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/base/TalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view, "com/tencent/mm/ui/base/TalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f186103s;
            if (view3 != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                a.d(view3, arrayList4.toArray(), "com/tencent/mm/ui/base/TalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                a.f(view3, "com/tencent/mm/ui/base/TalkRoomPopupNav", "showRootTipsBarBg", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            LinearLayout linearLayout2 = this.f186092e;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundColor(0);
            }
            WeImageView weImageView2 = this.f186104t;
            if (weImageView2 != null) {
                weImageView2.setVisibility(4);
            }
            c cVar = this.f186105u;
            if (cVar != null) {
                cVar.w();
            }
        }
    }

    public void f(long j16) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.f34701dc);
        animationLoadAnimation.setDuration(j16);
        this.f186094g.startAnimation(animationLoadAnimation);
    }

    public void g(long j16) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.f34705dg);
        this.f186107w = animationLoadAnimation;
        animationLoadAnimation.setDuration(j16);
        this.f186107w.setAnimationListener(new h9(this));
        this.f186094g.startAnimation(this.f186107w);
    }

    public WeImageView getArrowImg() {
        return this.f186104t;
    }

    public Button getBtnEnter() {
        return this.f186099o;
    }

    public int getInitViewLayout() {
        return R.layout.cxq;
    }

    public void h() {
        this.f186093f.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.f34630bc));
    }

    public void i() {
    }

    public void j(String str, List list, long j16) throws Resources.NotFoundException {
        this.f186099o.setOnClickListener(new e9(this, str));
        this.f186098n.setOnClickListener(new f9(this));
        View view = this.f186102r;
        if (view != null) {
            view.setOnClickListener(new g9(this));
        }
        int i16 = 0;
        if (this.f186094g.getVisibility() != 0) {
            this.f186094g.setVisibility(0);
            e(true);
            f(j16);
            View view2 = this.f186102r;
            if (view2 != null) {
                view2.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.f34630bc));
            }
        }
        this.f186095h.setVisibility(0);
        this.f186095h.removeAllViews();
        if (list != null) {
            if (list.size() > this.f186106v) {
                this.f186096i.setVisibility(0);
                this.f186096i.removeAllViews();
            }
            if (list.size() > this.f186106v * 2) {
                this.f186097m.setVisibility(0);
                this.f186097m.removeAllViews();
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            ImageView imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(is4.a.b(a3.f181960a, 40), is4.a.b(a3.f181960a, 40));
            layoutParams.rightMargin = is4.a.b(a3.f181960a, 8);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setLayoutParams(layoutParams);
            int i17 = this.f186106v;
            if (i16 < i17) {
                this.f186095h.addView(imageView);
            } else if (i16 >= i17 && i16 < i17 * 2) {
                this.f186096i.addView(imageView);
            } else if (i16 >= i17 * 2 && i16 < i17 * 3) {
                this.f186097m.addView(imageView);
            }
            ((w) ((z) n0.c(z.class))).aa(imageView, str2);
            i16++;
        }
    }

    public void k(long j16) {
        e(false);
        if (this.f186094g.getVisibility() == 0) {
            g(j16);
        } else {
            h();
        }
        this.f186092e.setClickable(true);
    }

    public void setBgViewResource(int i16) {
        LinearLayout linearLayout = this.f186092e;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(i16);
        }
    }

    public void setChattingContext(c cVar) {
        this.f186105u = cVar;
    }

    public void setDialogContent(String str) {
        ((TextView) findViewById(R.id.omc)).setText(str);
    }

    public void setNavContent(String str) {
        ((TextView) findViewById(R.id.oob)).setText(str);
    }

    public void setOnClickListener(i9 i9Var) {
        this.f186091d = i9Var;
    }

    public void setRootTipsBarBackground(View view) {
        this.f186102r = view;
    }

    public TalkRoomPopupNav(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }
}
