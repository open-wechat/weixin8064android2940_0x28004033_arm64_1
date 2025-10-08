package w34;

import android.view.View;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;

/* loaded from: classes10.dex */
public class y implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f388865d;

    public y(TalkRoomUI talkRoomUI, b0 b0Var) {
        this.f388865d = b0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$7"
            java.lang.String r1 = "android/view/View$OnTouchListener"
            java.lang.String r2 = "onTouch"
            java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r9)
            r4.add(r10)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r8
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            w34.b0 r9 = r8.f388865d
            r9.getClass()
            int r0 = r10.getAction()
            r1 = 1
            if (r0 != 0) goto L40
            float r0 = r10.getX()
            r9.f388821a = r0
            float r10 = r10.getY()
            r9.f388822b = r10
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r2 = android.os.SystemClock.elapsedRealtime()
            r9.f388823c = r2
            goto L80
        L40:
            if (r0 == r1) goto L45
            r2 = 3
            if (r0 != r2) goto L7f
        L45:
            float r0 = r10.getX()
            float r2 = r9.f388821a
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            float r2 = r9.f388822b
            float r10 = r10.getY()
            float r2 = r2 - r10
            r10 = 1120403456(0x42c80000, float:100.0)
            int r10 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r10 < 0) goto L7f
            float r10 = r2 / r0
            r0 = 1073741824(0x40000000, float:2.0)
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 <= 0) goto L7f
            long r3 = r9.f388823c
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r3
            float r10 = (float) r5
            float r2 = r2 / r10
            r10 = 1058642330(0x3f19999a, float:0.6)
            int r10 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r10 <= 0) goto L7f
            w34.x r9 = (w34.x) r9
            com.tencent.mm.plugin.talkroom.ui.TalkRoomUI r9 = r9.f388864d
            r9.onBackPressed()
            goto L80
        L7f:
            r1 = 0
        L80:
            java.lang.String r4 = "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$7"
            java.lang.String r5 = "android/view/View$OnTouchListener"
            java.lang.String r6 = "onTouch"
            java.lang.String r7 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r2 = r1
            r3 = r8
            ie0.a.i(r2, r3, r4, r5, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: w34.y.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
