package n73;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import nt0.n8;

/* loaded from: classes14.dex */
public class k implements a {

    /* renamed from: f, reason: collision with root package name */
    public static k f309290f;

    /* renamed from: a, reason: collision with root package name */
    public e f309291a;

    /* renamed from: b, reason: collision with root package name */
    public int f309292b;

    /* renamed from: c, reason: collision with root package name */
    public long f309293c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f309294d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f309295e = false;

    public void a() {
        m2.e("MicroMsg.MsgSynchronizeServer", "MsgSynchronizeServer cancel, Caller:%s", c4.a());
        this.f309291a.f309260a = true;
        this.f309295e = false;
    }

    public final void b(String str) {
        if (str.equals("afterLogin")) {
            g0.INSTANCE.idkeyStat(466L, 2L, 1L, false);
        } else if (str.equals("afterSleep")) {
            g0.INSTANCE.idkeyStat(466L, 17L, 1L, false);
        } else if (str.equals("getMore")) {
            g0.INSTANCE.idkeyStat(466L, 33L, 1L, false);
        }
    }

    public final void c(f fVar, boolean z16) {
        String str;
        m2.j("MicroMsg.MsgSynchronizeServer", "msgSynchronize start send AppMsg, isEmpty[%b].", Boolean.valueOf(z16));
        n8.e().a(222, new j(this, fVar));
        if (fVar.f309262a.equals("getMore")) {
            str = fVar.f309267f + "," + fVar.f309268g;
        } else {
            str = "";
        }
        String str2 = str;
        n8.e().g(z16 ? new g("", "NULL", 0, fVar.f309272k, fVar.f309262a, str2, fVar.f309273l) : new g(fVar.f309269h, fVar.f309270i, fVar.f309271j, fVar.f309272k, fVar.f309262a, str2, fVar.f309273l));
    }

