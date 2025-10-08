package fj1;

import android.content.Context;
import com.tencent.mm.modelbase.g2;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.b1;

/* loaded from: classes9.dex */
public class r0 implements g2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f229680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f229681e;

    public r0(s0 s0Var, Context context) {
        this.f229681e = s0Var;
        this.f229680d = context;
    }

    @Override // com.tencent.mm.modelbase.g2
    public void n(s1 s1Var) {
        boolean z16 = b1.f264818a;
        if (b1.f264819b) {
            m2.e("MicroMsg.MMCoreInitTask", "onPrepareDispatcher, disable push", null);
        } else {
            this.f229681e.f229682d.a(this.f229680d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    @Override // com.tencent.mm.modelbase.g2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(com.tencent.mm.modelbase.s1 r6, boolean r7) {
        /*
            r5 = this;
            if (r7 == 0) goto La2
            boolean r6 = r6.f66676n
            if (r6 != 0) goto La2
            fj1.s0 r6 = r5.f229681e
            r6.getClass()
            boolean r6 = iv0.m.c()
            r7 = 0
            if (r6 == 0) goto L13
            goto L2a
        L13:
            com.tencent.mm.autogen.events.TalkRoomServerEvent r6 = new com.tencent.mm.autogen.events.TalkRoomServerEvent
            r6.<init>()
            dl.ly r0 = r6.f52222g
            r1 = 1
            r0.f213549a = r1
            r6.e()
            dl.my r6 = r6.f52223h
            java.lang.String r6 = r6.f213620a
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r6 != 0) goto L2b
        L2a:
            r1 = r7
        L2b:
            java.lang.String r6 = "MicroMsg.MMCoreInitTask"
            r0 = 0
            if (r1 != 0) goto L36
            java.lang.String r7 = "can't kill the working process"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r7, r0)
            return
        L36:
            com.tencent.mm.ui.nb.k()
            com.tencent.mm.sdk.platformtools.m2.a()
            com.tencent.mars.Mars.onSingalCrash(r7)
            java.lang.String r1 = "now killing the working process...."
            com.tencent.mm.sdk.platformtools.m2.e(r6, r1, r0)
            java.util.HashSet r6 = yy0.e.f440396a
            byte[] r6 = yy0.d.f440384i
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.tencent.mm.booter.NotifyReceiver$NotifyService> r2 = com.tencent.mm.booter.NotifyReceiver.NotifyService.class
            r1.<init>(r6, r2)
            oq4.l.D(r1)
            fj1.q0 r6 = new fj1.q0
            r6.<init>(r5)
            java.util.List r1 = com.tencent.mm.modelavatar.z0.f66472a
            rg0.m r1 = rg0.j1.b()
            boolean r1 = r1.m()
            if (r1 != 0) goto L67
            goto La2
        L67:
            com.tencent.mm.modelavatar.r0 r1 = com.tencent.mm.modelavatar.b1.ma()
            r1.getClass()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r3 = "select username from img_flag where username not in (select username from rcontact ) and username not like \"%@qqim\" and username not like \"%@bottle\";"
            r4 = 2
            xu4.a0 r1 = r1.f66429d
            android.database.Cursor r0 = r1.a(r3, r0, r4)
        L7d:
            boolean r1 = r0.moveToNext()
            if (r1 == 0) goto L8b
            java.lang.String r1 = r0.getString(r7)
            r2.add(r1)
            goto L7d
        L8b:
            r0.close()
            com.tencent.mm.modelavatar.z0.f66472a = r2
            int r7 = r2.size()
            if (r7 > 0) goto L97
            goto La2
        L97:
            com.tencent.mm.modelavatar.x0 r7 = com.tencent.mm.modelavatar.z0.f66474c
            com.tencent.mm.modelavatar.y0 r0 = r7.f66465g
            r0.f66471d = r6
            r0 = 10
            r7.c(r0, r0)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fj1.r0.o(com.tencent.mm.modelbase.s1, boolean):void");
    }
}
