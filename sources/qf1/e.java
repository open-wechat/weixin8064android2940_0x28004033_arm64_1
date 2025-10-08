package qf1;

import android.animation.Animator;
import com.tencent.mm.plugin.audio.view.BizAudioPlayerDraggableLayout;

/* loaded from: classes14.dex */
public final class e extends a {

    /* renamed from: d */
    public final /* synthetic */ BizAudioPlayerDraggableLayout f336457d;

    /* renamed from: e */
    public final /* synthetic */ int f336458e;

    public e(BizAudioPlayerDraggableLayout bizAudioPlayerDraggableLayout, int i16) {
        this.f336457d = bizAudioPlayerDraggableLayout;
        this.f336458e = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f336457d.setSettling(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003b  */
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
            com.tencent.mm.plugin.audio.view.BizAudioPlayerDraggableLayout r6 = r5.f336457d
            r0 = 0
            r6.setSettling(r0)
            int r1 = r6.getEdgeAttached()
            int r1 = -r1
            r2 = 1
            int r3 = r5.f336458e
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
            goto L55
        L3b:
            int r1 = r6.getEdgeAttached()
            if (r3 != r1) goto L55
            float r1 = r6.getTranslation()
            float r3 = r6.getBorderClose()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L4f
            r1 = r2
            goto L50
        L4f:
            r1 = r0
        L50:
            if (r1 == 0) goto L55
            r6.setDrawerOpen(r0)
        L55:
            float r1 = r6.getTranslation()
            float r3 = r6.getBorderExpand()
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L63
            r3 = r2
            goto L64
        L63:
            r3 = r0
        L64:
            if (r3 == 0) goto L6a
            r6.c()
            goto L78
        L6a:
            float r3 = r6.getBorderPeek()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L73
            r0 = r2
        L73:
            if (r0 == 0) goto L78
            r6.e()
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qf1.e.onAnimationEnd(android.animation.Animator):void");
    }
}
