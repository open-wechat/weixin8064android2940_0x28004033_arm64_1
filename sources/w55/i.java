package w55;

import android.content.ContentValues;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;
import gl.f8;
import gl.v7;
import ht4.i0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import lt4.c1;
import lt4.d0;
import lt4.h0;
import lt4.m;
import lt4.u;
import lt4.v;
import lt4.v0;
import pz4.l0;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class i {
    public static void a(i0 i0Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r4 r4VarH = r4.H(j1.u().h() + "NotifyMessageRecordABTest");
        if (jCurrentTimeMillis - r4VarH.p("key_last_check_time", 0L) < 60000) {
            return;
        }
        r4VarH.y("key_last_check_time", jCurrentTimeMillis);
        boolean zA = l0.f331997a.a();
        if (zA == r4VarH.i("key_last_ab_test_on", false)) {
            return;
        }
        m2.j("NotifyMessageRecordDbHelper", "checkWhenNeed isABTestOn " + zA, null);
        try {
            if (!zA) {
                b(i0Var);
                m2.j("NotifyMessageRecordDbHelper", "checkWhenNeed isDbSuccess ", null);
                r4VarH.C("key_last_ab_test_on", zA);
            } else if (d(i0Var)) {
                m2.j("NotifyMessageRecordDbHelper", "checkWhenNeed isDbSuccess ", null);
                r4VarH.C("key_last_ab_test_on", zA);
            }
        } catch (Exception e16) {
            m2.s("NotifyMessageRecordDbHelper", "syncHistory or recoverData fail", e16);
        }
    }

    public static void b(i0 i0Var) {
        lt4.i0 i0Var2 = f8.f249439i;
        ContentValues contentValues = new ContentValues();
        contentValues.put("talker", "notifymessage");
        contentValues.put("is_special_talker", (Integer) 0);
        h0 h0VarI = f8.f249444q.i(1);
        c1 c1VarJ = f8.f249439i.j(contentValues);
        c1VarJ.b(h0VarI);
        c1VarJ.a().f(i0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(un0.g gVar, i8 i8Var) {
        int iContains;
        gVar.field_is_special_talker = 0;
        if (i8Var == null) {
            return;
        }
        List list = j.f389080a;
        if (i8Var.getType() == 318767153) {
            iContains = j.d(j.c(i8Var), i8Var.getType());
        } else {
            iContains = ((ArrayList) j.f389080a).contains(Integer.valueOf(i8Var.getType()));
        }
        gVar.field_is_special_talker = iContains;
    }

    public static boolean d(i0 i0Var) {
        lt4.i0 i0Var2 = f8.f249439i;
        lt4.i0 singleTable = v7.f253138y0;
        i0Var2.getClass();
        o.g(singleTable, "singleTable");
        v vVar = new v(i0Var2.f300486a, singleTable.f300486a, m.f300501d);
        lt4.a aVar = f8.f249440m;
        lt4.a value = v7.f253128l1;
        aVar.getClass();
        o.g(value, "value");
        vVar.f300520d = new lt4.l0(aVar.z(), value.z());
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        arrayList.add(f8.f249442o);
        lt4.a aVar2 = f8.f249441n;
        arrayList.add(aVar2);
        arrayList.add(f8.f249443p);
        lt4.a aVar3 = f8.f249444q;
        arrayList.add(aVar3);
        lt4.a aVar4 = v7.f253129p1;
        arrayList.add(aVar4);
        arrayList.add(v7.f253133t1);
        d0 d0VarG = vVar.g(arrayList);
        u uVar = (u) aVar3.i(0).b(new v0(aVar3.z()));
        uVar.f(aVar4.k(j.f389080a));
        uVar.f(aVar2.j("notifymessage"));
        d0VarG.f300465d = uVar;
        ArrayList arrayList2 = (ArrayList) d0VarG.a().k(i0Var, h.class);
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size = arrayList2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                break;
            }
            h hVar = (h) arrayList2.get(i16);
            if (hVar != null) {
                String strA = hVar.f389078e == 721420337 ? "offline_scan_result" : "";
                if (TextUtils.isEmpty(strA)) {
                    strA = j.a(hVar.f389078e, TextUtils.isEmpty(hVar.f389077d) ? null : da.c(hVar.f389077d, "msg", null), true);
                }
                if (!TextUtils.isEmpty(strA)) {
                    un0.g gVar = hVar.f389079f;
                    gVar.field_talker = strA;
                    gVar.field_is_special_talker = 1;
                    arrayList3.add(gVar);
                }
            }
            i16++;
        }
        int size2 = arrayList3.size();
        boolean z16 = false;
        for (int i17 = 0; i17 < size2; i17++) {
            if (new it4.e((f8) arrayList3.get(i17), null, null, "MicroMsg.SDK.BaseNotifyMessageRecord").a(i0Var) < 1) {
                z16 = true;
            }
        }
        return !z16;
    }
}
