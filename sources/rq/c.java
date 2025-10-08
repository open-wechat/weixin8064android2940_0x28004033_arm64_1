package rq;

import com.tencent.mm.modelbase.l0;
import com.tencent.mm.modelbase.m0;
import com.tencent.mm.modelbase.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b7;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.kc;
import vj.l6;
import vj.q7;
import wq4.b4;
import wq4.d4;
import wq4.xn;
import wq4.z63;
import yy0.j1;
import zq.q;
import zs2.k;
import zs2.l;
import zs2.m;

/* loaded from: classes13.dex */
public class c implements m {

    /* renamed from: a, reason: collision with root package name */
    public final List f347733a;

    /* renamed from: b, reason: collision with root package name */
    public final b f347734b;

    /* renamed from: c, reason: collision with root package name */
    public final q7 f347735c;

    public c(List list, q7 q7Var, b bVar) {
        this.f347735c = q7Var;
        this.f347734b = bVar;
        this.f347733a = list;
    }

    public final String a(String str) {
        return ".addmsg" + str;
    }

    public void b() {
        k kVar;
        q qVar;
        n0 n0VarA;
        for (l6 l6Var : this.f347733a) {
            if (l6Var != null && l6Var.field_cgi != null && l6Var.field_cmdid > 0) {
                m2.j("FunctionMsg.FunctionMsgFetcher", "[fetchInternal], functionMsgId: %s", l6Var.field_functionmsgid);
                l6Var.field_status = 0;
                q7 q7Var = this.f347735c;
                int i16 = l6Var.field_cmdid;
                String str = l6Var.field_functionmsgid;
                xn xnVar = l6Var.field_businessInfo;
                ((hp.e) q7Var).getClass();
                try {
                    m0 m0Var = new m0();
                    m0Var.f66598b = str;
                    m0Var.f66597a = xnVar;
                    if (xnVar != null && (n0VarA = l0.a((int) xnVar.f414488d)) != null) {
                        n0VarA.f(i16, m0Var);
                        xnVar.f414489e = m0Var.f66597a.f414489e;
                    }
                } catch (Exception e16) {
                    m2.n("FunctionMsg.FunctionMsgDispatcher", e16, "", new Object[0]);
                }
                HashMap map = sq4.c.f357983a;
                int i17 = l6Var.field_cmdid;
                HashMap map2 = sq4.c.f357983a;
                synchronized (map2) {
                    k kVar2 = (k) map2.get(Integer.valueOf(i17));
                    if (kVar2 == null) {
                        kVar2 = null;
                    }
                    if (kVar2 == null) {
                        Iterator it = ((zq.e) ((zq.c) zq.g.f(l.class)).all()).iterator();
                        do {
                            zq.f fVar = (zq.f) it;
                            if (!fVar.hasNext()) {
                                kVar = sq4.c.f357984b;
                                break;
                            }
                            qVar = (q) fVar.next();
                        } while (!qVar.hasKey(Integer.valueOf(i17)));
                        Object obj = qVar.get();
                        o.d(obj);
                        kVar2 = (l) obj;
                        kVar = kVar2;
                    } else {
                        kVar = kVar2;
                    }
                }
                kVar.b(new oh5.l(l6Var, this));
            } else if (l6Var != null) {
                b4 b4VarC = c(l6Var.field_addMsg, l6Var.field_defaultContent);
                m2.j("FunctionMsg.FunctionMsgFetcher", "[fetchInternal] addMsgDefault is null? %s", b4VarC);
                if (b4VarC != null) {
                    l6Var.field_addMsg = b4VarC;
                }
                l6Var.field_status = l6Var.field_actionTime > kc.a() / 1000 ? -2 : 2;
                b7.f183256d.G0(l6Var.field_functionmsgid, l6Var);
                if (b4VarC != null && this.f347733a.remove(l6Var)) {
                    this.f347734b.a(l6Var);
                } else if (this.f347733a.remove(l6Var)) {
                    this.f347734b.b(l6Var);
                }
            }
        }
    }

