package jz3;

import android.content.Context;
import com.tencent.mm.memory.ui.QPictureView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class c2 extends g2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object F(jz3.c2 r8, c75.s0 r9, pz3.a r10, int r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            java.lang.String r9 = "onBindViewHolder$suspendImpl"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)
            boolean r1 = r13 instanceof jz3.b2
            if (r1 == 0) goto L1b
            r1 = r13
            jz3.b2 r1 = (jz3.b2) r1
            int r2 = r1.f284930h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1b
            int r2 = r2 - r3
            r1.f284930h = r2
            goto L20
        L1b:
            jz3.b2 r1 = new jz3.b2
            r1.<init>(r8, r13)
        L20:
            java.lang.Object r13 = r1.f284928f
            uh5.a r2 = uh5.a.f373049d
            int r3 = r1.f284930h
            r4 = 2
            r5 = 1
            oh5.f0 r6 = oh5.f0.f319900a
            if (r3 == 0) goto L4a
            if (r3 == r5) goto L40
            if (r3 != r4) goto L35
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lb0
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            throw r8
        L40:
            boolean r12 = r1.f284927e
            java.lang.Object r8 = r1.f284926d
            jz3.c2 r8 = (jz3.c2) r8
            kotlin.ResultKt.throwOnFailure(r13)
            goto L8d
        L4a:
            kotlin.ResultKt.throwOnFailure(r13)
            r1.f284926d = r8
            r1.f284927e = r12
            r1.f284930h = r5
            r8.getClass()
            java.lang.String r13 = "onBindViewHolder"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r3)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "pos:"
            r5.<init>(r7)
            r5.append(r11)
            java.lang.String r11 = " bindHolder "
            r5.append(r11)
            nz3.p r10 = r10.k()
            r5.append(r10)
            java.lang.String r10 = r5.toString()
            java.lang.String r11 = "MicroMsg.Improve.DataFlow"
            r8.x(r11, r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r3)
            if (r6 != r2) goto L8d
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            return r2
        L8d:
            boolean r10 = r8.B()
            if (r10 != 0) goto La1
            if (r12 == 0) goto L96
            goto La1
        L96:
            java.lang.String r10 = "MicroMsg.Improve.TimelineItemLoad"
            java.lang.String r11 = "already finish custom load,do nothing"
            r8.x(r10, r11)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            return r6
        La1:
            r10 = 0
            r1.f284926d = r10
            r1.f284930h = r4
            java.lang.Object r8 = r8.C(r1)
            if (r8 != r2) goto Lb0
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            return r2
        Lb0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.c2.F(jz3.c2, c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean B() {
        SnsMethodCalculate.markStartTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        QPictureView tagImgView = getTagImgView();
        boolean z16 = false;
        if (tagImgView != null && !tagImgView.E) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object C(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            java.lang.String r0 = "itemLoad"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r9 instanceof jz3.z1
            if (r2 == 0) goto L1b
            r2 = r9
            jz3.z1 r2 = (jz3.z1) r2
            int r3 = r2.f285205g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f285205g = r3
            goto L20
        L1b:
            jz3.z1 r2 = new jz3.z1
            r2.<init>(r8, r9)
        L20:
            java.lang.Object r9 = r2.f285203e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f285205g
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L45
            if (r4 == r6) goto L3d
            if (r4 != r5) goto L32
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6d
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r9
        L3d:
            java.lang.Object r4 = r2.f285202d
            jz3.c2 r4 = (jz3.c2) r4
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L45:
            kotlin.ResultKt.throwOnFailure(r9)
            r2.f285202d = r8
            r2.f285205g = r6
            java.lang.Object r9 = r8.D(r2)
            if (r9 != r3) goto L56
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L56:
            r4 = r8
        L57:
            kotlinx.coroutines.o0 r9 = kotlinx.coroutines.p1.f293214a
            jz3.a2 r6 = new jz3.a2
            r7 = 0
            r6.<init>(r4, r7)
            r2.f285202d = r7
            r2.f285205g = r5
            java.lang.Object r9 = kotlinx.coroutines.l.g(r9, r6, r2)
            if (r9 != r3) goto L6d
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L6d:
            oh5.f0 r9 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.c2.C(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object D(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomInMainThread", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        SnsMethodCalculate.markStartTimeMs("loadCustomInMainThread$suspendImpl", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        SnsMethodCalculate.markEndTimeMs("loadCustomInMainThread$suspendImpl", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("loadCustomInMainThread", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        return f0Var;
    }

    public abstract Object E(Continuation continuation);

    public final String getMediaId() {
        nz3.p pVarK;
        q84 q84VarW0;
        SnsMethodCalculate.markStartTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        pz3.a data = getData();
        String str = (data == null || (pVarK = data.k()) == null || (q84VarW0 = pVarK.W0()) == null) ? null : q84VarW0.f408099d;
        SnsMethodCalculate.markEndTimeMs("getMediaId", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        return str;
    }

    public final List<q84> getMediaList() {
        nz3.p pVarK;
        TimeLineObject timeLineObjectM1;
        SnsMethodCalculate.markStartTimeMs("getMediaList", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        pz3.a data = getData();
        List<q84> listA = (data == null || (pVarK = data.k()) == null || (timeLineObjectM1 = pVarK.m1()) == null) ? null : dx3.f.a(timeLineObjectM1);
        SnsMethodCalculate.markEndTimeMs("getMediaList", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        return listA;
    }

    public QPictureView getTagImgView() {
        SnsMethodCalculate.markStartTimeMs("getTagImgView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        SnsMethodCalculate.markEndTimeMs("getTagImgView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemLoad");
        return null;
    }
}