    public void d(String str, String str2, byte[] bArr, String str3) {
        m2.j("MicroMsg.MsgSynchronizeServer", "start, action:%s, extInfo:%s, loginDevice[%d]", str, str2, Integer.valueOf(this.f309292b));
        if (this.f309295e) {
            m2.e("MicroMsg.MsgSynchronizeServer", "synchronize has Started!!!!! reject! action:%s", str);
            return;
        }
        this.f309295e = true;
        boolean z16 = x8.f182599a;
        this.f309293c = System.currentTimeMillis();
        e eVar = this.f309291a;
        if (eVar != null) {
            eVar.f309260a = true;
        }
        this.f309291a = new e();
        f fVar = new f(str);
        fVar.f309263b = bArr;
        fVar.f309273l = str3;
        if (str.equals("afterLogin")) {
            int i16 = this.f309292b;
            m2.j("MicroMsg.MsgSynchronizeServer", "startLoginSynchronize, loginDevice[%d]", Integer.valueOf(i16));
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(466L, 0L, 1L, false);
            ig1.f.f().c();
            e eVar2 = this.f309291a;
            eVar2.f309261b = this;
            LinkedList linkedListA = eVar2.a();
            m2.j("MicroMsg.MsgSynchronizeServer", "startLoginSynchronize calculateConversationList finish. conversationList size:%d", Integer.valueOf(linkedListA.size()));
            if (linkedListA.size() != 0) {
                int i17 = b.f309249g;
                this.f309291a.b(fVar, linkedListA, i17 < 0 ? i17 : System.currentTimeMillis() - ((((i17 * 24) * 60) * 60) * 1000), System.currentTimeMillis(), b.f309247e);
                return;
            }
            m2.e("MicroMsg.MsgSynchronizeServer", "startLoginSynchronize, No conversation to synchronize", null);
            a();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f309293c;
            g0Var.idkeyStat(466L, 1L, 1L, false);
            g0Var.idkeyStat(466L, 5L, 0L, false);
            g0Var.idkeyStat(466L, 7L, jCurrentTimeMillis, false);
            g0Var.idkeyStat(466L, 11L, 0L, false);
            g0Var.idkeyStat(466L, 12L, 0L, false);
            b.a(0L, jCurrentTimeMillis, 0L, 0L, 0, i16, 1);
            return;
        }
        if (!((Boolean) n8.b().q().m(y2.USERINFO_MSG_SYNCHRONIZE_BOOLEAN, Boolean.FALSE)).booleanValue()) {
            m2.e("MicroMsg.MsgSynchronizeServer", "start reject!!!User did not approve synchroinze!!!!", null);
            a();
            return;
        }
        String[] strArrSplit = str2.split(",");
        if (str.equals("afterSleep")) {
            if (b.f309250h <= 0) {
                m2.e("MicroMsg.MsgSynchronizeServer", "start reject!!!Abtest reject synchroinze after sleep.", null);
                a();
                return;
            }
            if (strArrSplit.length < 2) {
                m2.e("MicroMsg.MsgSynchronizeServer", "start extinfo size wrong, action:%s, exinfo:%s", str, strArrSplit);
                a();
                return;
            }
            long jA = zf1.l.a(strArrSplit[0], 0) * 1000;
            long jA2 = zf1.l.a(strArrSplit[1], 0) * 1000;
            int i18 = this.f309292b;
            m2.j("MicroMsg.MsgSynchronizeServer", "startAfterSleepSynchronize, loginDevice[%d]", Integer.valueOf(i18));
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.idkeyStat(466L, 15L, 1L, false);
            ig1.f.f().c();
            e eVar3 = this.f309291a;
            eVar3.f309261b = this;
            LinkedList linkedListA2 = eVar3.a();
            m2.j("MicroMsg.MsgSynchronizeServer", "startAfterSleepSynchronize getConversationList finish. conversationList size:%d", Integer.valueOf(linkedListA2.size()));
            if (linkedListA2.size() == 0) {
                m2.e("MicroMsg.MsgSynchronizeServer", "startAfterSleepSynchronize, No conversation to synchronize", null);
                a();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f309293c;
                g0Var2.idkeyStat(466L, 16L, 1L, false);
                g0Var2.idkeyStat(466L, 20L, 0L, false);
                g0Var2.idkeyStat(466L, 22L, jCurrentTimeMillis2, false);
                g0Var2.idkeyStat(466L, 26L, 0L, false);
                g0Var2.idkeyStat(466L, 27L, 0L, false);
                b.a(0L, jCurrentTimeMillis2, 0L, 0L, 0, i18, 2);
                return;
            }
            int i19 = b.f309249g;
            long jCurrentTimeMillis3 = i19 < 0 ? i19 : System.currentTimeMillis() - ((((i19 * 24) * 60) * 60) * 1000);
            long j16 = jA < jCurrentTimeMillis3 ? jCurrentTimeMillis3 : jA;
            if (jA2 == 0) {
                jA2 = System.currentTimeMillis();
            }
            if (j16 <= jA2) {
                this.f309291a.b(fVar, linkedListA2, j16, jA2, b.f309247e);
                return;
            } else {
                m2.e("MicroMsg.MsgSynchronizeServer", "startAfterSleepSynchronize no msg should be synchroinzed. startTime[%d], endTIme[%d]", Long.valueOf(j16), Long.valueOf(jA2));
                c(fVar, true);
                return;
            }
        }
        if (str.equals("getMore")) {
            if (b.f309251i <= 0) {
                m2.e("MicroMsg.MsgSynchronizeServer", "start reject!!!Abtest reject synchroinze after sleep.", null);
                a();
                return;
            }
            if (strArrSplit.length < 5) {
                m2.e("MicroMsg.MsgSynchronizeServer", "start extinfo size wrong, action:%s, exinfo:%s", str, strArrSplit);
                a();
                return;
            }
            String str4 = strArrSplit[0];
            long jA3 = zf1.l.a(strArrSplit[1], 0) * 1000;
            long jA4 = 1000 * zf1.l.a(strArrSplit[2], 0);
            fVar.f309267f = new String(strArrSplit[3]);
            int iO = x8.O(strArrSplit[4], 0);
            int i26 = this.f309292b;
            m2.j("MicroMsg.MsgSynchronizeServer", "startGetMoreSynchronize, loginDevice[%d]", Integer.valueOf(i26));
            g0 g0Var3 = g0.INSTANCE;
            g0Var3.idkeyStat(466L, 31L, 1L, false);
            ig1.f.f().c();
            this.f309291a.f309261b = this;
            LinkedList linkedList = new LinkedList();
            if (!x8.K0(str4)) {
                int iV8 = ((k8) ig1.f.f().e().g()).V8(str4);
                m2.j("MicroMsg.MsgSynchronizePack", "addConversationList user:%s convMsgCount:%d", str4, Integer.valueOf(iV8));
                if (iV8 > 0) {
                    linkedList.add(new d(str4));
                }
            }
            m2.j("MicroMsg.MsgSynchronizeServer", "startGetMoreSynchronize addConversationList finish. conversationList size:%d", Integer.valueOf(linkedList.size()));
            if (linkedList.size() != 0) {
                this.f309291a.b(fVar, linkedList, jA3, jA4, iO);
                return;
            }
            m2.e("MicroMsg.MsgSynchronizeServer", "startGetMoreSynchronize, No conversation to synchronize", null);
            a();
            long jCurrentTimeMillis4 = System.currentTimeMillis() - this.f309293c;
            g0Var3.idkeyStat(466L, 32L, 1L, false);
            g0Var3.idkeyStat(466L, 36L, 0L, false);
            g0Var3.idkeyStat(466L, 38L, jCurrentTimeMillis4, false);
            g0Var3.idkeyStat(466L, 42L, 0L, false);
            g0Var3.idkeyStat(466L, 43L, 0L, false);
            b.a(0L, jCurrentTimeMillis4, 0L, 0L, 0, i26, 3);
        }
    }
}