    public final b4 c(b4 b4Var, String str) {
        if (b4Var == null) {
            m2.s("FunctionMsg.FunctionMsgFetcher", "null == raw", null);
            return null;
        }
        int iIndexOf = str.indexOf("<addmsg");
        if (iIndexOf == -1) {
            m2.e("FunctionMsg.FunctionMsgFetcher", "msgContent not start with <addmsg! content is null?%s", Boolean.valueOf(x8.K0(str)));
            return null;
        }
        Map mapC = da.c(str.substring(iIndexOf), "addmsg", null);
        StringBuilder sb6 = new StringBuilder();
        if (mapC.containsKey(a(".msgid"))) {
            int iO = x8.O((String) mapC.get(a(".msgid")), 0);
            b4Var.f395283d = iO;
            sb6.append("msgid:" + iO);
        }
        if (mapC.containsKey(a(".newmsgid"))) {
            long jU = x8.U((String) mapC.get(a(".newmsgid")), 0L);
            b4Var.f395294r = jU;
            sb6.append(" newMsgId:" + jU);
        }
        if (mapC.containsKey(a(".msgseq"))) {
            int iO2 = x8.O((String) mapC.get(a(".msgseq")), 0);
            b4Var.f395295s = iO2;
            sb6.append(" msgSeq:" + iO2);
        }
        if (mapC.containsKey(a(".fromusername"))) {
            String str2 = (String) mapC.get(a(".fromusername"));
            b4Var.f395284e = j1.i(str2);
            sb6.append(" fromUsername:" + str2);
        }
        if (mapC.containsKey(a(".tousername"))) {
            String str3 = (String) mapC.get(a(".tousername"));
            b4Var.f395285f = j1.i(str3);
            sb6.append(" toUsername:" + str3);
        }
        if (mapC.containsKey(a(".msgtype"))) {
            int iO3 = x8.O((String) mapC.get(a(".msgtype")), 0);
            b4Var.f395286g = iO3;
            sb6.append(" msgType:" + iO3);
        }
        if (mapC.containsKey(a(".status"))) {
            int iO4 = x8.O((String) mapC.get(a(".status")), 0);
            b4Var.f395288i = iO4;
            sb6.append(" status:" + iO4);
        }
        if (mapC.containsKey(a(".content"))) {
            b4Var.f395287h = j1.i(ym5.k.g(str.substring(str.indexOf("<content>") + 9, str.indexOf("</content>"))));
            sb6.append(" msgContent:*");
        } else {
            sb6.append(" msgContent:null");
            b4Var.f395287h = null;
        }
        if (mapC.containsKey(a(".msgsource"))) {
            b4Var.f395292p = ym5.k.g(str.substring(str.indexOf("<msgsource>") + 11, str.indexOf("</msgsource>")));
            sb6.append(" msgSource:*");
        }
        if (mapC.containsKey(a(".pushcontent"))) {
            b4Var.f395293q = ym5.k.g(str.substring(str.indexOf("<pushcontent>") + 13, str.indexOf("</pushcontent>")));
            sb6.append(" pushContent:*");
        }
        if (mapC.containsKey(a(".imgstatus"))) {
            int iO5 = x8.O((String) mapC.get(a(".imgstatus")), 0);
            b4Var.f395289m = iO5;
            sb6.append(" ImgStatus:" + iO5);
        }
        if (mapC.containsKey(a(".imgbuf"))) {
            b4Var.f395290n = j1.h((String) mapC.get(a(".imgbuf")), true);
            sb6.append(" imgBuf:*");
        }
        if (mapC.containsKey(a(".createtime"))) {
            int iO6 = x8.O((String) mapC.get(a(".createtime")), 0);
            b4Var.f395291o = iO6;
            sb6.append(" createTime:" + iO6);
        }
        m2.j("FunctionMsg.FunctionMsgFetcher", "[mergeAddMsg] result:%s", sb6.toString());
        return b4Var;
    }

