package ce3;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ia0.f1;
import iw1.d0;
import iw1.e0;
import ja0.k0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import nt0.x1;
import p53.t1;
import p53.u1;
import rd5.t0;
import rg0.j1;
import wq4.st4;
import wq4.tt4;

@cv4.b
/* loaded from: classes7.dex */
public class r extends w implements de3.n {

    /* renamed from: d, reason: collision with root package name */
    public final Map f23262d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public o f23263e = null;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f23264f = null;

    public void aa(long j16, st4 st4Var) {
        requireAccountInitialized();
        synchronized (this.f23264f) {
            tt4 tt4Var = new tt4();
            tt4Var.f411047d = j16;
            tt4Var.f411048e = st4Var;
            this.f23264f.addFirst(tt4Var);
        }
        ((t0) t0.f344539d).h(new q(this), "sync_pat_recv_record_thread");
    }

    public final o da() {
        if (this.f23263e == null) {
            synchronized (this) {
                if (this.f23263e == null) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(j1.u().h() + "patmsg/");
                    sb6.append("pat_recv_record");
                    this.f23263e = new o(sb6.toString());
                }
            }
        }
        return this.f23263e;
    }

    public tt4 fa(long j16) {
        requireAccountInitialized();
        synchronized (this.f23264f) {
            Iterator it = this.f23264f.iterator();
            while (it.hasNext()) {
                tt4 tt4Var = (tt4) it.next();
                st4 st4Var = tt4Var.f411048e;
                if (st4Var != null && st4Var.f410158i == j16) {
                    return tt4Var;
                }
            }
            return null;
        }
    }

    public boolean ga() {
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("DisableSendPat", 1);
        m2.j("MicroMsg.PluginPatMsg", "disable sendPat %d", Integer.valueOf(iB));
        String str = z.f182616a;
        return iB == 0;
    }

    public boolean ma() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_revoke_pat_msg_enable, 1) == 1;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        da();
        LinkedList linkedListB = this.f23263e.b();
        this.f23264f = linkedListB;
        if (linkedListB == null) {
            this.f23264f = new LinkedList();
        }
    }

    public de3.p sa(st4 st4Var, String str) {
        String str2;
        if (st4Var == null) {
            return new de3.p();
        }
        String str3 = st4Var.f410153d;
        String str4 = st4Var.f410154e;
        String str5 = st4Var.f410155f;
        HashMap map = (HashMap) this.f23262d;
        de3.p pVar = (de3.p) map.get(str5);
        if (pVar != null) {
            m2.j("MicroMsg.PluginPatMsg", "find %s (%s) in cache", str5, pVar);
            return pVar;
        }
        de3.p pVar2 = new de3.p();
        m2.j("MicroMsg.PluginPatMsg", "parseDisplayTemplate realtime templateStr:%s ", str5);
        boolean z16 = (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SendPatUserShowBitVal", 2) & 2) != 0;
        Matcher matcher = u1.f324466a.matcher(str5);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            try {
                String strGroup = matcher.group(0);
                String strSubstring = strGroup.substring(2, strGroup.length() - 1);
                m2.j("MicroMsg.SysMsgTemplateHelper", "parse template, group:%s,value:%s", strGroup, strSubstring);
                arrayList.add(new t1(strGroup, strSubstring));
            } catch (Exception e16) {
                m2.n("MicroMsg.SysMsgTemplateHelper", e16, "parseParams error!", new Object[0]);
            }
        }
        Iterator it = arrayList.iterator();
        String strReplace = str5;
        while (it.hasNext()) {
            t1 t1Var = (t1) it.next();
            if (!TextUtils.isEmpty(t1Var.f324463b)) {
                String str6 = t1Var.f324463b;
                boolean zEndsWith = str6.endsWith("@textstatusicon");
                String str7 = t1Var.f324462a;
                if (!zEndsWith) {
                    String strD = x1.d(str6, str);
                    int iIndexOf = strReplace.indexOf(str7);
                    ((ArrayList) pVar2.f210591b).add(Pair.create(Integer.valueOf(iIndexOf), Integer.valueOf(iIndexOf + strD.length())));
                    ((ArrayList) pVar2.f210592c).add(str6);
                    strReplace = strReplace.replace(str7, strD);
                } else if (z16) {
                    String strReplace2 = str6.replace("@textstatusicon", "");
                    boolean zEquals = TextUtils.equals(strReplace2, "fromusername");
                    List list = pVar2.f210593d;
                    if (zEquals) {
                        boolean zBa = ((f1) ((k0) n0.c(k0.class))).Ba(str3);
                        str2 = zBa ? "\u200b" : "";
                        int iIndexOf2 = strReplace.indexOf(str7);
                        if (zBa) {
                            ((LinkedList) list).add(new de3.o(iIndexOf2, str2.length() + iIndexOf2, str3));
                        }
                        strReplace = strReplace.replace(str7, str2);
                    } else if (TextUtils.equals(strReplace2, "pattedusername")) {
                        boolean zBa2 = ((f1) ((k0) n0.c(k0.class))).Ba(str4);
                        str2 = zBa2 ? "\u200b" : "";
                        int iIndexOf3 = strReplace.indexOf(str7);
                        if (zBa2) {
                            ((LinkedList) list).add(new de3.o(iIndexOf3, str2.length() + iIndexOf3, str4));
                        }
                        strReplace = strReplace.replace(str7, str2);
                    } else {
                        strReplace = strReplace.replace(str7, "");
                    }
                }
            }
        }
        pVar2.f210590a = strReplace;
        map.put(str5, pVar2);
        return pVar2;
    }
}
