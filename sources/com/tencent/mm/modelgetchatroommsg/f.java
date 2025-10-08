package com.tencent.mm.modelgetchatroommsg;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.booter.w1;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.plugin.messenger.foundation.o1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h2;
import com.tencent.mm.storage.h9;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import ed3.m;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import r53.i3;
import rg0.j1;
import wq4.b4;
import wq4.v33;
import wq4.w33;

/* loaded from: classes7.dex */
public class f implements h3 {

    /* renamed from: i */
    public static final m f66798i = new m(true);

    /* renamed from: m */
    public static f f66799m;

    /* renamed from: d */
    public d f66800d;

    /* renamed from: e */
    public n1 f66801e;

    /* renamed from: f */
    public final ConcurrentLinkedDeque f66802f = new ConcurrentLinkedDeque();

    /* renamed from: g */
    public volatile boolean f66803g = false;

    /* renamed from: h */
    public e f66804h = new c(this);

    public static f d() {
        if (f66799m == null) {
            synchronized (f.class) {
                if (f66799m == null) {
                    f66799m = new f();
                }
            }
        }
        return f66799m;
    }

    public void a() {
        m2.j("MicroMsg.GetChatroomMsgFetcher", "[cancel]...", null);
        this.f66803g = false;
        this.f66802f.clear();
        n1 n1Var = this.f66801e;
        if (n1Var != null) {
            c3.b(n1Var);
            g(null, -1, new LinkedList());
        }
        this.f66804h = null;
    }

    public void b(String str) {
        if (((h2) ((u1) ((i3) j1.s(i3.class))).aa()).n(str)) {
            m2.j("MicroMsg.GetChatroomMsgFetcher", "[clearConversationDeliverCount] username:%s", str);
            v33 v33Var = new v33();
            v33Var.f412204d = yy0.j1.i(str);
            v33Var.f412205e = 0;
            v33Var.f412209i = 0;
            v33Var.f412206f = 0;
            v33Var.f412207g = 0;
            l lVar = new l();
            lVar.f66574a = v33Var;
            lVar.f66575b = new w33();
            lVar.f66576c = "/cgi-bin/micromsg-bin/getcrmsg";
            lVar.f66577d = 805;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            c3.d(lVar.a(), null, false);
        }
    }

