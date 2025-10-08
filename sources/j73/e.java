package j73;

import bv4.n0;
import bv4.w;
import com.tencent.mm.repairer.config.chatting.RepairerConfigQuoteJumpOpt;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.support.CancellationSignal;
import ht4.i0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import nt0.s9;
import rg0.j1;
import sn0.g0;
import sn0.p;
import xu4.a0;

@cv4.b
/* loaded from: classes7.dex */
public class e extends w implements o50.e {

    /* renamed from: d, reason: collision with root package name */
    public m73.a f278434d = null;

    public boolean Ba() {
        return qy1.d.g().c(new RepairerConfigQuoteJumpOpt()) == 1;
    }

    public boolean aa(String str, long j16) {
        m73.a aVarGa = ga();
        aVarGa.getClass();
        if (j16 <= 0) {
            m2.e("MicroMsg.msgquote.MsgQuoteStorage", "deleteMsgQuoteByMsgId:%s", Long.valueOf(j16));
            return false;
        }
        i0 i0Var = aVarGa.f303022d;
        int iDelete = i0Var.delete("MsgQuote", "msgId=? and quotedMsgTalker=? ", new String[]{j16 + "", str});
        if (iDelete < 0) {
            if (!p.T0.a("MsgQuote")) {
                iDelete = i0Var.delete("MsgQuote", "msgId=? ", new String[]{j16 + ""});
            }
            m2.e("MicroMsg.msgquote.MsgQuoteStorage", "deleteMsgQuoteByMsgId failed, msgId:%s, result:%d", Long.valueOf(j16), Integer.valueOf(iDelete));
        } else {
            m2.j("MicroMsg.msgquote.MsgQuoteStorage", "deleteMsgQuoteByMsgId, msgId:%s, result:%d", Long.valueOf(j16), Integer.valueOf(iDelete));
        }
        return iDelete >= 0;
    }

    public wn4.b da(String str, long j16) {
        m73.b bVarX0 = ((e) ((o50.e) n0.c(o50.e.class))).ga().x0(str, j16);
        if (bVarX0 != null) {
            return ((e) ((o50.e) n0.c(o50.e.class))).fa(bVarX0, false);
        }
        return null;
    }

    public wn4.b fa(m73.b bVar, boolean z16) {
        Map mapC;
        String str = null;
        if (bVar == null) {
            return null;
        }
        i8 i8VarS1 = g0.S1(bVar.field_quotedMsgTalker, bVar.field_quotedMsgId);
        if (z16 && i8VarS1 == null) {
            m2.e("MicroMsg.msgquote.PluginMsgQuote", "onlyForQuoteMsgExist referMsg not found! referMsgId: %d, referMsgTalker: %s", Long.valueOf(bVar.field_quotedMsgId), bVar.field_quotedMsgTalker);
            return null;
        }
        wn4.b bVar2 = new wn4.b();
        wn4.g gVar = new wn4.g();
        gVar.u(bVar.field_quotedMsgSvrId);
        if (i8VarS1 != null) {
            String strS = s9.s(i8VarS1.G);
            if (strS == null) {
                strS = "";
            }
            gVar.t(strS);
            gVar.p(i8VarS1.getCreateTime() / 1000);
            String str2 = i8VarS1.G;
            if (!x8.K0(str2) && (mapC = da.c(str2, "msgsource", null)) != null) {
                str = (String) mapC.get(".msgsource.signature");
            }
            gVar.s(str != null ? str : "");
        }
        bVar2.m(gVar);
        return bVar2;
    }

