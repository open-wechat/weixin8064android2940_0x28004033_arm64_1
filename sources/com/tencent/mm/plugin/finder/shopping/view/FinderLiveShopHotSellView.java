package com.tencent.mm.plugin.finder.shopping.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentLinkedDeque;
import je0.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import md2.j4;
import md2.k4;
import oh5.g;
import oh5.h;
import org.chromium.base.BaseSwitches;
import ph5.z;
import s65.i2;
import s65.k2;
import s65.x5;
import th5.n;
import uh5.a;
import uh5.f;
import uk2.i3;
import us4.m;
import wq4.cu2;
import x52.nl;
import zk2.a1;
import zk2.c1;
import zk2.e1;
import zk2.f1;
import zk2.g1;
import zk2.h1;
import zk2.i1;
import zk2.j1;
import zk2.l1;
import zk2.p0;
import zk2.q0;
import zk2.r0;
import zk2.s0;
import zk2.t0;
import zk2.u0;
import zk2.v0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003012B\u001b\b\u0016\u0012\u0006\u0010+\u001a\u00020*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u00a2\u0006\u0004\b.\u0010/R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\r8\u0006\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\r8\u0006\u00a2\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u000bR\u001d\u0010\u001b\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u000bR\u001d\u0010\u001e\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u000bR\u001d\u0010!\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u000bR\u001d\u0010$\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u000bR\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010(\u00a8\u00063"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView;", "Landroid/widget/FrameLayout;", "", "d", "Loh5/g;", "getE_A", "()I", "E_A", "Landroid/animation/ObjectAnimator;", BaseSwitches.V, "getBgEnterAlphaAnimator", "()Landroid/animation/ObjectAnimator;", "bgEnterAlphaAnimator", "", "w", "[I", "getSellDescTextSizeArray", "()[I", "sellDescTextSizeArray", "x", "getSellNumSizeArray", "sellNumSizeArray", "y", "getSellNumScalex1", "sellNumScalex1", "z", "getSellNumScaley1", "sellNumScaley1", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getSellNumAlpha1", "sellNumAlpha1", "B", "getSellNumScalex2", "sellNumScalex2", "C", "getSellNumScaley2", "sellNumScaley2", "Landroid/animation/AnimatorSet;", "D", "getSellNumAnimatorSet", "()Landroid/animation/AnimatorSet;", "sellNumAnimatorSet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "zk2/p0", "zk2/q0", "zk2/r0", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveShopHotSellView extends FrameLayout {
    public static final /* synthetic */ int H = 0;

    /* renamed from: A */
    public final g sellNumAlpha1;

    /* renamed from: B, reason: from kotlin metadata */
    public final g sellNumScalex2;

    /* renamed from: C, reason: from kotlin metadata */
    public final g sellNumScaley2;

    /* renamed from: D, reason: from kotlin metadata */
    public final g sellNumAnimatorSet;
    public final ConcurrentLinkedDeque E;
    public long F;
    public long G;

    /* renamed from: d, reason: from kotlin metadata */
    public final g E_A;

    /* renamed from: e */
    public cu2 f118861e;

    /* renamed from: f */
    public q2 f118862f;

    /* renamed from: g */
    public View f118863g;

    /* renamed from: h */
    public MMPAGView f118864h;

    /* renamed from: i */
    public TextView f118865i;

    /* renamed from: m */
    public View f118866m;

    /* renamed from: n */
    public FinderLiveGiftTextView f118867n;

    /* renamed from: o */
    public r0 f118868o;

    /* renamed from: p */
    public q0 f118869p;

    /* renamed from: q */
    public p0 f118870q;

    /* renamed from: r */
    public int f118871r;

    /* renamed from: s */
    public volatile int f118872s;

    /* renamed from: t */
    public int f118873t;

    /* renamed from: u */
    public boolean f118874u;

    /* renamed from: v */
    public final g bgEnterAlphaAnimator;

    /* renamed from: w, reason: from kotlin metadata */
    public final int[] sellDescTextSizeArray;

    /* renamed from: x, reason: from kotlin metadata */
    public final int[] sellNumSizeArray;

    /* renamed from: y, reason: from kotlin metadata */
    public final g sellNumScalex1;

    /* renamed from: z, reason: from kotlin metadata */
    public final g sellNumScaley1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShopHotSellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.E_A = h.a(new s0(this));
        y0.b();
        this.f118869p = new q0(0, 0, 0, 0, 0, 0, 63, null);
        this.bgEnterAlphaAnimator = h.a(new t0(this));
        this.sellDescTextSizeArray = new int[]{12, 10, 8};
        this.sellNumSizeArray = new int[]{12, 10};
        this.sellNumScalex1 = h.a(new g1(this));
        this.sellNumScaley1 = h.a(new i1(this));
        this.sellNumAlpha1 = h.a(new e1(this));
        this.sellNumScalex2 = h.a(new h1(this));
        this.sellNumScaley2 = h.a(new j1(this));
        this.sellNumAnimatorSet = h.a(new f1(this));
        this.E = new ConcurrentLinkedDeque();
    }

    public static final void a(FinderLiveShopHotSellView finderLiveShopHotSellView, int i16, int i17, boolean z16, boolean z17) {
        finderLiveShopHotSellView.getClass();
        if (i16 != 0) {
            if (i16 == 1) {
                if (z17) {
                    m2.j("FinderLiveShopHotSellView", "(" + finderLiveShopHotSellView.hashCode() + ")step" + finderLiveShopHotSellView.f118872s + " launchAnim!", null);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    finderLiveShopHotSellView.F = jCurrentTimeMillis;
                    finderLiveShopHotSellView.G = jCurrentTimeMillis;
                    finderLiveShopHotSellView.f118872s = i16;
                    return;
                }
                m2.j("FinderLiveShopHotSellView", "(" + finderLiveShopHotSellView.hashCode() + ")step" + finderLiveShopHotSellView.f118872s + " e:" + i17 + '-' + (System.currentTimeMillis() - finderLiveShopHotSellView.F) + " result:" + z16 + '!', null);
                return;
            }
            if (i16 != 6) {
                if (z17) {
                    finderLiveShopHotSellView.F = System.currentTimeMillis();
                    finderLiveShopHotSellView.f118872s = i16;
                    return;
                }
                m2.j("FinderLiveShopHotSellView", "(" + finderLiveShopHotSellView.hashCode() + ")step" + finderLiveShopHotSellView.f118872s + " e:" + i17 + '-' + (System.currentTimeMillis() - finderLiveShopHotSellView.F) + " result:" + z16 + '!', null);
                return;
            }
            if (z17) {
                finderLiveShopHotSellView.F = System.currentTimeMillis();
                finderLiveShopHotSellView.f118872s = i16;
                return;
            }
            m2.j("FinderLiveShopHotSellView", "(" + finderLiveShopHotSellView.hashCode() + ")step" + finderLiveShopHotSellView.f118872s + " e:" + i17 + '-' + (System.currentTimeMillis() - finderLiveShopHotSellView.F) + " result:" + z16 + " total time" + (System.currentTimeMillis() - finderLiveShopHotSellView.G) + '!', null);
        }
    }

    public static final Object b(FinderLiveShopHotSellView finderLiveShopHotSellView, q0 q0Var, Continuation continuation) {
        finderLiveShopHotSellView.getClass();
        n nVar = new n(f.b(continuation));
        View view = finderLiveShopHotSellView.f118866m;
        TextView textView = finderLiveShopHotSellView.f118865i;
        if (view != null && textView != null) {
            view.postDelayed(new u0(textView, view, finderLiveShopHotSellView, q0Var), q0Var.f445729b);
        }
        c0 c0Var = new c0();
        ObjectAnimator bgEnterAlphaAnimator = finderLiveShopHotSellView.getBgEnterAlphaAnimator();
        if (bgEnterAlphaAnimator != null) {
            bgEnterAlphaAnimator.addListener(new v0(finderLiveShopHotSellView, c0Var, nVar));
        }
        MMPAGView mMPAGView = finderLiveShopHotSellView.f118864h;
        if (mMPAGView != null) {
            mMPAGView.setVisibility(0);
            mMPAGView.g();
        }
        k4 k4Var = k4.f304092a;
        StringBuilder sb6 = new StringBuilder("sellAnim?.visibility:");
        MMPAGView mMPAGView2 = finderLiveShopHotSellView.f118864h;
        sb6.append(mMPAGView2 != null ? new Integer(mMPAGView2.getVisibility()) : null);
        sb6.append(",playing:");
        MMPAGView mMPAGView3 = finderLiveShopHotSellView.f118864h;
        sb6.append(mMPAGView3 != null ? Boolean.valueOf(mMPAGView3.f()) : null);
        sb6.append(", pivot:");
        MMPAGView mMPAGView4 = finderLiveShopHotSellView.f118864h;
        sb6.append(mMPAGView4 != null ? new Float(mMPAGView4.getPivotX()) : null);
        sb6.append('-');
        MMPAGView mMPAGView5 = finderLiveShopHotSellView.f118864h;
        sb6.append(mMPAGView5 != null ? new Float(mMPAGView5.getPivotY()) : null);
        k4Var.M2("FinderLiveShopHotSellView", sb6.toString());
        ObjectAnimator bgEnterAlphaAnimator2 = finderLiveShopHotSellView.getBgEnterAlphaAnimator();
        if (bgEnterAlphaAnimator2 != null) {
            bgEnterAlphaAnimator2.start();
        }
        Object objA = nVar.a();
        a aVar = a.f373049d;
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView r10, zk2.q0 r11, kotlin.coroutines.Continuation r12) {
        /*
            r10.getClass()
            boolean r0 = r12 instanceof zk2.w0
            if (r0 == 0) goto L16
            r0 = r12
            zk2.w0 r0 = (zk2.w0) r0
            int r1 = r0.f445830f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f445830f = r1
            goto L1b
        L16:
            zk2.w0 r0 = new zk2.w0
            r0.<init>(r10, r12)
        L1b:
            java.lang.Object r12 = r0.f445828d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f445830f
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r12)
            goto La6
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            kotlin.ResultKt.throwOnFailure(r12)
            android.view.View r12 = r10.f118866m
            android.widget.TextView r2 = r10.f118865i
            com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView r4 = r10.f118867n
            com.tencent.mm.view.MMPAGView r5 = r10.f118864h
            if (r12 == 0) goto L9a
            if (r2 == 0) goto L9a
            if (r4 == 0) goto L9a
            if (r5 == 0) goto L9a
            android.view.ViewPropertyAnimator r6 = r12.animate()
            r7 = 0
            android.view.ViewPropertyAnimator r6 = r6.alpha(r7)
            zk2.q0 r8 = r10.f118869p
            int r8 = r8.f445732e
            long r8 = (long) r8
            android.view.ViewPropertyAnimator r6 = r6.setDuration(r8)
            r6.start()
            android.view.ViewPropertyAnimator r6 = r12.animate()
            int r8 = r10.getE_A()
            float r8 = (float) r8
            android.view.ViewPropertyAnimator r6 = r6.translationY(r8)
            zk2.q0 r8 = r10.f118869p
            int r8 = r8.f445732e
            long r8 = (long) r8
            android.view.ViewPropertyAnimator r6 = r6.setDuration(r8)
            zk2.x0 r8 = new zk2.x0
            r8.<init>(r2, r4, r12)
            android.view.ViewPropertyAnimator r12 = r6.setListener(r8)
            r12.start()
            android.view.ViewPropertyAnimator r12 = r5.animate()
            android.view.ViewPropertyAnimator r12 = r12.alpha(r7)
            zk2.q0 r10 = r10.f118869p
            int r10 = r10.f445733f
            long r6 = (long) r10
            android.view.ViewPropertyAnimator r10 = r12.setDuration(r6)
            zk2.y0 r12 = new zk2.y0
            r12.<init>(r5)
            android.view.ViewPropertyAnimator r10 = r10.setListener(r12)
            r10.start()
        L9a:
            int r10 = r11.f445733f
            long r10 = (long) r10
            r0.f445830f = r3
            java.lang.Object r10 = kotlinx.coroutines.j1.b(r10, r0)
            if (r10 != r1) goto La6
            goto La8
        La6:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
        La8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView.c(com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView, zk2.q0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ObjectAnimator getBgEnterAlphaAnimator() {
        return (ObjectAnimator) ((oh5.n) this.bgEnterAlphaAnimator).getValue();
    }

    public final int getE_A() {
        return ((Number) ((oh5.n) this.E_A).getValue()).intValue();
    }

    public final ObjectAnimator getSellNumAlpha1() {
        return (ObjectAnimator) ((oh5.n) this.sellNumAlpha1).getValue();
    }

    private final AnimatorSet getSellNumAnimatorSet() {
        return (AnimatorSet) ((oh5.n) this.sellNumAnimatorSet).getValue();
    }

    public final ObjectAnimator getSellNumScalex1() {
        return (ObjectAnimator) ((oh5.n) this.sellNumScalex1).getValue();
    }

    public final ObjectAnimator getSellNumScalex2() {
        return (ObjectAnimator) ((oh5.n) this.sellNumScalex2).getValue();
    }

    public final ObjectAnimator getSellNumScaley1() {
        return (ObjectAnimator) ((oh5.n) this.sellNumScaley1).getValue();
    }

    public final ObjectAnimator getSellNumScaley2() {
        return (ObjectAnimator) ((oh5.n) this.sellNumScaley2).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object k(com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView r12, zk2.r0 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView.k(com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView, zk2.r0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object l(FinderLiveShopHotSellView finderLiveShopHotSellView, r0 r0Var, q0 q0Var, Continuation continuation) throws Resources.NotFoundException {
        float desiredWidth;
        boolean z16;
        int i16;
        int iZ;
        char c16;
        finderLiveShopHotSellView.getClass();
        n nVar = new n(f.b(continuation));
        View view = finderLiveShopHotSellView.f118866m;
        TextView textView = finderLiveShopHotSellView.f118865i;
        FinderLiveGiftTextView finderLiveGiftTextView = finderLiveShopHotSellView.f118867n;
        if (view != null && textView != null && finderLiveGiftTextView != null) {
            finderLiveGiftTextView.setText("x" + r0Var.f445753c);
            float desiredWidth2 = finderLiveGiftTextView.getDesiredWidth();
            float desiredWidth3 = Layout.getDesiredWidth(textView.getText().toString(), textView.getPaint());
            float e_a = (finderLiveShopHotSellView.f118871r - desiredWidth2) - finderLiveShopHotSellView.getE_A();
            i3 i3Var = i3.f373753a;
            String string = textView.getContext().getResources().getString(R.string.eei);
            o.f(string, "getString(...)");
            int[] descendTextSizeDpList = finderLiveShopHotSellView.sellDescTextSizeArray;
            o.g(descendTextSizeDpList, "descendTextSizeDpList");
            float textSize = textView.getTextSize();
            String string2 = textView.getText().toString();
            textView.setText(string);
            int i17 = 2;
            if (e_a <= 0.0f) {
                if (descendTextSizeDpList.length == 0) {
                    iZ = is4.a.c(textView.getContext(), (int) textSize);
                    desiredWidth = Layout.getDesiredWidth(textView.getText().toString(), textView.getPaint());
                } else {
                    iZ = z.Z(descendTextSizeDpList);
                    textView.setTextSize(2, iZ);
                    desiredWidth = Layout.getDesiredWidth(textView.getText().toString(), textView.getPaint());
                }
            } else if (descendTextSizeDpList.length == 0) {
                iZ = is4.a.c(textView.getContext(), (int) textSize);
                desiredWidth = Layout.getDesiredWidth(textView.getText().toString(), textView.getPaint());
            } else {
                int length = descendTextSizeDpList.length;
                int i18 = 0;
                float f16 = 0.0f;
                while (true) {
                    if (i18 >= length) {
                        desiredWidth = f16;
                        z16 = false;
                        i16 = 0;
                        break;
                    }
                    i16 = descendTextSizeDpList[i18];
                    textView.setTextSize(i17, i16);
                    float desiredWidth4 = Layout.getDesiredWidth(textView.getText().toString(), textView.getPaint());
                    if (desiredWidth4 <= e_a) {
                        desiredWidth = desiredWidth4;
                        z16 = true;
                        break;
                    }
                    i18++;
                    f16 = desiredWidth4;
                    i17 = 2;
                }
                iZ = !z16 ? z.Z(descendTextSizeDpList) : i16;
            }
            textView.setTextSize(0, textSize);
            textView.setText(string2);
            Integer numValueOf = Integer.valueOf(iZ);
            Float fValueOf = Float.valueOf(desiredWidth);
            f0 f0Var = new f0();
            f0Var.f292775d = numValueOf.intValue();
            float fFloatValue = fValueOf.floatValue();
            int[] iArr = finderLiveShopHotSellView.sellNumSizeArray;
            if (fFloatValue >= e_a) {
                if (f0Var.f292775d > iArr[1]) {
                    m2.j("FinderLiveShopHotSellView", "ori targetDescTextSizeDp:" + f0Var.f292775d, null);
                    int i19 = iArr[1];
                    int length2 = descendTextSizeDpList.length;
                    int i26 = 0;
                    while (true) {
                        if (i26 >= length2) {
                            break;
                        }
                        int i27 = length2;
                        int i28 = descendTextSizeDpList[i26];
                        if (i28 <= i19) {
                            i19 = i28;
                            break;
                        }
                        i26++;
                        length2 = i27;
                    }
                    f0Var.f292775d = i19;
                    c16 = 1;
                } else {
                    c16 = 1;
                }
                finderLiveGiftTextView.setTextSize(2, iArr[c16]);
            } else {
                finderLiveGiftTextView.setTextSize(2, iArr[0]);
            }
            m2.j("FinderLiveShopHotSellView", "keepToTransferAnim rootWidth:" + finderLiveShopHotSellView.f118871r + ",oriSellDescWidth:" + desiredWidth3 + ",targetSellDescWidth:" + fFloatValue + "(leftSpaceForDesc:" + e_a + "),sellNumWidth:" + desiredWidth2 + ", descTextSizeDp:" + f0Var.f292775d, null);
            finderLiveGiftTextView.setVisibility(0);
            finderLiveGiftTextView.setAlpha(0.0f);
            j4.f304079a.j(view, (int) desiredWidth3, (int) (fFloatValue + desiredWidth2), (long) q0Var.f445731d, new a1(finderLiveGiftTextView, view, new c0(), nVar, textView, f0Var));
        }
        Object objA = nVar.a();
        a aVar = a.f373049d;
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0081  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0056 -> B:51:0x005a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m(com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView r8, long r9, long r11, kotlin.coroutines.Continuation r13) {
        /*
            r8.getClass()
            boolean r0 = r13 instanceof zk2.d1
            if (r0 == 0) goto L16
            r0 = r13
            zk2.d1 r0 = (zk2.d1) r0
            int r1 = r0.f445465i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f445465i = r1
            goto L1b
        L16:
            zk2.d1 r0 = new zk2.d1
            r0.<init>(r8, r13)
        L1b:
            java.lang.Object r13 = r0.f445463g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f445465i
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            long r8 = r0.f445462f
            long r10 = r0.f445461e
            java.lang.Object r12 = r0.f445460d
            com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView r12 = (com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5a
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.ResultKt.throwOnFailure(r13)
        L3d:
            boolean r13 = r8.f118874u
            if (r13 == 0) goto L47
            r9 = 0
            r8.f118874u = r9
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            goto L80
        L47:
            r0.f445460d = r8
            r0.f445461e = r11
            r0.f445462f = r9
            r0.f445465i = r3
            java.lang.Object r13 = kotlinx.coroutines.j1.b(r11, r0)
            if (r13 != r1) goto L56
            goto L80
        L56:
            r6 = r11
            r12 = r8
            r8 = r9
            r10 = r6
        L5a:
            long r8 = r8 - r10
            md2.k4 r13 = md2.k4.f304092a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "observerSellNumChange timeLeft:"
            r2.<init>(r4)
            r2.append(r8)
            java.lang.String r4 = ",interval:"
            r2.append(r4)
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "FinderLiveShopHotSellView"
            r13.M2(r4, r2)
            r4 = 0
            int r13 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r13 > 0) goto L81
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
        L80:
            return r1
        L81:
            r6 = r8
            r8 = r12
            r11 = r10
            r9 = r6
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView.m(com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void n(FinderLiveShopHotSellView finderLiveShopHotSellView, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            z16 = true;
        }
        if (!z16) {
            finderLiveShopHotSellView.getClass();
            return;
        }
        View view = finderLiveShopHotSellView.f118863g;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView", "hideAnim", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView", "hideAnim", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        q2 q2Var = finderLiveShopHotSellView.f118862f;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        finderLiveShopHotSellView.f118862f = null;
        StringBuilder sb6 = new StringBuilder("hideAnim(");
        sb6.append(finderLiveShopHotSellView.hashCode());
        sb6.append("),source:");
        sb6.append(i16);
        sb6.append(",product:");
        cu2 cu2Var = finderLiveShopHotSellView.f118861e;
        sb6.append(cu2Var != null ? cu2Var.getString(1) : null);
        m2.j("FinderLiveShopHotSellView", sb6.toString(), null);
        MMPAGView mMPAGView = finderLiveShopHotSellView.f118864h;
        if (mMPAGView != null) {
            mMPAGView.setVisibility(8);
        }
        MMPAGView mMPAGView2 = finderLiveShopHotSellView.f118864h;
        if (mMPAGView2 != null) {
            mMPAGView2.n();
        }
        finderLiveShopHotSellView.f118872s = 0;
        p0 p0Var = finderLiveShopHotSellView.f118870q;
        if (p0Var != null) {
            p0Var.a();
        }
        finderLiveShopHotSellView.f118870q = null;
    }

    public static boolean p(FinderLiveShopHotSellView finderLiveShopHotSellView, cu2 productInfo, r0 animContentConfig, q0 q0Var, p0 p0Var, int i16, Object obj) {
        q0 q0Var2 = (i16 & 4) != 0 ? null : q0Var;
        p0 p0Var2 = (i16 & 8) != 0 ? null : p0Var;
        finderLiveShopHotSellView.getClass();
        o.g(productInfo, "productInfo");
        o.g(animContentConfig, "animContentConfig");
        String string = animContentConfig.f445752b.getString(3);
        String strU = i3.f373753a.u("shop_ec_hot_sell", string);
        z7 z7VarA = z7.a(strU);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            m2.j("FinderLiveShopHotSellView", "show but url:" + string + " , and file:" + strU + " have not resource!", null);
            if (p0Var2 != null) {
                p0Var2.a();
            }
            n(finderLiveShopHotSellView, 1, false, 2, null);
            return false;
        }
        finderLiveShopHotSellView.f118861e = productInfo;
        if (finderLiveShopHotSellView.f118863g == null) {
            finderLiveShopHotSellView.f118863g = LayoutInflater.from(finderLiveShopHotSellView.getContext()).inflate(R.layout.az7, (ViewGroup) finderLiveShopHotSellView, true);
            MMPAGView mMPAGView = (MMPAGView) finderLiveShopHotSellView.findViewById(R.id.ml_);
            finderLiveShopHotSellView.f118864h = mMPAGView;
            k2 k2Var = k2.f352543a;
            i2[] i2VarArr = i2.f352507d;
            if (mMPAGView != null) {
                mMPAGView.o(nl.f420402a.a(x5.f352683h));
            }
            MMPAGView mMPAGView2 = finderLiveShopHotSellView.f118864h;
            if (mMPAGView2 != null) {
                mMPAGView2.setRepeatCount(0);
            }
            MMPAGView mMPAGView3 = finderLiveShopHotSellView.f118864h;
            if (mMPAGView3 != null) {
                mMPAGView3.setScaleMode(1);
            }
            finderLiveShopHotSellView.f118866m = finderLiveShopHotSellView.findViewById(R.id.mlb);
            TextView textView = (TextView) finderLiveShopHotSellView.findViewById(R.id.mla);
            finderLiveShopHotSellView.f118865i = textView;
            if (textView != null) {
                oj.o0(textView.getPaint(), 0.8f);
            }
            FinderLiveGiftTextView finderLiveGiftTextView = (FinderLiveGiftTextView) finderLiveShopHotSellView.findViewById(R.id.mlc);
            finderLiveShopHotSellView.f118867n = finderLiveGiftTextView;
            if (finderLiveGiftTextView != null) {
                finderLiveGiftTextView.setMeasureWidthGrowthOnly(true);
                oj.o0(finderLiveGiftTextView.getPaint(), 0.8f);
                k4.f304092a.a3(finderLiveGiftTextView);
            }
        }
        boolean z16 = finderLiveShopHotSellView.f118872s != 0;
        StringBuilder sb6 = new StringBuilder("show(");
        sb6.append(finderLiveShopHotSellView.hashCode());
        sb6.append(") ");
        sb6.append(animContentConfig);
        sb6.append("(cache:");
        sb6.append(finderLiveShopHotSellView.f118868o);
        sb6.append("),animShowing:");
        sb6.append(z16);
        sb6.append(",animCallback:");
        sb6.append(p0Var2 != null ? p0Var2.hashCode() : 0);
        m2.j("FinderLiveShopHotSellView", sb6.toString(), null);
        if (z16) {
            int i17 = animContentConfig.f445753c;
            r0 r0Var = finderLiveShopHotSellView.f118868o;
            if (i17 < (r0Var != null ? r0Var.f445754d : 0)) {
                return false;
            }
            int i18 = finderLiveShopHotSellView.f118872s;
            if (i18 == 0) {
                finderLiveShopHotSellView.q(strU, animContentConfig, q0Var2, p0Var2);
            } else if (i18 == 1 || i18 == 2 || i18 == 3) {
                finderLiveShopHotSellView.f118868o = animContentConfig;
                finderLiveShopHotSellView.f118870q = p0Var2;
            } else if (i18 != 4) {
                if (i18 == 5) {
                    finderLiveShopHotSellView.o(animContentConfig.f445754d);
                }
            } else if (!finderLiveShopHotSellView.E.isEmpty()) {
                ConcurrentLinkedDeque concurrentLinkedDeque = new ConcurrentLinkedDeque();
                k4.f304092a.n(animContentConfig.f445753c, animContentConfig.f445754d, false, concurrentLinkedDeque, 20);
                if (!finderLiveShopHotSellView.E.isEmpty()) {
                    m2.j("FinderLiveShopHotSellView", "before update sell num queue:" + finderLiveShopHotSellView.E + '!', null);
                    finderLiveShopHotSellView.E.addAll(concurrentLinkedDeque);
                    finderLiveShopHotSellView.f118868o = animContentConfig;
                    finderLiveShopHotSellView.f118870q = p0Var2;
                    m2.j("FinderLiveShopHotSellView", "after update sell num queue:" + finderLiveShopHotSellView.E + '!', null);
                } else {
                    int i19 = animContentConfig.f445754d;
                    View view = finderLiveShopHotSellView.f118863g;
                    if (view != null) {
                        view.postDelayed(new l1(finderLiveShopHotSellView, i19), 500L);
                    }
                }
            } else {
                int i26 = animContentConfig.f445754d;
                View view2 = finderLiveShopHotSellView.f118863g;
                if (view2 != null) {
                    view2.postDelayed(new l1(finderLiveShopHotSellView, i26), 500L);
                }
            }
            if (finderLiveShopHotSellView.f118872s == 6) {
                return false;
            }
        } else {
            finderLiveShopHotSellView.q(strU, animContentConfig, q0Var2, p0Var2);
        }
        return true;
    }

    public final int[] getSellDescTextSizeArray() {
        return this.sellDescTextSizeArray;
    }

    public final int[] getSellNumSizeArray() {
        return this.sellNumSizeArray;
    }

    public final void o(int i16) {
        m2.j("FinderLiveShopHotSellView", "notifySellNumChange last sellNum:" + this.f118873t + ", new sellNum:" + i16, null);
        if (i16 != this.f118873t) {
            this.f118874u = true;
        }
    }

    public final void q(String str, r0 r0Var, q0 q0Var, p0 p0Var) {
        View view = this.f118863g;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView", "showAnim", "(Ljava/lang/String;Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$AnimContentConfig;Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$AnimConfig;Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$AnimCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView", "showAnim", "(Ljava/lang/String;Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$AnimContentConfig;Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$AnimConfig;Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShopHotSellView$AnimCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f118868o = r0Var;
        if (r0Var.f445751a && q0Var != null) {
            this.f118869p = q0Var;
        }
        this.f118870q = p0Var;
        MMPAGView mMPAGView = this.f118864h;
        if (mMPAGView != null) {
            mMPAGView.setPath(str);
        }
        MMPAGView mMPAGView2 = this.f118864h;
        if (mMPAGView2 != null) {
            mMPAGView2.setVisibility(0);
        }
        TextView textView = this.f118865i;
        if (textView != null) {
            textView.setTextSize(2, 14.0f);
        }
        TextView textView2 = this.f118865i;
        if (textView2 != null) {
            textView2.setText(getContext().getResources().getString(R.string.eek));
        }
        TextView textView3 = this.f118865i;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        FinderLiveGiftTextView finderLiveGiftTextView = this.f118867n;
        if (finderLiveGiftTextView != null) {
            finderLiveGiftTextView.setVisibility(8);
        }
        if (r0Var.f445751a) {
            x0 x0VarA = m.a(this);
            o0 o0Var = p1.f293214a;
            this.f118862f = l.d(x0VarA, b0.f293133a, null, new c1(this, r0Var, null), 2, null);
        }
    }
}
