package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.r34;

/* loaded from: classes9.dex */
public class o5 {

    /* renamed from: i */
    public static o5 f178760i;

    /* renamed from: c */
    public String f178763c;

    /* renamed from: e */
    public long f178765e;

    /* renamed from: h */
    public long f178768h;

    /* renamed from: a */
    public boolean f178761a = false;

    /* renamed from: b */
    public boolean f178762b = false;

    /* renamed from: d */
    public final List f178764d = new LinkedList();

    /* renamed from: f */
    public int f178766f = 0;

    /* renamed from: g */
    public boolean f178767g = false;

    public static o5 c() {
        if (f178760i == null) {
            f178760i = new o5();
        }
        return f178760i;
    }

    public final void a(m mVar, r34 r34Var) {
        mVar.field_appName = r34Var.f408691i;
        mVar.field_appName_en = r34Var.f408687e;
        mVar.field_appName_tw = r34Var.f408688f;
        mVar.field_appName_hk = r34Var.f408700u;
        mVar.f250683y0 = r34Var.f408689g;
        mVar.f250665l1 = r34Var.f408690h;
        mVar.f250671p1 = r34Var.f408694o;
        mVar.field_serviceAppInfoFlag = r34Var.f408693n;
        mVar.field_serviceAppType = r34Var.f408692m;
        mVar.f250673q1 = r34Var.f408695p;
        mVar.A = true;
        mVar.field_serviceShowFlag = r34Var.f408696q;
    }

    public final void b(String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SuggestionAppListLogic", "get service app, offset = %d, lang = %s", Integer.valueOf(i16), str);
        t3 t3Var = new t3(i16, 20, str);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(t3Var);
    }

    public void d(Context context) {
        if (!rg0.j1.a() || context == null || this.f178762b) {
            return;
        }
        this.f178762b = true;
        if (System.currentTimeMillis() - this.f178768h < 43200000) {
            this.f178762b = false;
            return;
        }
        rg0.j1.i();
        this.f178768h = rg0.j1.u().d().s(352276, 0L);
        if (System.currentTimeMillis() - this.f178768h < 43200000) {
            this.f178762b = false;
            return;
        }
        if (this.f178763c == null) {
            this.f178763c = com.tencent.mm.sdk.platformtools.k2.n(context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), context);
        }
        b(this.f178763c, this.f178766f);
    }

    public void e(Context context) {
        if (!rg0.j1.a() || context == null || this.f178762b) {
            return;
        }
        this.f178762b = true;
        if (this.f178763c == null) {
            this.f178763c = com.tencent.mm.sdk.platformtools.k2.n(context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), context);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SuggestionAppListLogic", "getServiceAppListImmediately", null);
        b(this.f178763c, this.f178766f);
    }

    public final void f(z zVar, List list) {
        boolean z16;
        if (zVar == null || list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        if (rd3.e.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getAllServices, getISubCorePluginBase() == null", null);
        } else {
            ((cs.a) rd3.e.a()).getClass();
            z zVarSa = qd3.p.sa();
            zVarSa.getClass();
            StringBuilder sb6 = new StringBuilder(256);
            sb6.append("select * from AppInfo where serviceAppType > 0");
            Cursor cursorRawQuery = zVarSa.rawQuery(sb6.toString(), new String[0]);
            if (cursorRawQuery == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "getAllServices : cursor is null", null);
            } else {
                cursorRawQuery.getCount();
                cursor = cursorRawQuery;
            }
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    m mVar = new m();
                    mVar.convertFrom(cursor);
                    if (!x8.K0(mVar.field_openId)) {
                        arrayList.add(mVar);
                    }
                }
                cursor.close();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SuggestionAppListLogic", "oldList %d", Integer.valueOf(arrayList.size()));
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m mVar2 = (m) it.next();
                if (mVar2.field_appId != null) {
                    Iterator it5 = list.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z16 = false;
                            break;
                        }
                        if (mVar2.field_appId.equals((String) it5.next())) {
                            z16 = true;
                            break;
                        }
                    }
                    if (!z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SuggestionAppListLogic", "delete old service : %s, %s", mVar2.field_appId, Boolean.valueOf(zVar.delete(mVar2, new String[0])));
                    }
                }
            }
        }
    }
}
