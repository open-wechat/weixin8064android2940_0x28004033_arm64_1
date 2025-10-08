package j52;

import android.content.Intent;
import android.view.View;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f276909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f276910e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f276911f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f276912g;

    public b(kotlin.jvm.internal.c0 c0Var, l lVar, Intent intent, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f276909d = c0Var;
        this.f276910e = lVar;
        this.f276911f = intent;
        this.f276912g = o3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r9) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/feed/ui/uic/ChatRoomCustomUIC$beforeGotoLive$2$1$2"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r9)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r8
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            kotlin.jvm.internal.c0 r9 = r8.f276909d
            r0 = 1
            r9.f292771d = r0
            j52.m r9 = j52.m.f277097a
            java.lang.String r1 = "room_live_start"
            java.lang.String r2 = "153"
            r9.b(r1, r2)
            java.lang.Class<yc2.h0> r9 = yc2.h0.class
            bv4.m r1 = bv4.n0.c(r9)
            yc2.h0 r1 = (yc2.h0) r1
            yc2.n3 r2 = yc2.n3.f434164i
            r1.Kd(r2)
            j52.l r1 = r8.f276910e
            java.lang.String r3 = r1.f277077d
            if (r3 == 0) goto L45
            int r4 = r3.length()
            if (r4 != 0) goto L43
            goto L45
        L43:
            r4 = 0
            goto L46
        L45:
            r4 = r0
        L46:
            if (r4 == 0) goto L49
            goto La1
        L49:
            java.lang.Class<iw.i> r4 = iw.i.class
            bv4.m r4 = bv4.n0.c(r4)
            iw.i r4 = (iw.i) r4
            hw.a r4 = (hw.a) r4
            int r4 = r4.aa(r3)
            java.lang.Class<ao1.f> r5 = ao1.f.class
            wg0.a r5 = rg0.j1.s(r5)
            ao1.f r5 = (ao1.f) r5
            zn1.a r5 = (zn1.a) r5
            com.tencent.mm.storage.f2 r5 = r5.a()
            com.tencent.mm.storage.e2 r5 = r5.G0(r3)
            java.lang.String r6 = nt0.w1.s()
            if (r5 == 0) goto L7e
            boolean r7 = r5.R0(r6)
            boolean r5 = r5.O0(r6)
            if (r7 == 0) goto L7a
            goto L7f
        L7a:
            if (r5 == 0) goto L7e
            r0 = 2
            goto L7f
        L7e:
            r0 = 3
        L7f:
            bv4.m r9 = bv4.n0.c(r9)
            yc2.h0 r9 = (yc2.h0) r9
            r9.getClass()
            yc2.h4 r9 = yc2.h0.f433913i
            java.lang.String r5 = "roomid"
            r9.a(r5, r3)
            java.lang.String r3 = "roomrole"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r9.a(r3, r0)
            java.lang.String r0 = "roomcount"
            java.lang.String r3 = java.lang.String.valueOf(r4)
            r9.a(r0, r3)
        La1:
            java.lang.String r9 = "KEY_PARAMS_SOURCE_TYPE"
            android.content.Intent r0 = r8.f276911f
            r0.putExtra(r9, r2)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "goLive fromChatRoomId:"
            r9.<init>(r2)
            java.lang.String r2 = r1.f277077d
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            r2 = 0
            java.lang.String r3 = "SimpleUIComponent"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r2)
            java.lang.String r9 = r1.f277077d
            java.lang.String r1 = "KEY_PARAMS_FROM_CHATROOM_ID"
            r0.putExtra(r1, r9)
            com.tencent.mm.ui.widget.dialog.o3 r9 = r8.f276912g
            r9.z()
            java.lang.String r9 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/plugin/finder/feed/ui/uic/ChatRoomCustomUIC$beforeGotoLive$2$1$2"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r8, r1, r2, r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.b.onClick(android.view.View):void");
    }
}
