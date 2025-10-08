package bk1;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nt0.w6;
import nt0.x7;
import rg0.j1;
import wq4.im;

/* loaded from: classes7.dex */
public class r implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f16640a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f16641b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f16642c;

    public r(t tVar, List list, List list2) {
        this.f16642c = tVar;
        this.f16640a = list;
        this.f16641b = list2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        this.f16642c.getClass();
        System.currentTimeMillis();
        u2 u2Var = d3.F2;
        j1.i();
        Cursor cursorA = j1.u().f345459f.a("select bizinfo.brandIconURL, bizinfo.type, bizinfo.status, rcontact.username, rcontact.conRemark, rcontact.nickname, rcontact.alias, rcontact.conRemarkPYFull, rcontact.conRemarkPYShort, rcontact.showHead, rcontact.pyInitial, rcontact.quanPin, rcontact.quanPin from rcontact, bizinfo where bizinfo.username = rcontact.username and (rcontact.verifyFlag & 8) != 0  and (rcontact.type & 1) != 0  order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc", null, 2);
        HashMap map = new HashMap();
        List list = this.f16640a;
        List list2 = this.f16641b;
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                d3 d3Var = new d3();
                d3Var.convertFrom(cursorA);
                vj.o oVar = new vj.o();
                oVar.convertFrom(cursorA);
                if (!d3Var.h1().equals("gh_43f2581f6fd6") && !d3.H4(d3Var.h1())) {
                    if (1 != ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_minishop_plugin_enabled, 1) || !d3Var.h1().equals("gh_579db1f2cf89")) {
                        if (!d3.i4(d3Var.h1())) {
                            im imVar = new im();
                            String strH1 = d3Var.h1();
                            imVar.f401714d = strH1;
                            imVar.f401715e = d3Var;
                            imVar.f401716f = oVar;
                            if (!d3.q4(strH1)) {
                                map.put(imVar.f401714d, imVar);
                                int i16 = imVar.f401716f.field_type;
                                if (i16 != 3) {
                                    if (i16 == 2) {
                                        list.add(imVar);
                                    } else if (i16 == 1 || i16 == 0) {
                                        list2.add(imVar);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            cursorA.close();
        }
        System.currentTimeMillis();
        u2 u2Var2 = d3.F2;
        j1.i();
        Cursor cursorA2 = j1.u().f345459f.a("select username from rcontact where (verifyFlag & 8) != 0  and (type & 1) != 0 ", null, 0);
        if (cursorA2 != null) {
            ArrayList arrayList = new ArrayList();
            while (cursorA2.moveToNext()) {
                String string = cursorA2.getString(0);
                if (!map.containsKey(string)) {
                    arrayList.add(string);
                }
            }
            cursorA2.close();
            m2.j("MicroMsg.BrandService.BrandServiceMgr", "need update list size is %d, {%s}", Integer.valueOf(arrayList.size()), arrayList);
            if (!arrayList.isEmpty()) {
                j1.i();
                long jB = j1.u().f345459f.b(Thread.currentThread().getId());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((w6) x7.a()).f((String) it.next(), "");
                }
                j1.i();
                j1.u().f345459f.h(jB);
            }
        }
        System.currentTimeMillis();
        list2.size();
        list.size();
        System.currentTimeMillis();
        return null;
    }
}
