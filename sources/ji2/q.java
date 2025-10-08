package ji2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import ht4.f0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import ph5.b0;
import ph5.c0;
import ph5.d0;
import ph5.h0;
import ph5.n0;
import wq4.xc2;

/* loaded from: classes2.dex */
public final class q {

    /* renamed from: h */
    public static final m f280231h = new m(null);

    /* renamed from: i */
    public static final oh5.g f280232i = oh5.h.a(l.f280227d);

    /* renamed from: b */
    public boolean f280234b;

    /* renamed from: a */
    public final List f280233a = Collections.synchronizedList(new LinkedList());

    /* renamed from: c */
    public final List f280235c = c0.i(1, 2);

    /* renamed from: d */
    public final List f280236d = c0.i(2, 1);

    /* renamed from: e */
    public final List f280237e = c0.i(1, 2);

    /* renamed from: f */
    public final List f280238f = b0.c(1);

    /* renamed from: g */
    public final oh5.g f280239g = oh5.h.a(new p(this));

    public static final int a(q qVar, List list) {
        qVar.getClass();
        Iterator it = list.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Number) it.next()).intValue();
        }
        return iIntValue;
    }

    public final void b() {
        List list = this.f280233a;
        try {
            if (this.f280234b) {
                return;
            }
            list.clear();
            Iterator it = e().iterator();
            while (it.hasNext()) {
                w wVarD = d((x) it.next());
                xc2 xc2Var = wVarD.f280247a;
                if ((kc.c() / 1000) - xc2Var.getLong(4) > 2592000) {
                    f(xc2Var.getLong(0));
                } else {
                    list.add(wVarD);
                }
            }
            m2.j("Finder.NpsSurveyConfMgr", "checkLoadFromDb load config from db, size = " + list.size(), null);
            this.f280234b = true;
        } catch (Exception e16) {
            m2.e("Finder.NpsSurveyConfMgr", "checkLoadFromDb failed, message = " + e16.getMessage(), null);
        }
    }

    public final void c(xc2 config, boolean z16, long j16) {
        Object next;
        boolean zAdd;
        kotlin.jvm.internal.o.g(config, "config");
        w wVar = new w(config, z16, j16);
        xc2 xc2Var = wVar.f280247a;
        g(xc2Var.getLong(0));
        b();
        List list = this.f280233a;
        int size = list.size();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((w) next).f280247a.getLong(4) > xc2Var.getLong(4)) {
                    break;
                }
            }
        }
        w wVar2 = (w) next;
        if (wVar2 != null) {
            size = list.indexOf(wVar2);
        }
        if (size < 0 || size > list.size()) {
            zAdd = list.add(wVar);
        } else {
            list.add(size, wVar);
            zAdd = true;
        }
        x xVar = new x();
        xVar.field_taskId = xc2Var.getLong(0);
        xVar.field_conditions = xc2Var.getInteger(1);
        LinkedList list2 = xc2Var.getList(2);
        kotlin.jvm.internal.o.f(list2, "getFeed_pos(...)");
        xVar.field_feedPos = n0.e0(list2, ",", null, null, 0, null, n.f280228d, 30, null);
        xVar.field_deliverScenes = xc2Var.getInteger(3);
        xVar.field_startTime = xc2Var.getLong(4);
        xVar.field_expireTime = xc2Var.getLong(5);
        xVar.field_excludeDays = xc2Var.getInteger(6);
        xVar.field_isPreview = xc2Var.getBoolean(7);
        xVar.field_delayAppearTime = xc2Var.getFloat(8);
        xVar.field_autoDisappearTime = xc2Var.getFloat(9);
        xVar.field_feedMediaTypes = xc2Var.getLong(10);
        xVar.field_isFromJumper = wVar.f280248b;
        xVar.field_bindFeedId = wVar.f280249c;
        boolean zInsert = ((r) ((oh5.n) ((w6) bv4.n0.c(w6.class)).f217490y).getValue()).insert(xVar);
        m2.j("Finder.NpsSurveyConfMgr", "insert conf = " + xVar + " success = " + zInsert, null);
        m2.j("Finder.NpsSurveyConfMgr", "insertConfig taskId = " + xc2Var.getLong(0) + " memoryAdded = " + zAdd + " dbAdded = " + zInsert, null);
    }

    public final w d(x xVar) {
        LinkedList linkedList;
        xc2 xc2Var = new xc2();
        xc2Var.set(0, Long.valueOf(xVar.field_taskId));
        xc2Var.set(1, Integer.valueOf(xVar.field_conditions));
        if (x8.K0(xVar.field_feedPos)) {
            linkedList = new LinkedList();
        } else {
            String field_feedPos = xVar.field_feedPos;
            kotlin.jvm.internal.o.f(field_feedPos, "field_feedPos");
            List listB0 = wk5.n0.b0(field_feedPos, new String[]{","}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(d0.q(listB0, 10));
            Iterator it = listB0.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(x8.O((String) it.next(), -1)));
            }
            linkedList = new LinkedList(arrayList);
        }
        xc2Var.set(2, linkedList);
        xc2Var.set(3, Integer.valueOf(xVar.field_deliverScenes));
        xc2Var.set(4, Long.valueOf(xVar.field_startTime));
        xc2Var.set(5, Long.valueOf(xVar.field_expireTime));
        xc2Var.set(6, Integer.valueOf(xVar.field_excludeDays));
        xc2Var.set(7, Boolean.valueOf(xVar.field_isPreview));
        xc2Var.set(8, Float.valueOf(xVar.field_delayAppearTime));
        xc2Var.set(9, Float.valueOf(xVar.field_autoDisappearTime));
        xc2Var.set(10, Long.valueOf(xVar.field_feedMediaTypes));
        return new w(xc2Var, xVar.field_isFromJumper, xVar.field_bindFeedId);
    }

    public final List e() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        LinkedList linkedList;
        r rVar = (r) ((oh5.n) ((w6) bv4.n0.c(w6.class)).f217490y).getValue();
        String str = "SELECT * FROM " + rVar.getTableName() + " ORDER BY startTime ASC";
        Cursor cursorRawQuery = rVar.rawQuery(str, new String[0]);
        if (cursorRawQuery != null) {
            linkedList = new LinkedList();
            while (cursorRawQuery.moveToNext()) {
                try {
                    f0 f0Var = (f0) x.class.newInstance();
                    f0Var.convertFrom(cursorRawQuery);
                    linkedList.add(f0Var);
                } finally {
                }
            }
            ai5.b.a(cursorRawQuery, null);
        } else {
            linkedList = new LinkedList();
        }
        m2.j("Finder.NpsSurveyConfMgr", "queryAll sql: " + str + ", size: " + linkedList.size(), null);
        return linkedList;
    }

    public final boolean f(long j16) {
        r rVar = (r) ((oh5.n) ((w6) bv4.n0.c(w6.class)).f217490y).getValue();
        String str = "DELETE FROM " + rVar.getTableName() + " WHERE taskId = " + j16;
        boolean zExecSQL = rVar.execSQL(rVar.getTableName(), str);
        m2.j("Finder.NpsSurveyConfMgr", "removeById sql: " + str + ", success: " + zExecSQL, null);
        return zExecSQL;
    }

    public final void g(long j16) {
        boolean zF = f(j16);
        b();
        List configList = this.f280233a;
        kotlin.jvm.internal.o.f(configList, "configList");
        m2.j("Finder.NpsSurveyConfMgr", "removeConfig taskId = " + j16 + " memoryRemoved = " + h0.A(configList, new o(j16)) + " dbRemoved = " + zF, null);
    }
}
