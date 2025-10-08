package jz3;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.he;
import dl.ie;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import jz3.v0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import nz3.p;
import pz3.a;

/* loaded from: classes4.dex */
public abstract class v0 extends i2 {

    /* renamed from: p1, reason: collision with root package name */
    public final IListener f285135p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        final androidx.lifecycle.y lifecycleOwner = getLifecycleOwner();
        this.f285135p1 = new IListener<GalleryPhotoInfoEvent>(lifecycleOwner) { // from class: com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$galleryPhotoInfoListener$1
            {
                this.__eventId = 1036677180;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r22v1 */
            /* JADX WARN: Type inference failed for: r22v2 */
            /* JADX WARN: Type inference failed for: r22v3 */
            /* JADX WARN: Type inference failed for: r22v4 */
            /* JADX WARN: Type inference failed for: r22v5 */
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int[] iArr;
                View view;
                ?? r222;
                p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$galleryPhotoInfoListener$1");
                GalleryPhotoInfoEvent event = (GalleryPhotoInfoEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$galleryPhotoInfoListener$1");
                o.g(event, "event");
                v0 v0Var = this.f159170d;
                a data = v0Var.getData();
                String strC1 = (data == null || (pVarK = data.k()) == null) ? "" : pVarK.c1();
                he heVar = event.f51700g;
                boolean z16 = false;
                if (!TextUtils.isEmpty(heVar.f213029d) && heVar.f213029d.equals(strC1)) {
                    int i16 = heVar.f213027b;
                    int i17 = heVar.f213030e;
                    SnsMethodCalculate.markStartTimeMs("access$getPhotoInfo", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
                    SnsMethodCalculate.markStartTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
                    SnsMethodCalculate.markStartTimeMs("getViewPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
                    View viewQ = v0Var.Q(i16);
                    int[] iArr2 = new int[2];
                    if (viewQ != null) {
                        viewQ.getLocationOnScreen(iArr2);
                    }
                    if (i17 == 1) {
                        iArr = iArr2;
                        view = viewQ;
                        r222 = true;
                        if (view != null) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = c.f279565a;
                            arrayList.add(4);
                            Collections.reverse(arrayList);
                            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/ImprovePositionTimelineItem", "getViewPosition", "(II)Lkotlin/Pair;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/item/ImprovePositionTimelineItem", "getViewPosition", "(II)Lkotlin/Pair;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            r222 = true;
                        }
                    } else if (i17 == 2 && viewQ != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        r222 = 1;
                        iArr = iArr2;
                        ie0.a.d(viewQ, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/ImprovePositionTimelineItem", "getViewPosition", "(II)Lkotlin/Pair;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewQ.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        view = viewQ;
                        ie0.a.f(viewQ, "com/tencent/mm/plugin/sns/ui/improve/item/ImprovePositionTimelineItem", "getViewPosition", "(II)Lkotlin/Pair;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        r222 = 1;
                        iArr = iArr2;
                        view = viewQ;
                    }
                    int width = view != null ? view.getWidth() : 0;
                    int height = view != null ? view.getHeight() : 0;
                    v0Var.x("MicroMsg.Improve.BasePositionTimelineItem", "position:" + i16 + " location:" + iArr[0] + ' ' + iArr[r222] + " width:" + width + " height:" + height + " status:" + i17);
                    Point point = new Point(iArr[0], iArr[r222]);
                    Size size = new Size(width, height);
                    SnsMethodCalculate.markEndTimeMs("getViewPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
                    int i18 = point.x;
                    ie ieVar = event.f51701h;
                    ieVar.f213147a = i18;
                    ieVar.f213148b = point.y;
                    ieVar.f213149c = size.getWidth();
                    ieVar.f213150d = size.getHeight();
                    SnsMethodCalculate.markEndTimeMs("getPhotoInfo", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
                    SnsMethodCalculate.markEndTimeMs("access$getPhotoInfo", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$galleryPhotoInfoListener$1");
                    z16 = r222;
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$galleryPhotoInfoListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem$galleryPhotoInfoListener$1");
                return z16;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object R(jz3.v0 r9, c75.s0 r10, pz3.a r11, int r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            java.lang.String r0 = "onBindViewHolder$suspendImpl"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r14 instanceof jz3.t0
            if (r2 == 0) goto L1b
            r2 = r14
            jz3.t0 r2 = (jz3.t0) r2
            int r3 = r2.f285114g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f285114g = r3
            goto L20
        L1b:
            jz3.t0 r2 = new jz3.t0
            r2.<init>(r9, r14)
        L20:
            r8 = r2
            java.lang.Object r14 = r8.f285112e
            uh5.a r2 = uh5.a.f373049d
            int r3 = r8.f285114g
            r4 = 1
            if (r3 == 0) goto L3f
            if (r3 != r4) goto L34
            java.lang.Object r9 = r8.f285111d
            jz3.v0 r9 = (jz3.v0) r9
            kotlin.ResultKt.throwOnFailure(r14)
            goto L55
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r9
        L3f:
            kotlin.ResultKt.throwOnFailure(r14)
            r8.f285111d = r9
            r8.f285114g = r4
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            java.lang.Object r10 = super.c(r4, r5, r6, r7, r8)
            if (r10 != r2) goto L55
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L55:
            com.tencent.mm.sdk.event.IListener r9 = r9.f285135p1
            r9.alive()
            oh5.f0 r9 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.v0.R(jz3.v0, c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object S(jz3.v0 r7, kotlin.coroutines.Continuation r8) {
        /*
            java.lang.String r0 = "onViewRecycled$suspendImpl"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r8 instanceof jz3.u0
            if (r2 == 0) goto L1b
            r2 = r8
            jz3.u0 r2 = (jz3.u0) r2
            int r3 = r2.f285127g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f285127g = r3
            goto L20
        L1b:
            jz3.u0 r2 = new jz3.u0
            r2.<init>(r7, r8)
        L20:
            java.lang.Object r8 = r2.f285125e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f285127g
            oh5.f0 r5 = oh5.f0.f319900a
            r6 = 1
            if (r4 == 0) goto L40
            if (r4 != r6) goto L35
            java.lang.Object r7 = r2.f285124d
            jz3.v0 r7 = (jz3.v0) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L50
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r7
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            r2.f285124d = r7
            r2.f285127g = r6
            super.h(r2)
            if (r5 != r3) goto L50
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L50:
            com.tencent.mm.sdk.event.IListener r7 = r7.f285135p1
            r7.dead()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.v0.S(jz3.v0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract View Q(int i16);

    @Override // kz3.f1, jz3.s0
    public Object c(c75.s0 s0Var, pz3.a aVar, int i16, boolean z16, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
        Object objR = R(this, s0Var, aVar, i16, z16, continuation);
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
        return objR;
    }

    @Override // jz3.g2, jz3.s0
    public Object h(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
        Object objS = S(this, continuation);
        SnsMethodCalculate.markEndTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.item.ImprovePositionTimelineItem");
        return objS;
    }
}
