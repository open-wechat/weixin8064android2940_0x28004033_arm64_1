package h23;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.MaskFilterSpan;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BaseInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.n0;

/* loaded from: classes10.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final Context f258514a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f258515b;

    /* renamed from: c, reason: collision with root package name */
    public final List f258516c;

    /* renamed from: d, reason: collision with root package name */
    public long f258517d;

    /* renamed from: e, reason: collision with root package name */
    public PointF f258518e;

    /* renamed from: f, reason: collision with root package name */
    public float f258519f;

    /* renamed from: g, reason: collision with root package name */
    public float f258520g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f258521h;

    /* renamed from: i, reason: collision with root package name */
    public BaseInterpolator f258522i;

    /* renamed from: j, reason: collision with root package name */
    public int f258523j;

    /* renamed from: k, reason: collision with root package name */
    public Typeface f258524k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f258525l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f258526m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f258527n;

    /* renamed from: o, reason: collision with root package name */
    public final long f258528o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f258529p;

    public s(Context context, FrameLayout layout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(layout, "layout");
        this.f258514a = context;
        this.f258515b = layout;
        this.f258516c = new ArrayList();
        this.f258517d = 300L;
        this.f258518e = new PointF(0.0f, 0.0f);
        this.f258519f = 12.0f;
        this.f258520g = 1.0f;
        this.f258522i = new LinearInterpolator();
        this.f258523j = context.getResources().getColor(R.color.FG_0);
        this.f258525l = true;
        this.f258526m = true;
        this.f258528o = 2000L;
    }

    public static final void a(s sVar, k kVar) {
        if (!sVar.f258527n || dw4.b.f216875a.g(true)) {
            sVar.f258529p = true;
            return;
        }
        int iB = is4.a.b(sVar.f258514a, 10);
        float f16 = kVar.f258489b.x;
        kotlin.jvm.internal.o.d(kVar.f258492e);
        float width = f16 - (r3.getWidth() / 2);
        ji5.k kVar2 = new ji5.k(-iB, iB);
        hi5.d dVar = hi5.e.f262034d;
        float fI = width + ji5.p.i(kVar2, dVar);
        float f17 = kVar.f258489b.y;
        kotlin.jvm.internal.o.d(kVar.f258492e);
        float height = (f17 - (r7.getHeight() / 2)) + ji5.p.i(new ji5.k(r5, iB), dVar);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kVar.f258492e, "translationX", fI);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(kVar.f258492e, "translationY", height);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(sVar.f258528o);
        animatorSet.setInterpolator(new AccelerateInterpolator());
        animatorSet.addListener(new p(new WeakReference(sVar), new WeakReference(kVar)));
        kVar.f258495h = animatorSet;
        animatorSet.start();
    }

    public final void b(k kVar) {
        boolean z16 = this.f258526m;
        FrameLayout frameLayout = this.f258515b;
        List list = this.f258516c;
        if (z16) {
            m2.j("MicroMsg.WalletTextAnimator", hashCode() + " removeText:" + kVar.f258488a + " tvList:" + ((ArrayList) list).size() + " layout count:" + frameLayout.getChildCount(), null);
        }
        kVar.f258494g = 5;
        AnimatorSet animatorSet = kVar.f258495h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        frameLayout.removeView(kVar.f258492e);
        ((ArrayList) list).remove(kVar);
        if (this.f258526m) {
            m2.j("MicroMsg.WalletTextAnimator", hashCode() + " removeText2:" + kVar.f258488a + " tvList:" + ((ArrayList) list).size() + " layout count:" + frameLayout.getChildCount(), null);
        }
    }

    public final void c(k walletText) {
        kotlin.jvm.internal.o.g(walletText, "walletText");
        boolean z16 = this.f258526m;
        FrameLayout frameLayout = this.f258515b;
        String str = walletText.f258488a;
        if (z16) {
            m2.j("MicroMsg.WalletTextAnimator", "shootText:" + str + " to " + walletText.f258489b + " tvList:" + ((ArrayList) this.f258516c).size() + " child:" + frameLayout.getChildCount(), null);
        }
        Context context = this.f258514a;
        TextView textView = new TextView(context);
        textView.setTextSize(1, this.f258519f);
        textView.setX(this.f258518e.x);
        textView.setY(this.f258518e.y);
        if (this.f258525l) {
            textView.setLayoutParams(new FrameLayout.LayoutParams(is4.a.a(context, this.f258519f), -2));
            textView.setEms(1);
        } else {
            textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        }
        textView.setGravity(17);
        textView.setAlpha(0.0f);
        textView.setImportantForAccessibility(2);
        textView.setTextColor(this.f258523j);
        Typeface typeface = this.f258524k;
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        float f16 = walletText.f258493f;
        if (f16 > 0.01d) {
            textView.setLayerType(1, null);
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new MaskFilterSpan(new BlurMaskFilter(f16, BlurMaskFilter.Blur.NORMAL)), 0, spannableString.length(), 33);
            textView.setText(spannableString);
        } else {
            textView.setText(str);
        }
        textView.setLineSpacing(0.0f, 0.8f);
        frameLayout.addView(textView);
        walletText.f258492e = textView;
        textView.post(new o(textView, this, walletText));
    }

    public final void d(boolean z16) {
        m2.j("MicroMsg.WalletTextAnimator", hashCode() + " stopAll withAnimation:" + z16, null);
        this.f258529p = true;
        List list = this.f258516c;
        if (z16) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((k) it.next()).f258494g = 4;
            }
            List listQ0 = n0.Q0(list);
            valueAnimatorOfFloat.addUpdateListener(new q(listQ0));
            valueAnimatorOfFloat.addListener(new r(valueAnimatorOfFloat, listQ0, this));
            valueAnimatorOfFloat.start();
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" removeAllText size:");
        ArrayList arrayList = (ArrayList) list;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.WalletTextAnimator", sb6.toString(), null);
        Iterator it5 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            FrameLayout frameLayout = this.f258515b;
            if (!zHasNext) {
                frameLayout.removeAllViews();
                return;
            }
            k kVar = (k) it5.next();
            kVar.f258494g = 5;
            AnimatorSet animatorSet = kVar.f258495h;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            frameLayout.removeView(kVar.f258492e);
            it5.remove();
        }
    }
}
