package lu2;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class s0 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JumpInfo f300694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f300695e;

    public s0(x xVar, JumpInfo jumpInfo) {
        this.f300695e = xVar;
        this.f300694d = jumpInfo;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$3", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$3", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b2  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onDoubleTap(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lu2.s0.onDoubleTap(android.view.MotionEvent):boolean");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$3", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$3", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSingleTapConfirmed(android.view.MotionEvent r21) {
        /*
            r20 = this;
            r0 = r20
            lu2.x r1 = r0.f300695e
            du2.h r2 = r1.M
            if (r2 == 0) goto L82
            boolean r2 = r1.r()
            if (r2 != 0) goto L82
            du2.h r2 = r1.M
            hu2.e r2 = (hu2.e) r2
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r2 = r2.field_jumpInfo
            if (r2 == 0) goto L46
            int r2 = r2.jump_type
            r3 = 1
            if (r2 != r3) goto L46
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r2 = r0.f300694d
            if (r2 == 0) goto L46
            java.lang.String r3 = r2.jump_url
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 != 0) goto L46
            java.lang.String r3 = r2.preload_id
            if (r3 != 0) goto L2d
            java.lang.String r3 = ""
        L2d:
            du2.h r4 = r1.M
            hu2.e r4 = (hu2.e) r4
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r4 = r4.field_jumpInfo
            java.lang.String r4 = r4.preload_id
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L46
            java.lang.String r3 = r2.jump_url
            lu2.m0 r4 = new lu2.m0
            r4.<init>(r1, r2)
            com.tencent.mm.plugin.game.luggage.p1.a(r3, r4)
            goto L67
        L46:
            du2.h r2 = r1.M
            hu2.e r2 = (hu2.e) r2
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r2 = r2.field_jumpInfo
            android.content.Context r3 = r1.f300710g
            bu2.y.h(r3, r2)
            du2.h r2 = r1.M
            hu2.e r2 = (hu2.e) r2
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r2 = r2.field_jumpInfo
            if (r2 == 0) goto L67
            java.lang.String r2 = r2.jump_url
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "GameChatRoom.GameChatItemVH"
            java.lang.String r4 = "user userdata url: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
        L67:
            com.tencent.mm.game.report.f r5 = com.tencent.mm.game.report.g.f64197a
            r6 = 4
            r8 = 2
            long r10 = r1.f300712i
            long r12 = r1.f300711h
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack r2 = r1.f300713m
            long r14 = r2.seq
            java.lang.String r2 = r2.from_username
            r17 = 0
            int r1 = r1.X
            r16 = r2
            r19 = r1
            r5.g(r6, r8, r10, r12, r14, r16, r17, r19)
        L82:
            boolean r1 = super.onSingleTapConfirmed(r21)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: lu2.s0.onSingleTapConfirmed(android.view.MotionEvent):boolean");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$3", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$3", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