    public void c(String str, long j16, long j17, int i16, e eVar) {
        m2.j("MicroMsg.GetChatroomMsgFetcher", "[fetch] chatroomId:" + str + " msgSeq:" + j16 + " filterSeq:" + j17 + " upDownFlag:" + i16 + " isRunning=" + this.f66803g, null);
        this.f66804h = eVar;
        v33 v33Var = new v33();
        v33Var.f412204d = yy0.j1.i(str);
        v33Var.f412205e = (int) j16;
        v33Var.f412209i = (int) j17;
        v33Var.f412206f = 18;
        v33Var.f412207g = i16;
        l lVar = new l();
        lVar.f66574a = v33Var;
        lVar.f66575b = new w33();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcrmsg";
        lVar.f66577d = 805;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        if (this.f66803g) {
            this.f66802f.add(lVar.a());
        } else {
            this.f66803g = true;
            this.f66801e = c3.e(lVar.a(), this, true, null);
        }
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        LinkedList linkedList;
        m2.j("MicroMsg.GetChatroomMsgFetcher", "[callback] errType:%d errCode:%d errMsg:%s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
        Object[] objArr = null;
        this.f66801e = null;
        try {
            LinkedList linkedList2 = new LinkedList();
            if (n1Var.getType() != 805) {
                g(oVar, -1, linkedList2);
                o oVar2 = (o) this.f66802f.poll();
                if (oVar2 != null) {
                    m2.j("MicroMsg.GetChatroomMsgFetcher", "do next next... %s", Integer.valueOf(this.f66802f.size()));
                    this.f66803g = true;
                    this.f66801e = c3.e(oVar2, this, true, null);
                } else {
                    this.f66803g = false;
                }
                return 0;
            }
            if (i16 != 0 || i17 != 0 || oVar == null) {
                g(oVar, -1, linkedList2);
                o oVar3 = (o) this.f66802f.poll();
                if (oVar3 == null) {
                    this.f66803g = false;
                    return 0;
                }
                m2.j("MicroMsg.GetChatroomMsgFetcher", "do next next... %s", Integer.valueOf(this.f66802f.size()));
                this.f66803g = true;
                this.f66801e = c3.e(oVar3, this, true, null);
                return 0;
            }
            v33 v33Var = (v33) oVar.f66620a.f66594a;
            w33 w33Var = (w33) oVar.f66621b.f66604a;
            if (w33Var != null && (linkedList = w33Var.f413125e) != null) {
                if (linkedList.size() <= 0) {
                    m2.s("MicroMsg.GetChatroomMsgFetcher", "[callback] fetch size is 0! [%s:%s] isUpFlag:%s ChatroomId:%s", Integer.valueOf(v33Var.f412205e), Integer.valueOf(v33Var.f412209i), Integer.valueOf(v33Var.f412207g), yy0.j1.g(v33Var.f412204d));
                    g(oVar, 0, linkedList2);
                    o oVar4 = (o) this.f66802f.poll();
                    if (oVar4 != null) {
                        m2.j("MicroMsg.GetChatroomMsgFetcher", "do next next... %s", Integer.valueOf(this.f66802f.size()));
                        this.f66803g = true;
                        this.f66801e = c3.e(oVar4, this, true, null);
                    } else {
                        this.f66803g = false;
                    }
                    return 0;
                }
                try {
                    r53.h3 h3Var = (r53.h3) n0.c(r53.h3.class);
                    ((u1) ((i3) j1.s(i3.class))).Ka().Sa("MicroMsg.GetChatroomMsgFetcher" + hashCode());
                    Iterator it = f(w33Var.f413125e, v33Var.f412207g == 1, yy0.j1.g(v33Var.f412204d)).iterator();
                    while (it.hasNext()) {
                        p0 p0Var = (p0) it.next();
                        m mVar = f66798i;
                        ((o1) h3Var).getClass();
                        q0 q0VarB = com.tencent.mm.plugin.messenger.foundation.n1.b(p0Var, w1.e(), mVar);
                        if (q0VarB != null) {
                            i8 i8Var = q0VarB.f66650a;
                            if (i8Var == null) {
                                m2.e("MicroMsg.GetChatroomMsgFetcher", "ddMsgReturn.msg == null\uff01may be revoke msg", objArr);
                            } else {
                                linkedList2.add(i8Var);
                            }
                        } else {
                            linkedList2.add(e(p0Var.f66635a, p0Var));
                            m2.j("MicroMsg.GetChatroomMsgFetcher", "addMsgReturn == null! addMsgInfo addMsg type:%s", Integer.valueOf(p0Var.f66635a.f395286g));
                        }
                        objArr = null;
                    }
                    o oVar5 = (o) this.f66802f.poll();
                    if (oVar5 == null) {
                        this.f66803g = false;
                        return 0;
                    }
                    m2.j("MicroMsg.GetChatroomMsgFetcher", "do next next... %s", Integer.valueOf(this.f66802f.size()));
                    this.f66803g = true;
                    this.f66801e = c3.e(oVar5, this, true, null);
                    return 0;
                } finally {
                    ((u1) ((i3) j1.s(i3.class))).Ka().ob("MicroMsg.GetChatroomMsgFetcher" + hashCode());
                    m2.j("MicroMsg.GetChatroomMsgFetcher", "[callback] chatroomId:" + yy0.j1.g(v33Var.f412204d) + " AddMsgList size:" + w33Var.f413125e.size(), null);
                    g(oVar, 0, linkedList2);
                }
            }
            g(oVar, -1, linkedList2);
            Object[] objArr2 = new Object[2];
            objArr2[0] = Boolean.valueOf(w33Var == null);
            objArr2[1] = Boolean.valueOf(w33Var.f413125e == null);
            m2.e("MicroMsg.GetChatroomMsgFetcher", "[callback] resp == null? %b resp.AddMsgList == null? %b", objArr2);
            o oVar6 = (o) this.f66802f.poll();
            if (oVar6 == null) {
                this.f66803g = false;
                return 0;
            }
            m2.j("MicroMsg.GetChatroomMsgFetcher", "do next next... %s", Integer.valueOf(this.f66802f.size()));
            this.f66803g = true;
            this.f66801e = c3.e(oVar6, this, true, null);
            return 0;
        } catch (Throwable th6) {
            o oVar7 = (o) this.f66802f.poll();
            if (oVar7 != null) {
                m2.j("MicroMsg.GetChatroomMsgFetcher", "do next next... %s", Integer.valueOf(this.f66802f.size()));
                this.f66803g = true;
                this.f66801e = c3.e(oVar7, this, true, null);
            } else {
                this.f66803g = false;
            }
            throw th6;
        }
    }

    public final i8 e(b4 b4Var, p0 p0Var) {
        i8 i8Var = new i8();
        i8Var.v1(b4Var.f395294r);
        i8Var.h1(p0Var.f66640f);
        i8Var.u1(b4Var.f395295s);
        String strG = yy0.j1.g(b4Var.f395284e);
        String strG2 = yy0.j1.g(b4Var.f395285f);
        if (((h9) ((u1) ((i3) j1.s(i3.class))).Na()).s0(strG) || ((String) j1.u().d().l(2, "")).equals(strG)) {
            i8Var.p1(1);
            i8Var.G1(strG2);
            i8Var.C1(b4Var.f395288i);
        } else {
            i8Var.p1(0);
            i8Var.G1(strG);
            int i16 = b4Var.f395288i;
            if (i16 <= 3) {
                i16 = 3;
            }
            i8Var.C1(i16);
        }
        if (b4Var.f395286g == 10000) {
            i8Var.C1(4);
        }
        i8Var.i1(2);
        return i8Var;
    }

    public final LinkedList f(List list, boolean z16, String str) {
        Class<i3> cls;
        Iterator it;
        p0 p0Var;
        i8 i8Var;
        Class<i3> cls2 = i3.class;
        long jE0 = ((com.tencent.mm.storage.b4) ((u1) ((i3) j1.s(cls2))).ma()).e0(str);
        LinkedList linkedList = new LinkedList();
        Iterator it5 = list.iterator();
        long j16 = 0;
        long j17 = 0;
        while (it5.hasNext()) {
            b4 b4Var = (b4) it5.next();
            long createTime = b4Var.f395291o * 1000;
            if (j17 == j16) {
                k8 k8VarKa = ((u1) ((i3) j1.s(cls2))).Ka();
                String strG = yy0.j1.g(b4Var.f395284e);
                long j18 = b4Var.f395295s;
                k8VarKa.getClass();
                cls = cls2;
                if (x8.K0(strG)) {
                    it = it5;
                    i8Var = null;
                } else {
                    i8 i8Var2 = new i8();
                    it = it5;
                    Cursor cursorA = k8VarKa.f183579r.a("select * from " + k8VarKa.ya(strG) + " where" + k8VarKa.Ba(strG) + "AND msgSeq<" + j18 + " order by msgSeq DESC limit 1", null, 2);
                    if (cursorA.moveToFirst()) {
                        i8Var2.convertFrom(cursorA);
                    }
                    cursorA.close();
                    i8Var = i8Var2;
                }
                if (i8Var.getCreateTime() / 1000 == b4Var.f395291o) {
                    createTime = i8Var.getCreateTime() + 1;
                }
            } else {
                cls = cls2;
                it = it5;
            }
            long j19 = createTime;
            if (j17 / 1000 == j19 / 1000) {
                j17++;
                p0Var = new p0(b4Var, true, false, z16, j17);
            } else {
                p0Var = new p0(b4Var, true, false, z16, j19);
                j17 = j19;
            }
            if (jE0 < j17) {
                linkedList.add(p0Var);
            } else {
                m2.s("MicroMsg.GetChatroomMsgFetcher", "this conversation[%s] has delete before! lastDeleteCreateTime:%s curTime:%s", str, Long.valueOf(jE0), Long.valueOf(j17));
            }
            cls2 = cls;
            it5 = it;
            j16 = 0;
        }
        return linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x02fc A[LOOP:1: B:281:0x02f6->B:283:0x02fc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:397:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(com.tencent.mm.modelbase.o r40, int r41, java.util.LinkedList r42) {
        /*
            Method dump skipped, instructions count: 1695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelgetchatroommsg.f.g(com.tencent.mm.modelbase.o, int, java.util.LinkedList):void");
    }
}
