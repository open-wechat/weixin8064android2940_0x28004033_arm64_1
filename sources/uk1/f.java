package uk1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.v1;
import com.tencent.mm.sdk.platformtools.b4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.d0;
import ph5.n0;
import wk5.i0;
import wk5.t;
import wq4.l96;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final f f373576d = new f();

    @Override // java.lang.Runnable
    public final void run() {
        String strI = l.i();
        m2.j("MicroMsg.Preload.TmplInfoManager", "cleanInvalidTmpl saveDir:%s", strI);
        r6 r6VarL = v1.l(strI);
        if (!r6VarL.m()) {
            m2.s("MicroMsg.Preload.TmplInfoManager", "fileDir:%s is not exist, err", strI);
            return;
        }
        if (!r6VarL.w()) {
            m2.s("MicroMsg.Preload.TmplInfoManager", "fileDir:%s is not dir, err", strI);
            return;
        }
        r6[] r6VarArrE = r6VarL.E();
        String str = null;
        if (r6VarArrE != null) {
            if (!(r6VarArrE.length == 0)) {
                String str2 = z.f182616a;
                ArrayList arrayList = new ArrayList();
                l lVar = l.f373586a;
                Integer[] numArr = (Integer[]) ((n) l.f373589d).getValue();
                int length = numArr.length;
                int i16 = 0;
                while (i16 < length) {
                    int iIntValue = numArr[i16].intValue();
                    l96 l96VarJ = l.j(lVar, iIntValue, str, 2, str);
                    Set stringSet = v1.g().getStringSet(v1.f(l.f(iIntValue)), new HashSet());
                    o.d(stringSet);
                    List<String> listQ0 = n0.Q0(stringSet);
                    ArrayList arrayList2 = new ArrayList(d0.q(listQ0, 10));
                    for (String str3 : listQ0) {
                        l96 l96Var = new l96();
                        o.d(str3);
                        lVar.l(l96Var, iIntValue, str3);
                        String str4 = z.f182616a;
                        arrayList2.add(l96Var);
                    }
                    for (l96 l96Var2 : n0.I0(n0.D0(arrayList2, new g()), ((Number) ((n) l.f373593h).getValue()).intValue())) {
                        if (v1.j(l96Var2)) {
                            arrayList.add(v1.a(l96Var2));
                        }
                        if (l96VarJ.f403873e != l96Var2.f403873e) {
                            String strA = v1.a(l96Var2);
                            r6 r6VarL2 = v1.l(strA);
                            if (r6VarL2.w()) {
                                r6[] r6VarArrE2 = r6VarL2.E();
                                if (r6VarArrE2 != null) {
                                    for (r6 r6Var : r6VarArrE2) {
                                        String strO = r6Var.o();
                                        o.f(strO, "getAbsolutePath(...)");
                                        if (!((t) ((n) l.f373594i).getValue()).d(strO)) {
                                            String strO2 = r6Var.o();
                                            o.f(strO2, "getAbsolutePath(...)");
                                            if (i0.l(strO2, ".js.utf16", false)) {
                                            }
                                        }
                                        r6Var.l();
                                        r6Var.t();
                                    }
                                }
                            } else {
                                m2.s("MicroMsg.Preload.TmplInfoManager", "deleteInvalidCacheFile fileDir:%s is not dir, err", strA);
                            }
                        }
                    }
                    i16++;
                    str = null;
                }
                String str5 = z.f182616a;
                ArrayList arrayList3 = new ArrayList();
                for (r6 r6Var2 : r6VarArrE) {
                    if (b4.b(r6Var2.y(), 604800000L)) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(r6Var2.o());
                        sb6.append(r6Var2.w() ? "/" : "");
                        if (!arrayList.contains(sb6.toString())) {
                            arrayList3.add(r6Var2.o());
                        }
                    }
                    String str6 = z.f182616a;
                }
                if (1 >= m2.g()) {
                    arrayList.size();
                }
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    String str7 = (String) it.next();
                    o.d(str7);
                    if (v1.l(str7).w()) {
                        w6.g(str7, true);
                    } else {
                        w6.h(str7);
                    }
                }
                return;
            }
        }
        m2.s("MicroMsg.Preload.TmplInfoManager", "files is null", null);
    }
}
