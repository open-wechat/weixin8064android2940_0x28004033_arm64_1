package bo2;

import android.animation.Animator;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import z22.z;

/* loaded from: classes2.dex */
public final class w extends z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderDraggableLayout f17230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17231e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f17232f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f17233g;

    public w(FinderDraggableLayout finderDraggableLayout, int i16, r rVar, di5.a aVar) {
        this.f17230d = finderDraggableLayout;
        this.f17231e = i16;
        this.f17232f = rVar;
        this.f17233g = aVar;
    }

    @Override // z22.z, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f17230d.setSettling(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    @Override // android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAnimationEnd(android.animation.Animator r6) {
        /*
            r5 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.o.g(r6, r0)
            com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout r6 = r5.f17230d
            r0 = 0
            r6.setSettling(r0)
            int r1 = r6.getEdgeAttached()
            int r1 = -r1
            r2 = 1
            int r3 = r5.f17231e
            if (r3 != r1) goto L3b
            float r1 = r6.getTranslation()
            float r4 = r6.getBorderPeek()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L23
            r1 = r2
            goto L24
        L23:
            r1 = r0
        L24:
            if (r1 != 0) goto L37
            float r1 = r6.getTranslation()
            float r4 = r6.getBorderExpand()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L34
            r1 = r2
            goto L35
        L34:
            r1 = r0
        L35:
            if (r1 == 0) goto L3b
        L37:
            r6.setDrawerOpen(r2)
            goto L5a
        L3b:
            int r1 = r6.getEdgeAttached()
            if (r3 != r1) goto L5a
            float r1 = r6.getTranslation()
            float r3 = r6.getBorderClose()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L4f
            r1 = r2
            goto L50
        L4f:
            r1 = r0
        L50:
            if (r1 == 0) goto L5a
            bo2.r r1 = r5.f17232f
            r6.h(r1)
            r6.setDrawerOpen(r0)
        L5a:
            float r1 = r6.getTranslation()
            float r3 = r6.getBorderExpand()
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L68
            r3 = r2
            goto L69
        L68:
            r3 = r0
        L69:
            if (r3 == 0) goto L74
            r6.e()
            bo2.s r0 = bo2.s.f17223f
            r6.setCurrentState(r0)
            goto L87
        L74:
            float r3 = r6.getBorderPeek()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L7d
            r0 = r2
        L7d:
            if (r0 == 0) goto L87
            r6.g()
            bo2.s r0 = bo2.s.f17222e
            r6.setCurrentState(r0)
        L87:
            di5.a r6 = r5.f17233g
            if (r6 == 0) goto L8e
            r6.invoke()
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bo2.w.onAnimationEnd(android.animation.Animator):void");
    }
}
