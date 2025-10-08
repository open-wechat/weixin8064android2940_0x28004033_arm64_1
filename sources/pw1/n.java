package pw1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.ke0;
import wq4.le0;
import wq4.me0;

@cv4.b
/* loaded from: classes8.dex */
public class n extends bv4.w {

    /* renamed from: d */
    public Map f331242d;

    /* renamed from: e */
    public Map f331243e;

    /* renamed from: f */
    public Map f331244f;

    /* renamed from: g */
    public q3 f331245g;

    /* renamed from: h */
    public c f331246h;

    /* renamed from: i */
    public final y f331247i = new d(this);

    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void aa(pw1.n r8) {
        /*
            java.lang.String r0 = "EdgeComputingConfigService"
            java.util.Map r8 = r8.f331242d
            r1 = 0
            if (r8 == 0) goto L9d
            java.util.HashMap r8 = (java.util.HashMap) r8
            int r2 = r8.size()
            if (r2 > 0) goto L11
            goto L9d
        L11:
            wq4.ke0 r2 = new wq4.ke0
            r2.<init>()
            java.util.Collection r8 = r8.values()
            java.util.Iterator r8 = r8.iterator()
        L1e:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L9e
            java.lang.Object r3 = r8.next()
            ww1.b r3 = (ww1.b) r3
            java.lang.String r4 = r3.f417760a
            boolean r4 = ym5.l.e(r4)
            if (r4 == 0) goto L33
            goto L1e
        L33:
            wq4.je0 r4 = new wq4.je0
            r4.<init>()
            java.lang.String r5 = r3.f417760a
            r4.f402295d = r5
            int r5 = r3.f417761b
            r4.f402296e = r5
            int r5 = r3.f417762c
            r4.f402297f = r5
            int r5 = r3.f417763d
            r4.f402298g = r5
            int r5 = r3.f417765f
            r4.f402300i = r5
            int r5 = r3.f417769j
            r4.f402307s = r5
            int r5 = r3.f417766g
            r4.f402305q = r5
            int r5 = r3.f417767h
            r4.f402304p = r5
            int r5 = r3.f417768i
            r4.f402301m = r5
            java.lang.String r5 = r3.f417770k
            r4.f402302n = r5
            java.lang.String r5 = r3.f417771l
            r4.f402308t = r5
            java.lang.String r5 = r3.f417773n
            r4.f402306r = r5
            java.lang.String r5 = r3.f417772m
            r4.f402303o = r5
            java.util.List r3 = r3.f417764e
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.Iterator r3 = r3.iterator()
        L74:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L97
            java.lang.Object r5 = r3.next()
            ww1.a r5 = (ww1.a) r5
            wq4.ee0 r6 = new wq4.ee0
            r6.<init>()
            int r7 = r5.f417757a
            r6.f398117d = r7
            java.lang.String r7 = r5.f417759c
            r6.f398119f = r7
            int r5 = r5.f417758b
            r6.f398118e = r5
            java.util.LinkedList r5 = r4.f402299h
            r5.add(r6)
            goto L74
        L97:
            java.util.LinkedList r3 = r2.f403071d
            r3.add(r4)
            goto L1e
        L9d:
            r2 = r1
        L9e:
            if (r2 == 0) goto Ldb
            com.tencent.mm.sdk.platformtools.r4 r8 = kw1.i.d()
            if (r8 == 0) goto Ldb
            java.lang.String r3 = "mmkv_key_script_config_container"
            byte[] r2 = r2.toByteArray()     // Catch: java.io.IOException -> Lc5
            boolean r8 = r8.D(r3, r2)     // Catch: java.io.IOException -> Lc5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> Lc5
            r2.<init>()     // Catch: java.io.IOException -> Lc5
            java.lang.String r3 = "[EdgeComputingConfigService] mSessionPageConfigChangeEvent encode mmkvEncode : "
            r2.append(r3)     // Catch: java.io.IOException -> Lc5
            r2.append(r8)     // Catch: java.io.IOException -> Lc5
            java.lang.String r8 = r2.toString()     // Catch: java.io.IOException -> Lc5
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r1)     // Catch: java.io.IOException -> Lc5
            goto Ldb
        Lc5:
            r8 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[EdgeComputingConfigService] mSessionPageConfigChangeEvent encode throw IOException : "
            r2.<init>(r3)
            java.lang.String r8 = r8.getMessage()
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r8, r1)
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pw1.n.aa(pw1.n):void");
    }

    public static n da() {
        return (n) n0.c(n.class);
    }

    public List fa() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f331242d) {
            Iterator it = this.f331242d.values().iterator();
            while (it.hasNext()) {
                arrayList.add((ww1.b) it.next());
            }
        }
        Collections.sort(arrayList, new f(this));
        return arrayList;
    }

    public final void ga() {
        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] initConfig, uin : " + qy1.d.g().m(), null);
        r4 r4VarD = kw1.i.d();
        if (r4VarD == null) {
            return;
        }
        byte[] bArrJ = r4VarD.j("mmkv_key_script_config_container");
        if (bArrJ != null && bArrJ.length > 0) {
            ke0 ke0Var = new ke0();
            try {
                ke0Var.parseFrom(bArrJ);
                Map mapB = vw1.c.b(ke0Var);
                if (mapB != null) {
                    Iterator it = ((HashMap) mapB).values().iterator();
                    while (it.hasNext()) {
                        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] initConfig, scriptConfigModel configID : " + ((ww1.b) it.next()).f417760a, null);
                    }
                    this.f331242d = mapB;
                }
            } catch (Exception e16) {
                m2.e("EdgeComputingConfigService", "[EdgeComputingConfigService] initConfig parse script config throw Exception : " + e16.getMessage(), null);
            }
        }
        byte[] bArrJ2 = r4VarD.j("mmkv_key_sql_config_container");
        if (bArrJ2 == null || bArrJ2.length <= 0) {
            return;
        }
        me0 me0Var = new me0();
        try {
            me0Var.parseFrom(bArrJ2);
            Map mapC = vw1.c.c(me0Var);
            if (mapC != null) {
                Iterator it5 = ((HashMap) mapC).values().iterator();
                while (it5.hasNext()) {
                    m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] initConfig, sqlConfigModel configID : " + ((ww1.c) it5.next()).f417774a, null);
                }
                this.f331243e = mapC;
            }
        } catch (Exception e17) {
            m2.e("EdgeComputingConfigService", "[EdgeComputingConfigService] initConfig parse sql config throw Exception : " + e17.getMessage(), null);
        }
    }

    public final void ma() {
        int i16;
        HashMap map = new HashMap();
        for (ww1.b bVar : this.f331242d.values()) {
            if (bVar.f417761b == 1 && (i16 = bVar.f417762c) > 0) {
                List arrayList = (List) map.get(String.valueOf(i16));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(String.valueOf(bVar.f417762c), arrayList);
                }
                arrayList.add(bVar);
            }
        }
        this.f331244f = map;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] onAccountInitialized, uin : " + qy1.d.g().m(), null);
        this.f331242d = new HashMap();
        this.f331243e = new HashMap();
        this.f331244f = new HashMap();
        ga();
        ma();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] onAccountR\u00e5elease, uin : " + qy1.d.g().m(), null);
        this.f331242d = new HashMap();
        this.f331243e = new HashMap();
        this.f331244f = new HashMap();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        this.f331242d = new HashMap();
        this.f331243e = new HashMap();
        this.f331244f = new HashMap();
        this.f331245g = new q3("EdgeComputingConfigService#mParseConfigHandler");
        this.f331246h = new c();
        ga();
        ma();
    }

    public final void sa() {
        me0 me0Var;
        r4 r4VarD;
        Map map = this.f331243e;
        if (map == null || map.size() <= 0) {
            me0Var = null;
        } else {
            me0Var = new me0();
            for (ww1.c cVar : map.values()) {
                if (!ym5.l.e(cVar.f417774a)) {
                    le0 le0Var = new le0();
                    le0Var.f403991d = cVar.f417774a;
                    le0Var.f403992e = cVar.f417775b;
                    le0Var.f403993f = cVar.f417776c;
                    le0Var.f403998n = cVar.f417777d;
                    le0Var.f403996i = cVar.f417781h;
                    le0Var.f403994g = cVar.f417778e;
                    le0Var.f403997m = cVar.f417779f;
                    le0Var.f403995h = cVar.f417780g;
                    me0Var.f404862d.add(le0Var);
                }
            }
        }
        if (me0Var == null || (r4VarD = kw1.i.d()) == null) {
            return;
        }
        try {
            m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] mSessionEdgeSqlChangeEvent encode mmkvEncode : " + r4VarD.D("mmkv_key_sql_config_container", me0Var.toByteArray()), null);
        } catch (IOException e16) {
            m2.e("EdgeComputingConfigService", "[EdgeComputingConfigService] mSessionEdgeSqlChangeEvent encode throw IOException : " + e16.getMessage(), null);
        }
    }
}
