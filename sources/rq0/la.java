package rq0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class la extends ao0.p {
    public final ConcurrentHashMap A;
    public ao0.g0 B;
    public final View C;
    public final float D;
    public n9 E;
    public final da F;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.r4 f348125w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f348126x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f348127y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f348128z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f348125w = com.tencent.mm.sdk.platformtools.r4.M("MC_SubtitleRecommendedUse");
        this.f348126x = oh5.h.a(new z9(this));
        this.f348127y = oh5.h.a(new ga(this));
        this.f348128z = oh5.h.a(ka.f348097d);
        this.A = new ConcurrentHashMap();
        this.B = new ao0.d0(false);
        View viewInflate = ad.b(getContext()).inflate(R.layout.dvg, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.rwt);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.rws);
        textView.setOnClickListener(new ea(this));
        textView2.setOnClickListener(new fa(this));
        this.C = viewInflate;
        this.D = js4.m.a(getContext()).getDimension(R.dimen.f36520d1);
        this.E = n9.f348189d;
        this.F = new da(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(rq0.la r10, com.tencent.maas.moviecomposing.segments.ClipSegment r11, kotlin.coroutines.Continuation r12) {
        /*
            r10.getClass()
            boolean r0 = r12 instanceof rq0.r9
            if (r0 == 0) goto L16
            r0 = r12
            rq0.r9 r0 = (rq0.r9) r0
            int r1 = r0.f348317h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f348317h = r1
            goto L1b
        L16:
            rq0.r9 r0 = new rq0.r9
            r0.<init>(r10, r12)
        L1b:
            java.lang.Object r12 = r0.f348315f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f348317h
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r10 = r0.f348314e
            r11 = r10
            com.tencent.maas.moviecomposing.segments.ClipSegment r11 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r11
            java.lang.Object r10 = r0.f348313d
            rq0.la r10 = (rq0.la) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7d
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.String r7 = r11.s1()
            if (r7 != 0) goto L47
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L8c
        L47:
            rq0.m9 r12 = rq0.m9.f348149f
            java.lang.Boolean r2 = r10.S3(r11, r12)
            if (r2 == 0) goto L51
            r1 = r2
            goto L8c
        L51:
            java.util.concurrent.ConcurrentHashMap r2 = r10.A
            java.lang.Object r12 = r2.get(r12)
            boolean r2 = r12 instanceof bo0.b
            if (r2 == 0) goto L5e
            bo0.b r12 = (bo0.b) r12
            goto L5f
        L5e:
            r12 = 0
        L5f:
            r8 = r12
            if (r8 != 0) goto L65
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L8c
        L65:
            kotlinx.coroutines.o0 r12 = kotlinx.coroutines.p1.f293216c
            rq0.t9 r2 = new rq0.t9
            r9 = 0
            r4 = r2
            r5 = r11
            r6 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f348313d = r10
            r0.f348314e = r11
            r0.f348317h = r3
            java.lang.Object r12 = kotlinx.coroutines.l.g(r12, r2, r0)
            if (r12 != r1) goto L7d
            goto L8c
        L7d:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            rq0.m9 r0 = rq0.m9.f348149f
            r10.U3(r11, r12, r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r12)
        L8c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.la.O3(rq0.la, com.tencent.maas.moviecomposing.segments.ClipSegment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P3(rq0.la r7, com.tencent.maas.moviecomposing.segments.ClipSegment r8, kotlin.coroutines.Continuation r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof rq0.u9
            if (r0 == 0) goto L16
            r0 = r9
            rq0.u9 r0 = (rq0.u9) r0
            int r1 = r0.f348394i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f348394i = r1
            goto L1b
        L16:
            rq0.u9 r0 = new rq0.u9
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.f348392g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f348394i
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.f348390e
            r8 = r7
            com.tencent.maas.moviecomposing.segments.ClipSegment r8 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r8
            java.lang.Object r7 = r0.f348389d
            rq0.la r7 = (rq0.la) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L99
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            kotlin.ResultKt.throwOnFailure(r9)
            rq0.m9 r9 = rq0.m9.f348150g
            java.lang.Boolean r9 = r7.S3(r8, r9)
            if (r9 == 0) goto L48
            r1 = r9
            goto La8
        L48:
            rq0.l9 r9 = r7.K3()
            zj0.s0 r9 = r9.f348124w
            if (r9 != 0) goto L53
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto La8
        L53:
            r0.f348389d = r7
            r0.f348390e = r8
            r0.f348391f = r9
            r0.f348394i = r3
            kotlinx.coroutines.r r2 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r2.<init>(r0, r3)
            r2.j()
            ho0.o0 r0 = new ho0.o0
            android.app.Activity r4 = r7.getContext()
            java.lang.String r4 = np2.c.e(r4)
            rq0.p9 r5 = new rq0.p9
            rq0.w9 r6 = new rq0.w9
            r6.<init>(r2)
            r5.<init>(r6)
            r0.<init>(r4, r9, r5)
            com.tencent.maas.moviecomposing.segments.ClipSegment[] r9 = new com.tencent.maas.moviecomposing.segments.ClipSegment[r3]
            r3 = 0
            r9[r3] = r8
            java.util.ArrayList r9 = ph5.c0.d(r9)
            r0.b(r9)
            rq0.v9 r9 = new rq0.v9
            r9.<init>(r0, r7)
            r2.l(r9)
            java.lang.Object r9 = r2.i()
            if (r9 != r1) goto L99
            goto La8
        L99:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            rq0.m9 r0 = rq0.m9.f348150g
            r7.U3(r8, r9, r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
        La8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.la.P3(rq0.la, com.tencent.maas.moviecomposing.segments.ClipSegment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void Q3(la laVar) {
        View view = laVar.C;
        if (view.getParent() == null || laVar.E != n9.f348191f) {
            return;
        }
        laVar.X3(n9.f348192g);
        View view2 = laVar.C;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/SubtitleRecommendedUseUIC", "disAppearView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/SubtitleRecommendedUseUIC", "disAppearView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setTranslationY(0.0f);
        view.animate().translationY(laVar.D).alpha(0.0f).setDuration(200L).withEndAction(new y9(laVar)).start();
        laVar.W3().M4(true);
        laVar.W3().N4(true);
        laVar.M3().V3(laVar.B);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object R3(rq0.la r10, com.tencent.maas.moviecomposing.segments.ClipSegment r11, kotlin.coroutines.Continuation r12) {
        /*
            r10.getClass()
            boolean r0 = r12 instanceof rq0.aa
            if (r0 == 0) goto L16
            r0 = r12
            rq0.aa r0 = (rq0.aa) r0
            int r1 = r0.f347778h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f347778h = r1
            goto L1b
        L16:
            rq0.aa r0 = new rq0.aa
            r0.<init>(r10, r12)
        L1b:
            java.lang.Object r12 = r0.f347776f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f347778h
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r10 = r0.f347775e
            r11 = r10
            com.tencent.maas.moviecomposing.segments.ClipSegment r11 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r11
            java.lang.Object r10 = r0.f347774d
            rq0.la r10 = (rq0.la) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7f
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.String r6 = r11.s1()
            if (r6 != 0) goto L47
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L8e
        L47:
            rq0.m9 r12 = rq0.m9.f348147d
            java.lang.Boolean r12 = r10.S3(r11, r12)
            if (r12 == 0) goto L51
            r1 = r12
            goto L8e
        L51:
            java.util.concurrent.ConcurrentHashMap r12 = r10.A
            rq0.m9 r2 = rq0.m9.f348148e
            java.lang.Object r12 = r12.get(r2)
            boolean r2 = r12 instanceof bo0.e
            if (r2 == 0) goto L60
            bo0.e r12 = (bo0.e) r12
            goto L61
        L60:
            r12 = 0
        L61:
            r5 = r12
            if (r5 != 0) goto L67
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L8e
        L67:
            kotlinx.coroutines.o0 r12 = kotlinx.coroutines.p1.f293216c
            rq0.ca r2 = new rq0.ca
            r9 = 0
            r4 = r2
            r7 = r11
            r8 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f347774d = r10
            r0.f347775e = r11
            r0.f347778h = r3
            java.lang.Object r12 = kotlinx.coroutines.l.g(r12, r2, r0)
            if (r12 != r1) goto L7f
            goto L8e
        L7f:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            rq0.m9 r0 = rq0.m9.f348147d
            r10.U3(r11, r12, r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r12)
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.la.R3(rq0.la, com.tencent.maas.moviecomposing.segments.ClipSegment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Boolean S3(ClipSegment clipSegment, m9 m9Var) throws NoSuchAlgorithmException {
        String strS1 = clipSegment.s1();
        Boolean boolValueOf = null;
        if (strS1 != null) {
            MJTimeRange mJTimeRangeX1 = clipSegment.x1();
            kotlin.jvm.internal.o.f(mJTimeRangeX1, "getTimeRangeInMedia(...)");
            String strS = this.f348125w.s(V3(strS1, mJTimeRangeX1, m9Var.name()).f215136b);
            if (strS != null) {
                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(strS));
            }
        }
        Objects.toString(m9Var);
        return boolValueOf;
    }

    public final void T3() {
        ConcurrentHashMap concurrentHashMap = this.A;
        if (!concurrentHashMap.isEmpty()) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((bo0.a) ((Map.Entry) it.next()).getValue()).a();
            }
            com.tencent.mm.sdk.platformtools.m2.j("SubtitleRecommendedUseUIC", "destroyApi: ", null);
        }
        concurrentHashMap.clear();
    }

    public final void U3(ClipSegment clipSegment, boolean z16, m9 m9Var) throws NoSuchAlgorithmException {
        String strS1 = clipSegment.s1();
        if (strS1 != null) {
            MJTimeRange mJTimeRangeX1 = clipSegment.x1();
            kotlin.jvm.internal.o.f(mJTimeRangeX1, "getTimeRangeInMedia(...)");
            do0.h hVarV3 = V3(strS1, mJTimeRangeX1, m9Var.name());
            this.f348125w.A(hVarV3.f215136b, String.valueOf(z16));
            m9Var.toString();
        }
    }

    public final do0.h V3(String str, MJTimeRange mJTimeRange, String str2) throws NoSuchAlgorithmException {
        String strC = oq0.o.c(mJTimeRange);
        com.tencent.mm.sdk.platformtools.m2.j("SubtitleRecommendedUseUIC", "generateUniqueHexKey: mediaFilePath: " + str + ", timeRange: " + strC + " suffix " + str2, null);
        byte[] bytes = (str + '_' + strC + '_' + str2).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        StringBuilder sb6 = new StringBuilder("generateUniqueHexKey: uniqueHexKey: ");
        sb6.append(strG);
        com.tencent.mm.sdk.platformtools.m2.j("SubtitleRecommendedUseUIC", sb6.toString(), null);
        com.tencent.mm.vfs.r6 r6VarB = do0.m.b(str);
        kotlin.jvm.internal.o.d(strG);
        return new do0.h(r6VarB, strG);
    }

    public final c5 W3() {
        return (c5) this.f348126x.getValue();
    }

    public final void X3(n9 n9Var) {
        if (n9Var == n9.f348191f) {
            js0.m7 m7Var = (js0.m7) E3().O3();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.r3(m7Var, null), 3, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("SubtitleRecommendedUseUIC", ":  state Change  " + this.E + " -> " + n9Var, null);
        this.E = n9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Y3(java.util.List r16, android.widget.FrameLayout r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.la.Y3(java.util.List, android.widget.FrameLayout, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void cancel() {
        n9 n9Var = this.E;
        n9 n9Var2 = n9.f348194i;
        if (n9Var != n9Var2) {
            X3(n9Var2);
            if (kotlinx.coroutines.y0.h(getMainScope())) {
                kotlinx.coroutines.y0.e(getMainScope(), null, 1, null);
            }
            View subtitleTipView = this.C;
            subtitleTipView.animate().cancel();
            subtitleTipView.clearAnimation();
            kotlin.jvm.internal.o.f(subtitleTipView, "subtitleTipView");
            ViewParent parent = subtitleTipView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(subtitleTipView);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        cancel();
        T3();
        X3(n9.f348189d);
        yo0.d dVarK4 = W3().k4();
        dVarK4.getClass();
        da change = this.F;
        kotlin.jvm.internal.o.g(change, "change");
        ArrayList arrayList = dVarK4.f438116a;
        if (arrayList.contains(change)) {
            arrayList.remove(change);
        }
    }

    @Override // ao0.p, com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        W3().k4().a(this.F);
    }
}
