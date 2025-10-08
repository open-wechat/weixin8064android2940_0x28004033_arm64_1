package nm;

import android.text.TextUtils;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import gl.o9;
import j11.w0;
import java.util.ArrayList;
import java.util.LinkedList;
import km.l0;
import lt4.d0;
import lt4.i0;
import lt4.u;
import nt0.g9;
import r53.i3;
import rg0.j1;
import rn0.q;

@cv4.b
/* loaded from: classes7.dex */
public class j extends w implements i {

    /* renamed from: d */
    public rm.e f312715d = null;

    /* renamed from: e */
    public jm.k f312716e = null;

    /* renamed from: f */
    public rm.i f312717f = null;

    /* renamed from: g */
    public volatile jm.j f312718g = null;

    /* renamed from: h */
    public rm.b f312719h = null;

    public void Ba(String str) {
        if (d3.A4(str)) {
            m2.j("MicroMsg.roomtools.PluginChatroomUI", "handleChatroomBackup talker:%s", str);
            rm.h hVarC = l0.c(str);
            if (hVarC == null || hVarC.field_queryState == 0) {
                return;
            }
            hVarC.field_queryState = 0;
            m2.j("MicroMsg.roomtools.PluginChatroomUI", "handleChatroomBackup result:%s", Boolean.valueOf(((j) n0.c(j.class)).ga().update(hVarC, new String[0])));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ca(com.tencent.mm.storage.i8 r8) {
        /*
            r7 = this;
            java.lang.String r0 = r8.V0()
            boolean r0 = com.tencent.mm.storage.d3.A4(r0)
            if (r0 == 0) goto L7b
            java.lang.String r0 = r8.j()
            rn0.q r0 = rn0.q.u(r0)
            if (r0 != 0) goto L15
            return
        L15:
            java.lang.String r1 = r8.V0()
            rm.h r1 = km.l0.c(r1)
            if (r1 != 0) goto L20
            return
        L20:
            int r2 = r1.field_queryState
            if (r2 != 0) goto L25
            return
        L25:
            boolean r2 = vt0.g.a(r0)
            r3 = 0
            if (r2 != 0) goto L3a
            int r0 = r0.f347435i
            r2 = 44
            if (r0 != r2) goto L34
            r0 = 1
            goto L35
        L34:
            r0 = r3
        L35:
            if (r0 == 0) goto L38
            goto L3a
        L38:
            r0 = 0
            goto L3e
        L3a:
            com.tencent.mm.chatroom.storage.GroupToolItem r0 = km.l0.b(r8)
        L3e:
            boolean r2 = km.l0.d(r8)
            if (r2 == 0) goto L51
            com.tencent.mm.chatroom.storage.GroupToolItem r0 = new com.tencent.mm.chatroom.storage.GroupToolItem
            java.lang.String r2 = ""
            long r4 = r8.getCreateTime()
            java.lang.String r6 = "roomaa@app.origin"
            r0.<init>(r6, r2, r4)
        L51:
            if (r0 == 0) goto L7b
            r1.y0(r0)
            java.lang.Class<nm.j> r0 = nm.j.class
            bv4.m r0 = bv4.n0.c(r0)
            nm.j r0 = (nm.j) r0
            rm.i r0 = r0.ga()
            java.lang.String[] r2 = new java.lang.String[r3]
            boolean r0 = r0.update(r1, r2)
            java.lang.String r8 = r8.V0()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r0}
            java.lang.String r0 = "MicroMsg.roomtools.PluginChatroomUI"
            java.lang.String r1 = "handleGroupToolByReceiverAppMsg room:%s result:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r8)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nm.j.Ca(com.tencent.mm.storage.i8):void");
    }

    public void aa(w0 w0Var, rm.c cVar) {
        i8 i8VarH2;
        String strJ;
        q qVarU;
        if (cVar == null) {
            return;
        }
        String str = cVar.field_shareKey;
        String str2 = cVar.field_shareName;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && cVar.D0() != 0 && (strJ = (i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(cVar.field_roomname, cVar.D0())).j()) != null && (qVarU = q.u(g9.l(true, strJ, i8VarH2.J0()))) != null) {
            str = qVarU.f347450l2;
            str2 = cVar.field_roomname;
        }
        w0Var.C = str;
        w0Var.D = str2;
    }

    public rm.b da() {
        j1.b().c();
        if (this.f312719h == null) {
            j1.i();
            this.f312719h = new rm.b(j1.u().f345459f);
        }
        return this.f312719h;
    }

    public rm.e fa() {
        j1.b().c();
        if (this.f312715d == null) {
            j1.i();
            this.f312715d = new rm.e(j1.u().f345459f);
        }
        return this.f312715d;
    }

    public rm.i ga() {
        j1.b().c();
        if (this.f312717f == null) {
            j1.i();
            this.f312717f = new rm.i(j1.u().f345459f);
        }
        return this.f312717f;
    }

    public jm.j ma() {
        j1.b().c();
        if (this.f312718g == null) {
            synchronized (this) {
                if (this.f312718g == null) {
                    this.f312718g = new jm.j();
                }
            }
        }
        return this.f312718g;
    }

    public jm.k sa() {
        j1.b().c();
        if (this.f312716e == null) {
            this.f312716e = new jm.k();
        }
        return this.f312716e;
    }

    public int ya(String str, long j16) {
        i0 i0Var = o9.f251533o;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        u uVar = new u(o9.f251535q.j(str));
        uVar.f(o9.f251538t.i(0).d(o9.f251537s.i(0)));
        linkedList2.add(o9.f251539u.u());
        d0 d0VarG = o9.f251533o.g(linkedList);
        d0VarG.f300465d = uVar;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        ArrayList arrayList = (ArrayList) d0VarG.a().k(j1.u().f345459f, o9.class);
        if (arrayList.size() <= 0 || ((o9) arrayList.get(0)).field_updateTime <= j16) {
            return 0;
        }
        return arrayList.size();
    }
}
