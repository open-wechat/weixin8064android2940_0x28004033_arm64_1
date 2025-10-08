package sp;

import ah0.v;
import android.graphics.RectF;
import android.text.Spannable;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.tencent.mm.autogen.mmdata.rpt.AnimateEmojiReportStruct;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.gif.u;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.q0;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    public long f357796c;

    /* renamed from: d, reason: collision with root package name */
    public int f357797d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f357798e;

    /* renamed from: f, reason: collision with root package name */
    public MMAnimateView f357799f;

    /* renamed from: g, reason: collision with root package name */
    public MMNeat7extView f357800g;

    /* renamed from: h, reason: collision with root package name */
    public q0 f357801h;

    /* renamed from: i, reason: collision with root package name */
    public u f357802i;

    /* renamed from: k, reason: collision with root package name */
    public c f357804k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f357805l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f357806m;

    /* renamed from: q, reason: collision with root package name */
    public AnimateEmojiReportStruct f357810q;

    /* renamed from: r, reason: collision with root package name */
    public f f357811r;

    /* renamed from: a, reason: collision with root package name */
    public String f357794a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f357795b = "";

    /* renamed from: j, reason: collision with root package name */
    public final RectF f357803j = new RectF();

    /* renamed from: n, reason: collision with root package name */
    public int f357807n = -16777216;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f357808o = new h(this);

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f357809p = new g(this);

    public final boolean a(MMNeat7extView mMNeat7extView) {
        q0 q0Var;
        Objects.toString(mMNeat7extView);
        if (!kotlin.jvm.internal.o.b(this.f357800g, mMNeat7extView)) {
            c();
            this.f357800g = mMNeat7extView;
            int i16 = this.f357797d;
            if (i16 == 889192497 || i16 == 922746929) {
                m2.j("MicroMsg.EmojiAnimViewHolder", "recordTextView: skip pat msg", null);
                MMNeat7extView mMNeat7extView2 = this.f357800g;
                CharSequence charSequenceA = mMNeat7extView2 != null ? mMNeat7extView2.a() : null;
                Spannable spannable = charSequenceA instanceof Spannable ? (Spannable) charSequenceA : null;
                if (spannable != null) {
                    q0[] q0VarArr = (q0[]) spannable.getSpans(0, spannable.length(), q0.class);
                    kotlin.jvm.internal.o.d(q0VarArr);
                    int length = q0VarArr.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= length) {
                            q0Var = null;
                            break;
                        }
                        q0Var = q0VarArr[i17];
                        if (q0Var.f182858e) {
                            break;
                        }
                        i17++;
                    }
                    if (q0Var != null) {
                        this.f357801h = q0Var;
                        q0Var.f182862i = Math.round(0.0f);
                        q0Var.f182863m = true;
                        MMNeat7extView mMNeat7extView3 = this.f357800g;
                        if (mMNeat7extView3 != null) {
                            mMNeat7extView3.invalidate();
                        }
                    }
                }
            } else {
                this.f357807n = mMNeat7extView != null ? mMNeat7extView.getCurrentTextColor() : this.f357807n;
                MMNeat7extView mMNeat7extView4 = this.f357800g;
                if (mMNeat7extView4 != null) {
                    mMNeat7extView4.setTextColor(0);
                }
                m2.j("MicroMsg.EmojiAnimViewHolder", "recordTextView: " + this.f357800g + ", color:" + this.f357807n, null);
            }
        }
        if (this.f357800g == null) {
            if (this.f357805l) {
                m2.j("MicroMsg.EmojiAnimViewHolder", "bindItemView: null", null);
                b();
                return true;
            }
            if (!this.f357806m) {
                v.U(200L, this.f357809p);
            }
        }
        this.f357806m = true;
        return false;
    }

    public final void b() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        v.B(this.f357808o);
        v.B(this.f357809p);
        u uVar = this.f357802i;
        if (uVar != null) {
            uVar.b();
        }
        this.f357802i = null;
        MMAnimateView mMAnimateView = this.f357799f;
        if (mMAnimateView != null) {
            mMAnimateView.setVisibility(8);
        }
        MMAnimateView mMAnimateView2 = this.f357799f;
        if (mMAnimateView2 != null && (viewPropertyAnimatorAnimate = mMAnimateView2.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        MMAnimateView mMAnimateView3 = this.f357799f;
        if (mMAnimateView3 != null) {
            mMAnimateView3.setScaleX(1.0f);
        }
        MMAnimateView mMAnimateView4 = this.f357799f;
        if (mMAnimateView4 != null) {
            mMAnimateView4.setScaleY(1.0f);
        }
        c();
        this.f357805l = false;
    }

    public final void c() {
        MMNeat7extView mMNeat7extView;
        int i16 = this.f357797d;
        if (i16 == 889192497 || i16 == 922746929) {
            m2.j("MicroMsg.EmojiAnimViewHolder", "recordTextView: skip pat msg", null);
            q0 q0Var = this.f357801h;
            if (q0Var != null) {
                q0Var.f182862i = Math.round(255.0f);
                q0Var.f182863m = false;
            }
            MMNeat7extView mMNeat7extView2 = this.f357800g;
            if (mMNeat7extView2 != null) {
                mMNeat7extView2.invalidate();
                return;
            }
            return;
        }
        MMNeat7extView mMNeat7extView3 = this.f357800g;
        int currentTextColor = mMNeat7extView3 != null ? mMNeat7extView3.getCurrentTextColor() : 0;
        if (currentTextColor == 0 && (mMNeat7extView = this.f357800g) != null) {
            mMNeat7extView.setTextColor(this.f357807n);
        }
        m2.j("MicroMsg.EmojiAnimViewHolder", "restoreTextView: " + this.f357800g + ", " + currentTextColor, null);
    }

    public final void d(float f16, float f17, int i16) {
        d dVar;
        int i17;
        MMAnimateView mMAnimateView;
        FrameLayout frameLayout;
        if (this.f357802i == null) {
            m2.j("MicroMsg.EmojiAnimViewHolder", "updateView: no drawable", null);
            return;
        }
        if (this.f357798e == null) {
            m2.j("MicroMsg.EmojiAnimViewHolder", "updateView: no rootView", null);
            return;
        }
        if (this.f357799f == null) {
            FrameLayout frameLayout2 = this.f357798e;
            MMAnimateView mMAnimateView2 = new MMAnimateView(frameLayout2 != null ? frameLayout2.getContext() : null, null);
            this.f357799f = mMAnimateView2;
            FrameLayout frameLayout3 = this.f357798e;
            if (frameLayout3 != null) {
                frameLayout3.addView(mMAnimateView2, new FrameLayout.LayoutParams(i16, i16));
            }
            MMAnimateView mMAnimateView3 = this.f357799f;
            if (mMAnimateView3 != null) {
                mMAnimateView3.setVisibility(8);
            }
        }
        MMAnimateView mMAnimateView4 = this.f357799f;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) (mMAnimateView4 != null ? mMAnimateView4.getLayoutParams() : null);
        if (layoutParams == null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i16, i16);
            MMAnimateView mMAnimateView5 = this.f357799f;
            if (mMAnimateView5 != null) {
                mMAnimateView5.setLayoutParams(layoutParams2);
            }
        } else if (layoutParams.width != i16 || layoutParams.height != i16) {
            layoutParams.width = i16;
            layoutParams.height = i16;
            MMAnimateView mMAnimateView6 = this.f357799f;
            if (mMAnimateView6 != null) {
                mMAnimateView6.setLayoutParams(layoutParams);
            }
        }
        MMAnimateView mMAnimateView7 = this.f357799f;
        if (mMAnimateView7 != null) {
            mMAnimateView7.setTranslationX(f16 - (i16 / 2));
        }
        MMAnimateView mMAnimateView8 = this.f357799f;
        if (mMAnimateView8 != null) {
            mMAnimateView8.setTranslationY(f17 - (i16 / 2));
        }
        if (this.f357805l) {
            return;
        }
        AnimateEmojiReportStruct animateEmojiReportStruct = this.f357810q;
        if (animateEmojiReportStruct != null) {
            animateEmojiReportStruct.k();
        }
        FrameLayout frameLayout4 = this.f357798e;
        if ((frameLayout4 != null && frameLayout4.getVisibility() == 8) && (frameLayout = this.f357798e) != null) {
            frameLayout.setVisibility(0);
        }
        MMAnimateView mMAnimateView9 = this.f357799f;
        if ((mMAnimateView9 != null && mMAnimateView9.getVisibility() == 8) && (mMAnimateView = this.f357799f) != null) {
            mMAnimateView.setVisibility(0);
        }
        MMAnimateView mMAnimateView10 = this.f357799f;
        if (mMAnimateView10 != null) {
            mMAnimateView10.setImageDrawable(this.f357802i);
        }
        f fVar = this.f357811r;
        if (fVar != null) {
            p pVar = ((o) fVar).f357813a.f357819f;
        }
        Runnable runnable = this.f357808o;
        v.B(runnable);
        c cVar = this.f357804k;
        if (cVar != null && (dVar = cVar.f357778d) != null && (i17 = dVar.f357779b) >= 0) {
            v.U(i17, runnable);
        }
        this.f357805l = true;
        v.B(this.f357809p);
        MMAnimateView mMAnimateView11 = this.f357799f;
        if (mMAnimateView11 != null) {
            mMAnimateView11.animate().scaleX(1.5f).scaleY(1.5f).setDuration(0L).withEndAction(new l(this, mMAnimateView11));
        }
    }
}
