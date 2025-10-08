package uk1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.s1;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.v1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;
import wk5.n0;
import wq4.l96;
import wq4.uz;
import wq4.wz;

/* loaded from: classes6.dex */
public final class e implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedList f373574a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f373575b;

    public e(LinkedList linkedList, int i16) {
        this.f373574a = linkedList;
        this.f373575b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        boolean z16;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.Preload.TmplInfoManager", "callback, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b), fVar2.f66522c);
        Iterator it = this.f373574a.iterator();
        while (it.hasNext()) {
            l.f373592g.remove(Integer.valueOf(((uz) it.next()).f412107d));
        }
        if (fVar2.f66520a == 0 && fVar2.f66521b == 0 && (fVar = fVar2.f66523d) != null) {
            if (((wz) fVar).f413855i > 0) {
                v1.g().putLong("_check_time_colddown", r2 * 1000);
            }
            int i16 = ((wz) fVar2.f66523d).f413856m;
            v1.g().putBoolean("_android_fst_tmpl_fix", i16 == 1);
            m2.j("MicroMsg.Preload.TmplInfoManager", "saveAndroidFastTmplFix value = " + i16, null);
            LinkedList linkedList = ((wz) fVar2.f66523d).f413854h;
            if (linkedList == null || linkedList.isEmpty()) {
                m2.s("MicroMsg.Preload.TmplInfoManager", "cgi back tmplInfoList is empty, return", null);
            } else {
                Iterator it5 = ((wz) fVar2.f66523d).f413854h.iterator();
                while (it5.hasNext()) {
                    l96 l96Var = (l96) it5.next();
                    if (l96Var != null) {
                        int i17 = this.f373575b;
                        synchronized (l.class) {
                            if (!v1.j(l96Var)) {
                                m2.e("MicroMsg.Preload.TmplInfoManager", "isTmplInfoExist() tmplInfo is invalid, return false", null);
                            } else if (l.f(l96Var.f403872d).f403873e == l96Var.f403873e) {
                                if (v1.i(v1.a(l96Var))) {
                                    z16 = true;
                                } else {
                                    m2.s("MicroMsg.Preload.TmplInfoManager", "[isTmplInfoExist]file isn't exist, may be delete", null);
                                }
                            }
                            z16 = false;
                        }
                        if (z16) {
                            s1.a("MicroMsg.Preload.TmplInfoManager", l96Var.f403880o + " exist, only see for debug");
                        } else {
                            int i18 = l96Var.f403872d;
                            l lVar = l.f373586a;
                            j jVar = new j(i18);
                            String str = l96Var.f403874f;
                            if (str == null || n0.K(str)) {
                                m2.j("MicroMsg.Preload.TmplInfoManager", "[addDownloadTask] TmplInfo is null, return", null);
                            } else {
                                m2.j("MicroMsg.Preload.TmplInfoManager", "start download:" + lVar.d(l96Var), null);
                                kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new h(l96Var, i17, jVar, null), 2, null);
                            }
                        }
                        String strE = v1.e(l96Var);
                        String str2 = l96Var.f403880o;
                        v1.g().putString("_tmpl_info_latest_responsed_-" + l96Var.f403872d, str2);
                        v1.g().R(v1.c(l96Var));
                        v1.g().R(v1.d(l96Var));
                        v1.g().D(strE, l96Var.toByteArray());
                        String strF = v1.f(l96Var);
                        r4 r4VarG = v1.g();
                        Set stringSet = v1.g().getStringSet(strF, null);
                        if (stringSet == null) {
                            stringSet = new HashSet();
                        }
                        stringSet.add(l96Var.f403880o);
                        r4VarG.putStringSet(strF, stringSet);
                    }
                }
                tj4.a.a(1);
            }
        } else {
            tj4.a.a(2);
        }
        return null;
    }
}
