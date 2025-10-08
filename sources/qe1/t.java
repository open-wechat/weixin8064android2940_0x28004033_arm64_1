package qe1;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.j2;
import com.tencent.mm.plugin.appbrand.page.x1;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class t extends FrameLayout {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f336053q = 0;

    /* renamed from: d, reason: collision with root package name */
    public final b0 f336054d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f336055e;

    /* renamed from: f, reason: collision with root package name */
    public String f336056f;

    /* renamed from: g, reason: collision with root package name */
    public int f336057g;

    /* renamed from: h, reason: collision with root package name */
    public int f336058h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f336059i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f336060m;

    /* renamed from: n, reason: collision with root package name */
    public int f336061n;

    /* renamed from: o, reason: collision with root package name */
    public s f336062o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f336063p;

    public t(Context context) {
        super(context);
        this.f336061n = 0;
        this.f336063p = new LinkedList();
        this.f336059i = new LinkedList();
        this.f336060m = new LinkedList();
        this.f336054d = new b0();
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f336055e = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        addView(linearLayout);
    }

    public static int c(Context context, int i16) {
        return Math.round(context.getResources().getDisplayMetrics().density * i16);
    }

    public void a() {
        clearAnimation();
        LinkedList linkedList = this.f336063p;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).cancel();
        }
        linkedList.clear();
    }

    public int b(String str) {
        r rVar;
        LinkedList linkedList = this.f336059i;
        String strA = ue.a0.a(str);
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                rVar = null;
                break;
            }
            rVar = (r) it.next();
            if (ue.a0.a(rVar.f336044a).equals(strA)) {
                break;
            }
        }
        return linkedList.indexOf(rVar);
    }

    public void d(boolean z16) {
        FrameLayout frameLayout;
        if (!x3.e()) {
            x3.h(new l(this, z16));
            return;
        }
        if (getParent() instanceof q) {
            j2 j2Var = (j2) ((q) getParent());
            if (z16) {
                x1 x1Var = j2Var.f81678d;
                if (!"top".equals(x1Var.getContainer().getAppConfig().e().f258249a) && (frameLayout = x1Var.f82132l1) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) x1Var.f82132l1.getLayoutParams();
                    layoutParams.removeRule(2);
                    layoutParams.addRule(12);
                    x1Var.f82142x0.bringToFront();
                    x1Var.f82132l1.requestLayout();
                }
            } else {
                j2Var.getClass();
            }
        }
        if (!z16) {
            setVisibility(8);
            if (getParent() instanceof q) {
                ((q) getParent()).getClass();
                return;
            }
            return;
        }
        float[] fArr = new float[2];
        fArr[0] = 0.0f;
        fArr[1] = getHeight() * ("top".equals(this.f336056f) ? -1 : 1);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", fArr);
        objectAnimatorOfFloat.setDuration(250L);
        m mVar = new m(this);
        a();
        this.f336063p.add(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(new a(this, mVar, objectAnimatorOfFloat));
        objectAnimatorOfFloat.start();
    }

    public final void e(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    public void f(int i16) {
        LinkedList linkedList = this.f336059i;
        ((r) linkedList.get(this.f336061n)).f336048e = false;
        if (i16 <= 0 || i16 >= linkedList.size()) {
            this.f336061n = 0;
        } else {
            this.f336061n = i16;
        }
        ((r) linkedList.get(this.f336061n)).f336048e = true;
        e(new b(this));
    }

    public final void g(View view, r rVar) {
        RelativeLayout relativeLayout;
        int i16;
        String str;
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(R.id.a0b);
        ImageView imageView = (ImageView) view.findViewById(R.id.a0c);
        TextView textView = (TextView) view.findViewById(R.id.a0a);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.a0f);
        TextView textView2 = (TextView) view.findViewById(R.id.a0g);
        View viewFindViewById = view.findViewById(R.id.a0e);
        boolean zE = is4.a.E(getContext());
        if ("top".equals(this.f336056f)) {
            view.setLayoutParams(new LinearLayout.LayoutParams(0, (int) (c(getContext(), 40) * is4.a.m(getContext())), 1.0f));
            imageView.setVisibility(8);
            textView2.setTextSize(0, c(getContext(), 14) * is4.a.m(getContext()));
            if (rVar.f336048e) {
                viewFindViewById.setBackgroundColor(this.f336058h);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                relativeLayout = relativeLayout2;
                i16 = 0;
                str = "top";
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar", "setItemView", "(Landroid/view/View;Lcom/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar$TabItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar", "setItemView", "(Landroid/view/View;Lcom/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar$TabItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                relativeLayout = relativeLayout2;
                i16 = 0;
                str = "top";
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar", "setItemView", "(Landroid/view/View;Lcom/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar$TabItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar", "setItemView", "(Landroid/view/View;Lcom/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar$TabItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            relativeLayout = relativeLayout2;
            i16 = 0;
            str = "top";
            if (rVar.f336045b.a() != null) {
                String str2 = rVar.f336047d;
                if (str2 == null || str2.equals("")) {
                    view.setLayoutParams(new LinearLayout.LayoutParams(0, (int) (c(getContext(), 48) * is4.a.m(getContext())), 1.0f));
                    imageView.setVisibility(0);
                    int iB = zE ? is4.a.b(getContext(), 34) : is4.a.b(getContext(), 28);
                    imageView.getLayoutParams().width = iB;
                    imageView.getLayoutParams().height = iB;
                    textView2.setVisibility(8);
                } else {
                    view.setLayoutParams(new LinearLayout.LayoutParams(0, (int) (c(getContext(), 56) * is4.a.m(getContext())), 1.0f));
                    imageView.setVisibility(0);
                    int iB2 = zE ? is4.a.b(getContext(), 34) : is4.a.b(getContext(), 28);
                    imageView.getLayoutParams().width = iB2;
                    imageView.getLayoutParams().height = iB2;
                    textView2.setVisibility(0);
                    textView2.setTextSize(0, c(getContext(), 12) * is4.a.m(getContext()));
                }
            } else {
                String str3 = rVar.f336047d;
                if (str3 != null && !str3.equals("")) {
                    view.setLayoutParams(new LinearLayout.LayoutParams(0, (int) (c(getContext(), 49) * is4.a.m(getContext())), 1.0f));
                    imageView.setVisibility(8);
                    textView2.setVisibility(0);
                    textView2.setTextSize(0, c(getContext(), 16) * is4.a.m(getContext()));
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar", "setItemView", "(Landroid/view/View;Lcom/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar$TabItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar", "setItemView", "(Landroid/view/View;Lcom/tencent/mm/plugin/appbrand/widget/tabbar/AppBrandPageTabBar$TabItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Drawable background = textView.getBackground();
        if (background != null) {
            background.setColorFilter(rVar.f336051h, PorterDuff.Mode.SRC_ATOP);
        }
        textView.setVisibility(rVar.f336050g.isEmpty() ? 4 : i16);
        textView.setText(rVar.f336050g);
        textView.setTextColor(rVar.f336052i);
        if (!rVar.f336049f) {
            i16 = 4;
        }
        imageView2.setVisibility(i16);
        if (!rVar.f336048e || rVar.f336046c.a() == null) {
            rVar.f336045b.f336070f = new d(this, imageView);
            rVar.f336045b.b();
        } else {
            rVar.f336046c.f336070f = new c(this, imageView);
            rVar.f336046c.b();
        }
        textView2.setText(rVar.f336047d);
        if (rVar.f336048e) {
            textView2.setTextColor(this.f336058h);
        } else {
            textView2.setTextColor(this.f336057g);
        }
        if (str.equals(this.f336056f)) {
            return;
        }
        textView2.post(new e(this, zE, textView2, imageView, textView, relativeLayout, imageView2));
    }

    public String getPosition() {
        return this.f336056f;
    }

    public final void h(int i16, String str, y yVar, y yVar2, boolean z16) {
        LinkedList linkedList = this.f336059i;
        if (i16 >= linkedList.size()) {
            return;
        }
        r rVar = (r) linkedList.get(i16);
        if (str == null) {
            str = rVar.f336047d;
        }
        rVar.f336047d = str;
        if (yVar != null && (yVar.a() != null || z16)) {
            rVar.f336045b = yVar;
        }
        if (yVar2 != null && (yVar2.a() != null || z16)) {
            rVar.f336046c = yVar2;
        }
        e(new b(this));
    }

    public void i(boolean z16) {
        if (!x3.e()) {
            x3.h(new n(this, z16));
            return;
        }
        if (getParent() instanceof q) {
            ((j2) ((q) getParent())).f81678d.f82142x0.bringToFront();
        }
        if (!z16) {
            setVisibility(0);
            setTranslationY(0.0f);
            if (getParent() instanceof q) {
                ((j2) ((q) getParent())).a(this, false);
                return;
            }
            return;
        }
        float[] fArr = new float[2];
        fArr[0] = getHeight() * ("top".equals(this.f336056f) ? -1 : 1);
        fArr[1] = 0.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", fArr);
        objectAnimatorOfFloat.setDuration(250L);
        post(new p(this, objectAnimatorOfFloat));
    }

    public void setClickListener(s sVar) {
        this.f336062o = sVar;
    }

    public void setPosition(String str) {
        this.f336056f = str;
    }
}
