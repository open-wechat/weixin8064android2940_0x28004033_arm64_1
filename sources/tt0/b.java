package tt0;

import android.content.SharedPreferences;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.r1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import cx.c;
import dx.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import mv0.f0;
import mv0.i0;
import mv0.j0;
import mv0.r0;
import nt0.n8;
import s.e;

/* loaded from: classes8.dex */
public class b implements u0 {

    /* renamed from: g */
    public static b f366917g;

    /* renamed from: d */
    public volatile boolean f366918d = false;

    /* renamed from: e */
    public final SharedPreferences f366919e = a3.d();

    /* renamed from: f */
    public final ArrayList f366920f = new ArrayList();

    public final void a() {
        m2.j("MicroMsg.TraceConfigUpdater", "summer release", null);
        this.f366918d = false;
        n8.e().s(e0.CTRL_INDEX, this);
        n8.e().s(160, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        z7 z7VarA;
        Class<n> cls;
        int i18;
        z7 z7Var;
        Map mapC;
        int type = n1Var.getType();
        m2.j("MicroMsg.TraceConfigUpdater", "summer onSceneEnd: errType:[%d], errCode:[%d], type:[%d]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(type));
        Throwable th6 = null;
        if (!(n1Var instanceof r1) || ((r1) n1Var).w() != 21) {
            m2.j("MicroMsg.TraceConfigUpdater", "summer onSceneEnd another scene and ret", null);
            return;
        }
        SharedPreferences sharedPreferences = this.f366919e;
        int i19 = 0;
        Class<n> cls2 = n.class;
        if (type == 159) {
            if (i16 != 0 || i17 != 0) {
                a();
                return;
            }
            ((c) ((n) n0.c(cls2))).getClass();
            i0[] i0VarArrO0 = r0.fa().O0(21);
            if (i0VarArrO0 == null || i0VarArrO0.length == 0) {
                m2.j("MicroMsg.TraceConfigUpdater", "summer doDownload error no pkg found.", null);
                a();
                return;
            }
            i0 i0Var = i0VarArrO0[0];
            m2.j("MicroMsg.TraceConfigUpdater", "summer doDownload pkg id:" + i0Var.f307243a + " version:" + i0Var.f307244b + " status:" + i0Var.f307248f + " type:" + i0Var.f307249g, null);
            if (5 == i0Var.f307248f) {
                n8.e().g(new f0(i0Var.f307243a, 21));
                return;
            }
            m2.j("MicroMsg.TraceConfigUpdater", "summer pkgInfo has downloaded and release", null);
            sharedPreferences.edit().putLong("trace_config_last_update_time", System.currentTimeMillis()).commit();
            a();
            return;
        }
        if (type == 160) {
            if (i16 == 0 && i17 == 0) {
                ((c) ((n) n0.c(cls2))).getClass();
                r0.fa().getClass();
                String strA = gs1.a.a();
                ((c) ((n) n0.c(cls2))).getClass();
                j0 j0VarFa = r0.fa();
                int i26 = ((f0) n1Var).f307225f;
                String strT0 = j0VarFa.t0(i26, 21);
                if (strA == null) {
                    z7VarA = null;
                } else {
                    try {
                        z7VarA = z7.a(strA);
                    } catch (IOException e16) {
                        e = e16;
                        cls = cls2;
                        i18 = 0;
                        m2.n("MicroMsg.TraceConfigUpdater", e, "", new Object[i18]);
                        ((c) ((n) n0.c(cls))).getClass();
                        i0 i0VarG0 = r0.fa().G0(i26, 21);
                        i0VarG0.f307248f = 2;
                        ((c) ((n) n0.c(cls))).getClass();
                        r0.fa().d1(i0VarG0);
                        a();
                    }
                }
                try {
                    if (z7VarA == null) {
                        z7Var = new z7(null, null, e8.k(strT0, false, false), null, null);
                    } else {
                        boolean zIsEmpty = strT0.isEmpty();
                        String strK = z7VarA.f199965f;
                        if (!zIsEmpty) {
                            strK = e8.k(strK + '/' + strT0, false, false);
                        }
                        z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                    mapC = da.c(w6.N(z7Var.toString()), "TraceConfig", null);
                } catch (IOException e17) {
                    e = e17;
                    i18 = i19;
                    cls = cls2;
                    m2.n("MicroMsg.TraceConfigUpdater", e, "", new Object[i18]);
                    ((c) ((n) n0.c(cls))).getClass();
                    i0 i0VarG02 = r0.fa().G0(i26, 21);
                    i0VarG02.f307248f = 2;
                    ((c) ((n) n0.c(cls))).getClass();
                    r0.fa().d1(i0VarG02);
                    a();
                }
                if (mapC != null) {
                    HashMap map = new HashMap();
                    int i27 = 0;
                    while (true) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(".TraceConfig.Item");
                        sb6.append(i27 == 0 ? "" : Integer.valueOf(i27));
                        String string = sb6.toString();
                        String str2 = (String) mapC.get(string + ".$key");
                        if (str2 == null) {
                            break;
                        }
                        i27++;
                        cls = cls2;
                        try {
                            long jU = x8.U((String) mapC.get(string), -1L);
                            if (jU >= 0) {
                                m2.j("MicroMsg.TraceConfigUpdater", "summer updateTraceConfig i: " + i27 + " key: " + str2 + "|value: " + jU, null);
                                map.put(str2, Long.valueOf(jU));
                            }
                            cls2 = cls;
                            th6 = null;
                            i19 = 0;
                        } catch (IOException e18) {
                            e = e18;
                            i18 = 0;
                            m2.n("MicroMsg.TraceConfigUpdater", e, "", new Object[i18]);
                            ((c) ((n) n0.c(cls))).getClass();
                            i0 i0VarG022 = r0.fa().G0(i26, 21);
                            i0VarG022.f307248f = 2;
                            ((c) ((n) n0.c(cls))).getClass();
                            r0.fa().d1(i0VarG022);
                            a();
                        }
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    for (Map.Entry entry : map.entrySet()) {
                        editorEdit.putLong((String) entry.getKey(), ((Long) entry.getValue()).longValue());
                    }
                    editorEdit.putLong("trace_config_last_update_time", System.currentTimeMillis()).commit();
                    map.size();
                    ArrayList arrayList = this.f366920f;
                    if (arrayList.size() > 0) {
                        e.a(arrayList.get(i19));
                        throw th6;
                    }
                    cls = cls2;
                    ((c) ((n) n0.c(cls))).getClass();
                    i0 i0VarG0222 = r0.fa().G0(i26, 21);
                    i0VarG0222.f307248f = 2;
                    ((c) ((n) n0.c(cls))).getClass();
                    r0.fa().d1(i0VarG0222);
                }
            }
            a();
        }
    }
}
