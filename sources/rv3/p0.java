package rv3;

/* loaded from: classes4.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f350187d;

    public p0(k1 k1Var) {
        this.f350187d = k1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r12 = this;
            java.lang.String r0 = "run"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1$1$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            kotlinx.coroutines.q0 r2 = rv3.k1.L
            java.lang.String r2 = "access$doAlphaAnim"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            rv3.k1 r4 = r12.f350187d
            r4.getClass()
            java.lang.String r5 = "doAlphaAnim"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            r4.B()
            java.lang.String r6 = "checkActivityAlive"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r3)
            r7 = 0
            android.view.View r8 = r4.f350122o
            if (r8 == 0) goto L2d
            android.content.Context r8 = r8.getContext()
            goto L2e
        L2d:
            r8 = r7
        L2e:
            boolean r9 = r8 instanceof android.app.Activity
            if (r9 == 0) goto L35
            android.app.Activity r8 = (android.app.Activity) r8
            goto L36
        L35:
            r8 = r7
        L36:
            if (r8 != 0) goto L3c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r3)
            goto L51
        L3c:
            boolean r9 = r8.isFinishing()
            if (r9 != 0) goto L4e
            boolean r8 = r8.isDestroyed()
            if (r8 == 0) goto L49
            goto L4e
        L49:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r3)
            r6 = 1
            goto L52
        L4e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r3)
        L51:
            r6 = 0
        L52:
            if (r6 != 0) goto L61
            java.lang.String r4 = r4.j()
            java.lang.String r6 = "doAlphaAnim but check activity is not alive"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r6, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
            goto Lb2
        L61:
            android.view.ViewGroup r6 = r4.D()
            r7 = 2
            float[] r8 = new float[r7]
            r8 = {x00ba: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            java.lang.String r9 = "alpha"
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r6, r9, r8)
            android.view.animation.PathInterpolator r8 = r4.F
            r6.setInterpolator(r8)
            r10 = 300(0x12c, double:1.48E-321)
            r6.setDuration(r10)
            r4.D = r6
            android.view.ViewGroup r6 = r4.C()
            float[] r7 = new float[r7]
            r7 = {x00c2: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r6, r9, r7)
            android.view.animation.PathInterpolator r7 = r4.G
            r6.setInterpolator(r7)
            r6.setDuration(r10)
            r4.E = r6
            rv3.n0 r7 = new rv3.n0
            r7.<init>(r4)
            r6.addListener(r7)
            android.animation.ObjectAnimator r6 = r4.D
            if (r6 == 0) goto La8
            rv3.o0 r7 = new rv3.o0
            r7.<init>(r4)
            r6.addListener(r7)
        La8:
            android.animation.ObjectAnimator r4 = r4.D
            if (r4 == 0) goto Laf
            r4.start()
        Laf:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
        Lb2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rv3.p0.run():void");
    }
}
