package a63;

import com.tencent.mm.autogen.mmdata.rpt.OpenIMSucceedContactLogStruct;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.component.a6;
import com.tencent.mm.ui.chatting.component.d6;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import p53.h1;
import p53.i1;

/* loaded from: classes.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f1436d;

    /* renamed from: e */
    public final /* synthetic */ Map f1437e;

    /* renamed from: f */
    public final /* synthetic */ p0 f1438f;

    /* renamed from: g */
    public final /* synthetic */ e f1439g;

    public h(e eVar, String str, Map map, p0 p0Var) {
        this.f1439g = eVar;
        this.f1436d = str;
        this.f1437e = map;
        this.f1438f = p0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        final String str = this.f1436d;
        final Map map = this.f1437e;
        final p0 p0Var = this.f1438f;
        e eVar = this.f1439g;
        eVar.getClass();
        int i16 = 0;
        while (true) {
            try {
                StringBuilder sb6 = new StringBuilder();
                sb6.append("");
                sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                String str2 = (String) map.get((".sysmsg.sysmsgtemplate.content_template" + sb6.toString()) + ".$type");
                if (x8.K0(str2)) {
                    return;
                }
                HashSet hashSet = (HashSet) ((HashMap) eVar.f1420f).get(str2);
                if (hashSet != null) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        a6 a6Var = (a6) ((i1) it.next());
                        a6Var.getClass();
                        OpenIMSucceedContactLogStruct openIMSucceedContactLogStruct = new OpenIMSucceedContactLogStruct();
                        d6 d6Var = a6Var.f186974a;
                        openIMSucceedContactLogStruct.p(d6Var.f186947d.f315269q);
                        openIMSucceedContactLogStruct.q(d6Var.f186947d.v());
                        openIMSucceedContactLogStruct.f56878f = 1L;
                        openIMSucceedContactLogStruct.f56879g = 1L;
                        openIMSucceedContactLogStruct.f56883k = 1L;
                        openIMSucceedContactLogStruct.k();
                    }
                }
                zq.g.c(h1.class, str2, new zq.o() { // from class: a63.e$$a
                    @Override // zq.o
                    public final boolean a(zq.n nVar) {
                        ((h1) nVar).I9(str, map, p0Var);
                        return false;
                    }
                });
                i16++;
            } catch (Exception e16) {
                m2.n("MicroMsg.SysMsgTemplateImp", e16, "", new Object[0]);
                return;
            }
        }
    }
}