    public final m73.a ga() {
        j1.b().c();
        if (this.f278434d == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            j1.i();
            this.f278434d = new m73.a(j1.u().f345459f, m73.a.f303020f);
            m2.j("MicroMsg.msgquote.PluginMsgQuote", "create msgQuote called cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        return this.f278434d;
    }

    public List ma(int i16, CancellationSignal cancellationSignal) {
        Cursor cursorQuery;
        m73.a aVarGa = ga();
        aVarGa.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        i0 i0Var = aVarGa.f303022d;
        if (i0Var instanceof a0) {
            cursorQuery = ((a0) i0Var).r().query(false, "MsgQuote", m73.b.f303023x.f264827c, "quotedMsgTalker IS NULL", new String[0], null, null, null, i16 + "", cancellationSignal);
        } else {
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            return null;
        }
        while (cursorQuery.moveToNext()) {
            m73.b bVar = new m73.b();
            bVar.convertFrom(cursorQuery);
            arrayList.add(bVar);
        }
        cursorQuery.close();
        m2.j("MicroMsg.msgquote.MsgQuoteStorage", "getNonTalkers, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", size = " + arrayList.size(), null);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void sa(long r7, long r9, java.lang.String r11, long r12) {
        /*
            r6 = this;
            r0 = 0
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            java.lang.String r1 = "MicroMsg.msgquote.PluginMsgQuote"
            if (r0 > 0) goto L1a
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Long r8 = java.lang.Long.valueOf(r9)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8, r11}
            java.lang.String r8 = "quotedMsgSvrid is illegal, msgId:%s msgSvrid:%s talker:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r8, r7)
            return
        L1a:
            m73.b r0 = new m73.b
            r0.<init>()
            r0.field_msgId = r7
            r0.field_msgSvrId = r9
            r0.field_quotedMsgSvrId = r12
            r0.field_quotedMsgTalker = r11
            java.lang.Class<r53.i3> r2 = r53.i3.class
            wg0.a r2 = rg0.j1.s(r2)
            r53.i3 r2 = (r53.i3) r2
            com.tencent.mm.plugin.messenger.foundation.u1 r2 = (com.tencent.mm.plugin.messenger.foundation.u1) r2
            com.tencent.mm.storage.k8 r2 = r2.Ka()
            com.tencent.mm.storage.i8 r2 = r2.H2(r11, r12)
            long r3 = r2.getMsgId()
            r0.field_quotedMsgId = r3
            boolean r3 = r2.V2()
            r4 = 1
            if (r3 != 0) goto L56
            int r2 = r2.F
            r3 = 4
            r2 = r2 & r3
            r5 = 0
            if (r2 != r3) goto L4f
            r2 = r4
            goto L50
        L4f:
            r2 = r5
        L50:
            if (r2 == 0) goto L53
            goto L56
        L53:
            r0.field_status = r5
            goto L5e
        L56:
            r0.field_status = r4
            r2 = 0
            java.lang.String r3 = "handleReceivedQuoteMsg(), fix revoke status"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
        L5e:
            m73.a r2 = r6.ga()
            boolean r0 = r2.S0(r0)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.Long r8 = java.lang.Long.valueOf(r9)
            java.lang.Long r9 = java.lang.Long.valueOf(r12)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8, r11, r9, r10}
            java.lang.String r8 = "handleReceivedQuoteMsg() msgId:%s msgSvrid:%s talker:%s quotedMsgSvrid:%s result:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j73.e.sa(long, long, java.lang.String, long):void");
    }

    public void ya(String str, long j16, long j17) {
        m73.b bVarG0 = ga().G0(str, j16);
        if (bVarG0 == null) {
            m2.e("MicroMsg.msgquote.PluginMsgQuote", "handleRevokeMsgBySelf msgId:%s, msgSvrId:%s, msgQuote is null", Long.valueOf(j16), Long.valueOf(j17));
            return;
        }
        bVarG0.field_status = 1;
        m2.j("MicroMsg.msgquote.PluginMsgQuote", "handleRevokeMsgBySelf() msgId:%s msgSvrId:%s result:%s", Long.valueOf(j16), Long.valueOf(j17), Boolean.valueOf(ga().d1(bVarG0)));
    }
}
