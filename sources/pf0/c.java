package pf0;

import android.database.Cursor;
import gl.d9;
import ht4.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import qy1.d;
import rd5.t0;
import wf0.f;
import yf0.e;

/* loaded from: classes6.dex */
public abstract class c {

    /* renamed from: a */
    public static b f326865a;

    public static void a(List list, a aVar) {
        if (f326865a != null) {
            sf0.b bVar = sf0.b.f355210b;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                of0.b bVar2 = (of0.b) it.next();
                if (bVar2 != null) {
                    String str = null;
                    if (d.g().j("clicfg_kara_sns_cache_switch_v2", "1", true, true).equals("1")) {
                        if (wf0.c.f391537c == null) {
                            wf0.c.b();
                        }
                        f fVar = wf0.c.f391537c;
                        fVar.getClass();
                        String strC = ((e) bVar2).c();
                        if (strC != null) {
                            i0 i0Var = fVar.f391543d;
                            o.d(i0Var);
                            Cursor cursorJ = i0Var.j("select * from PredictResultCache where uid=" + strC + " and biz=MomentVideo", new String[0]);
                            try {
                                if (cursorJ.moveToNext()) {
                                    d9 d9Var = new d9();
                                    d9Var.convertFrom(cursorJ);
                                    str = d9Var.field_ret;
                                }
                                cursorJ.close();
                            } catch (Throwable th6) {
                                if (cursorJ != null) {
                                    cursorJ.close();
                                }
                                throw th6;
                            }
                        }
                    }
                    if (str == null) {
                        arrayList.add(bVar2);
                    } else if (str.equals("1")) {
                        aVar.b(bVar2, 0L, true, 1.0f);
                    } else {
                        aVar.b(bVar2, 0L, false, 0.0f);
                    }
                }
            }
            sf0.a aVar2 = new sf0.a(aVar);
            sf0.b bVar3 = sf0.b.f355210b;
            bVar3.getClass();
            ((t0) t0.f344539d).p(new qf0.c(bVar3, "MomentVideo", arrayList, aVar2, true));
        }
    }
}
