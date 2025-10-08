package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import wq4.df3;

/* loaded from: classes9.dex */
public class f implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f178655d = new HashMap();

    public f() {
        rg0.j1.n().f345592b.a(452, this);
    }

    public void a(int i16, f3 f3Var) {
        com.tencent.mm.sdk.platformtools.x3.h(new h(this, i16, f3Var));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(final int i16, final int i17, final String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof q3)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppCenterNetSceneService", "onSceneEnd, the scene is not a instance of NetSceneAppCenter", null);
            return;
        }
        final q3 q3Var = (q3) n1Var;
        Set set = (Set) ((HashMap) this.f178655d).get(Integer.valueOf(q3Var.f178823f));
        if (set != null && set.size() > 0) {
            HashSet hashSet = new HashSet();
            hashSet.addAll(set);
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                f3 f3Var = (f3) it.next();
                if (f3Var != null && set.contains(f3Var)) {
                    f3Var.a(i16, i17, str, q3Var.f178824g);
                }
            }
        }
        zq.g.c(k3.class, Integer.valueOf(q3Var.f178823f), new zq.o(i16, i17, str, q3Var) { // from class: com.tencent.mm.pluginsdk.model.app.f$$a

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f178656a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f178657b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ q3 f178658c;

            {
                this.f178658c = q3Var;
            }

            @Override // zq.o
            public final boolean a(zq.n nVar) {
                boolean z16;
                p3 p3Var = this.f178658c.f178824g;
                ((es.t) ((k3) nVar)).getClass();
                o5 o5VarC = o5.c();
                o5VarC.getClass();
                if (rg0.j1.a()) {
                    o5VarC.f178761a = false;
                    Cursor cursor = null;
                    if (p3Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SuggestionAppListLogic", "scene == null", null);
                    } else if (this.f178656a == 0 && this.f178657b == 0 && p3Var.b() == 4) {
                        u3 u3Var = (u3) p3Var;
                        int i18 = ((df3) u3Var.f178777d.f66621b.f66604a).f397338d;
                        LinkedList linkedList = u3Var.f178862e;
                        if (linkedList == null || linkedList.size() <= 0) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SuggestionAppListLogic", "empty suggestAppList", null);
                        } else if (com.tencent.mm.sdk.platformtools.a3.f181960a == null || rd3.e.a() == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SuggestionAppListLogic", "wrong environment", null);
                        } else {
                            LinkedList linkedList2 = new LinkedList();
                            Iterator it5 = linkedList.iterator();
                            while (it5.hasNext()) {
                                m mVar = (m) it5.next();
                                String str2 = mVar.field_appName;
                                linkedList2.add(mVar.field_appId);
                            }
                            ((cs.a) rd3.e.a()).getClass();
                            qd3.p.ma().c(linkedList2);
                            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            ArrayList arrayList = new ArrayList();
                            if (rd3.e.a() == null) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getISubCorePluginBase() == null", null);
                            } else {
                                ((cs.a) rd3.e.a()).getClass();
                                z zVarSa = qd3.p.sa();
                                zVarSa.getClass();
                                Cursor cursorRawQuery = zVarSa.rawQuery("select * from AppInfo where status = 5 order by modifyTime asc", new String[0]);
                                if (cursorRawQuery == null) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "getAppByStatus : cursor is null", null);
                                } else {
                                    cursor = cursorRawQuery;
                                }
                                if (cursor != null) {
                                    while (cursor.moveToNext()) {
                                        m mVar2 = new m();
                                        mVar2.convertFrom(cursor);
                                        if (mVar2.field_status == 1) {
                                            if (!w.q(context, mVar2.field_appId)) {
                                                mVar2.field_status = 4;
                                                ((cs.a) rd3.e.a()).getClass();
                                                qd3.p.sa().update(mVar2, new String[0]);
                                            } else if (!x8.K0(mVar2.field_signature)) {
                                                arrayList.add(mVar2);
                                            }
                                        } else if (mVar2.field_signature != null) {
                                            arrayList.add(mVar2);
                                        }
                                    }
                                    cursor.close();
                                }
                            }
                            if (arrayList.size() > 0) {
                                ((cs.a) rd3.e.a()).getClass();
                                z zVarSa2 = qd3.p.sa();
                                Iterator it6 = arrayList.iterator();
                                while (it6.hasNext()) {
                                    m mVar3 = (m) it6.next();
                                    if (mVar3.field_appId != null) {
                                        Iterator it7 = linkedList.iterator();
                                        while (true) {
                                            if (!it7.hasNext()) {
                                                z16 = false;
                                                break;
                                            }
                                            String str3 = ((m) it7.next()).field_appId;
                                            if (str3 != null && mVar3.field_appId.equals(str3)) {
                                                z16 = true;
                                                break;
                                            }
                                        }
                                        if (!z16) {
                                            if (w.p(com.tencent.mm.sdk.platformtools.a3.f181960a, mVar3)) {
                                                mVar3.field_status = 1;
                                            } else {
                                                mVar3.field_status = 4;
                                            }
                                            zVarSa2.update(mVar3, new String[0]);
                                        }
                                    }
                                }
                            }
                            rg0.j1.i();
                            rg0.j1.u().d().A(352275, System.currentTimeMillis());
                            o5VarC.f178765e = System.currentTimeMillis();
                        }
                    }
                }
                return false;
            }
        });
    }
}