    public void d(int i16, int i17, String str, n1 n1Var) {
        zs2.a aVar;
        int i18;
        if (n1Var.getType() != 825) {
            return;
        }
        List list = this.f347733a;
        if (list == null) {
            m2.e("FunctionMsg.FunctionMsgFetcher", "[onSceneEnd] mFetchItemList is null.", null);
            return;
        }
        ys2.a aVar2 = (ys2.a) n1Var;
        z63 z63Var = aVar2.f439214f;
        l6 l6Var = (l6) aVar2.f439217i;
        m2.j("FunctionMsg.FunctionMsgFetcher", "[onSceneEnd] size:%s errCode:%s errMsg:%s functionMsgId:%s", Integer.valueOf(list.size()), Integer.valueOf(i17), str, l6Var.field_functionmsgid);
        HashMap map = sq4.c.f357983a;
        String cgiKey = l6Var.field_cgi;
        o.g(cgiKey, "cgiKey");
        HashMap map2 = sq4.c.f357985c;
        synchronized (map2) {
            aVar = (zs2.a) map2.get(cgiKey);
            if (aVar == null) {
                aVar = sq4.c.f357984b;
            }
        }
        aVar.a(i17);
        if (this.f347733a.contains(l6Var)) {
            if (i17 != 0 || ((i17 == 0 && z63Var == null) || ((z63Var != null && z63Var.f415758d == 2) || (z63Var != null && z63Var.f415758d == 1)))) {
                Object[] objArr = new Object[4];
                objArr[0] = l6Var.field_functionmsgid;
                objArr[1] = Long.valueOf(l6Var.field_preVersion);
                objArr[2] = Long.valueOf(l6Var.field_version);
                objArr[3] = Integer.valueOf(z63Var == null ? -1 : z63Var.f415758d);
                m2.j("FunctionMsg.FunctionMsgFetcher", "functionMsgId: %s, fetch failed, mark as fetch failed, preVersion: %s, version: %s op:%s", objArr);
                int i19 = l6Var.field_retryCount;
                if (i19 < l6Var.field_retryCountLimit) {
                    Object[] objArr2 = new Object[4];
                    objArr2[0] = Integer.valueOf(i19);
                    objArr2[1] = l6Var.field_functionmsgid;
                    objArr2[2] = Integer.valueOf(l6Var.field_retryinterval);
                    objArr2[3] = Boolean.valueOf(z63Var == null);
                    m2.j("FunctionMsg.FunctionMsgFetcher", "[handleFailureFetch] has retryCount:%s id:%s retryInterval:%s response is null?%s", objArr2);
                    if (z63Var != null) {
                        m2.j("FunctionMsg.FunctionMsgFetcher", "[handleFailureFetch] opCode:%s actionTime:%s", Integer.valueOf(z63Var.f415758d), Integer.valueOf(z63Var.f415762h));
                        int i26 = z63Var.f415758d;
                        if (i26 == 2) {
                            l6Var.field_actionTime = z63Var.f415762h;
                            l6Var.field_retryCount++;
                            l6Var.field_status = -1;
                        } else if (i26 == 1) {
                            l6Var.field_status = 3;
                            l6Var.field_retryCount = l6Var.field_retryCountLimit;
                        } else {
                            l6Var.field_status = 3;
                        }
                        String str2 = z63Var.f415761g;
                        if (!x8.K0(str2)) {
                            l6Var.field_custombuff = str2;
                        }
                    } else {
                        l6Var.field_status = -1;
                        l6Var.field_actionTime = (kc.a() / 1000) + l6Var.field_retryinterval;
                        l6Var.field_retryCount++;
                    }
                } else {
                    l6Var.field_status = 3;
                }
                b7 b7Var = b7.f183256d;
                b7Var.G0(l6Var.field_functionmsgid, l6Var);
                if (l6Var.field_status != 3) {
                    g0.INSTANCE.idkeyStat(l6Var.field_reportid, l6Var.field_failkey, 1L, false);
                    m2.j("FunctionMsg.FunctionMsgFetcher", "[handleFailureFetch] maybe has to retry fetch! delay:%sms retryCount:%s", Long.valueOf((l6Var.field_actionTime - (kc.a() / 1000)) * 1000), Integer.valueOf(l6Var.field_retryCount));
                } else {
                    b4 b4VarC = c(l6Var.field_addMsg, l6Var.field_defaultContent);
                    m2.j("FunctionMsg.FunctionMsgFetcher", "[handleFailFetch] addMsgDefault is null? %s", b4VarC);
                    if (b4VarC != null) {
                        l6Var.field_addMsg = b4VarC;
                    }
                    int i27 = b4VarC == null ? 3 : 2;
                    l6Var.field_status = i27;
                    if (3 == i27) {
                        l6Var.field_version = l6Var.field_preVersion;
                        g0.INSTANCE.idkeyStat(l6Var.field_reportid, l6Var.field_finalfailkey, 1L, false);
                    }
                    b7Var.G0(l6Var.field_functionmsgid, l6Var);
                }
            } else if (z63Var != null && i17 == 0 && ((i18 = z63Var.f415758d) == 3 || i18 == 0)) {
                m2.j("FunctionMsg.FunctionMsgFetcher", "functionMsgId: %s fetch success, response.version: %s, fetchItem.version: %s ActionTime:%s OpCode:%s", l6Var.field_functionmsgid, Long.valueOf(z63Var.f415759e), Long.valueOf(l6Var.field_version), Integer.valueOf(z63Var.f415762h), Integer.valueOf(z63Var.f415758d));
                l6Var.field_status = z63Var.f415758d == 3 ? -2 : 2;
                l6Var.field_businessInfo = z63Var.f415763i;
                l6Var.field_actionTime = z63Var.f415762h;
                b4 b4Var = z63Var.f415760f;
                if (b4Var != null) {
                    l6Var.field_addMsg = b4Var;
                }
                if (!z63Var.f415764m.isEmpty()) {
                    LinkedList linkedList = z63Var.f415764m;
                    d4 d4Var = new d4();
                    d4Var.f397053d.addAll(linkedList);
                    l6Var.field_addMsgs = d4Var;
                }
                b7.f183256d.G0(l6Var.field_functionmsgid, l6Var);
            }
            int i28 = l6Var.field_status;
            if ((i28 == 2 || i28 == -2) && this.f347733a.remove(l6Var)) {
                this.f347734b.a(l6Var);
                g0.INSTANCE.idkeyStat(l6Var.field_reportid, l6Var.field_successkey, 1L, false);
            } else if (this.f347733a.remove(l6Var)) {
                this.f347734b.b(l6Var);
            }
        }
    }
}
