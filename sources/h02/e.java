package h02;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import g02.u0;
import gl.d4;
import gl.l3;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import qo4.v;
import vz1.k2;
import vz1.t3;
import vz1.w3;

/* loaded from: classes10.dex */
public class e extends l0 implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f257224d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f257225e;

    static {
        l0.getCreateSQLs(k2.f387367x, "FavSearchInfo");
    }

    public e(i0 i0Var) {
        super(i0Var, k2.f387367x, "FavSearchInfo", null);
        this.f257224d = i0Var;
    }

    @Override // vz1.w3
    public void H1(long j16) {
        this.f257224d.i("FavSearchInfo", "delete from FavSearchInfo where localId = " + j16);
    }

    @Override // vz1.w3
    public /* bridge */ /* synthetic */ boolean K5(l3 l3Var) {
        return super.insert(l3Var);
    }

    @Override // vz1.w3
    public /* bridge */ /* synthetic */ boolean P1(l3 l3Var, String[] strArr) {
        return super.update(l3Var, strArr);
    }

    @Override // vz1.w3
    public boolean U2(String str) {
        if (x8.K0(str)) {
            return false;
        }
        Cursor cursorA = this.f257224d.a("select count(localId) from FavSearchInfo where tagContent like '%" + str + "%'", null, 2);
        int i16 = (cursorA == null || !cursorA.moveToFirst()) ? 0 : cursorA.getInt(0);
        if (cursorA != null) {
            cursorA.close();
        }
        return i16 > 0;
    }

    @Override // vz1.w3
    public List V3(List list, List list2, List list3) {
        ArrayList arrayListDa;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        if (v.a(list3)) {
            arrayListDa = ((u0) ((t3) n0.c(t3.class))).da();
            if (arrayListDa.size() == 0) {
                return new ArrayList();
            }
        } else {
            arrayListDa = null;
        }
        ArrayList arrayList3 = new ArrayList();
        String str2 = " 1=1 ";
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                str2 = str2 + " and content like '%" + ((String) it.next()) + "%'";
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            String str3 = str2 + " and (";
            for (int i16 = 0; i16 < list2.size(); i16++) {
                String str4 = (String) list2.get(i16);
                str3 = i16 == 0 ? str3 + "tagContent like '%" + str4 + "%'" : str3 + " or tagContent like '%" + str4 + "%'";
            }
            str2 = str3 + ")";
        }
        String str5 = "select localId from FavSearchInfo where " + str2;
        int i17 = 10;
        int i18 = 1;
        if (!x8.L0(list3)) {
            arrayList = new ArrayList();
            Iterator it5 = list3.iterator();
            while (it5.hasNext()) {
                switch (((Integer) it5.next()).intValue()) {
                    case 1:
                        arrayList.add(1);
                        break;
                    case 2:
                        arrayList.add(2);
                        break;
                    case 3:
                        arrayList.add(3);
                        break;
                    case 4:
                        arrayList.add(4);
                        break;
                    case 5:
                        arrayList.add(5);
                        if (!this.f257225e) {
                            arrayList.add(34);
                        }
                        arrayList.add(24);
                        break;
                    case 6:
                        arrayList.add(6);
                        break;
                    case 7:
                        arrayList.add(7);
                        arrayList.add(21);
                        arrayList.add(32);
                        arrayList.add(33);
                        break;
                    case 8:
                        arrayList.add(8);
                        break;
                    case 9:
                        arrayList.add(9);
                        break;
                    case 10:
                        arrayList.add(10);
                        break;
                    case 11:
                        arrayList.add(11);
                        break;
                    case 12:
                        arrayList.add(12);
                        break;
                    case 13:
                        arrayList.add(13);
                        break;
                    case 14:
                        arrayList.add(15);
                        break;
                    case 15:
                        arrayList.add(16);
                        break;
                    case 16:
                        arrayList.add(17);
                        break;
                    case 17:
                        arrayList.add(14);
                        break;
                    case 18:
                        arrayList.add(18);
                        break;
                    case 19:
                        arrayList.add(19);
                        break;
                    case 20:
                        arrayList.add(20);
                        break;
                    case 21:
                        arrayList.add(2);
                        arrayList.add(4);
                        arrayList.add(16);
                        break;
                    case 23:
                        arrayList.add(32);
                        arrayList.add(33);
                        break;
                }
            }
        } else {
            arrayList = null;
        }
        if (!x8.L0(list3)) {
            arrayList2 = new ArrayList();
            Iterator it6 = list3.iterator();
            while (it6.hasNext()) {
                switch (((Integer) it6.next()).intValue()) {
                    case 1:
                        arrayList2.add(Integer.valueOf(i18));
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 2:
                        arrayList2.add(2);
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 3:
                        arrayList2.add(3);
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 4:
                        arrayList2.add(4);
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 5:
                        arrayList2.add(5);
                        if (!this.f257225e) {
                            arrayList2.add(22);
                        }
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 6:
                        arrayList2.add(6);
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 7:
                        arrayList2.add(7);
                        arrayList2.add(29);
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 8:
                        arrayList2.add(8);
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 9:
                        arrayList2.add(9);
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 10:
                        arrayList2.add(Integer.valueOf(i17));
                        i17 = 10;
                        i18 = 1;
                        break;
                    case 11:
                        arrayList2.add(11);
                        i18 = 1;
                        break;
                    case 12:
                        arrayList2.add(12);
                        i18 = 1;
                        break;
                    case 13:
                        arrayList2.add(13);
                        i18 = 1;
                        break;
                    case 14:
                        arrayList2.add(14);
                        i18 = 1;
                        break;
                    case 15:
                        arrayList2.add(15);
                        i18 = 1;
                        break;
                    case 16:
                        arrayList2.add(16);
                        i18 = 1;
                        break;
                    case 17:
                        arrayList2.add(17);
                        i18 = 1;
                        break;
                    case 19:
                        arrayList2.add(19);
                        i18 = 1;
                        break;
                    case 20:
                        arrayList2.add(22);
                        i18 = 1;
                        break;
                    case 21:
                        arrayList2.add(2);
                        arrayList2.add(4);
                        i18 = 1;
                        break;
                }
            }
        } else {
            arrayList2 = null;
        }
        if (!x8.L0(arrayList) || !x8.L0(arrayList2)) {
            String str6 = str5 + " and (";
            if (!x8.L0(arrayList)) {
                String str7 = str6 + "type = " + arrayList.get(0);
                for (int i19 = 1; i19 < arrayList.size(); i19++) {
                    str7 = str7 + " or type = " + ((Integer) arrayList.get(i19)).intValue();
                }
                str6 = str7;
            }
            if (!x8.L0(arrayList2)) {
                if (!x8.L0(arrayList)) {
                    str6 = str6 + " or ";
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str6);
                sb6.append("subtype & ");
                int iIntValue = ((Integer) arrayList2.get(0)).intValue();
                e0 e0Var = k2.f387367x;
                sb6.append(1 << iIntValue);
                sb6.append(" != 0");
                String string = sb6.toString();
                for (int i26 = 1; i26 < arrayList2.size(); i26++) {
                    string = string + " or subtype & " + (1 << ((Integer) arrayList2.get(i26)).intValue()) + " != 0";
                }
                str6 = string;
            }
            str5 = str6 + ")";
        }
        if (arrayListDa == null || arrayListDa.size() <= 0) {
            str = str5 + " order by time desc";
        } else {
            StringBuilder sb7 = new StringBuilder(" and (");
            for (int i27 = 0; i27 < arrayListDa.size(); i27++) {
                if (i27 != arrayListDa.size() - 1) {
                    sb7.append("FavSearchInfo.localId = '");
                    sb7.append(arrayListDa.get(i27));
                    sb7.append("' OR ");
                } else {
                    sb7.append("FavSearchInfo.localId = '");
                    sb7.append(arrayListDa.get(i27));
                    sb7.append("' ");
                }
            }
            sb7.append(")order by case FavSearchInfo.localId ");
            for (int i28 = 0; i28 < arrayListDa.size(); i28++) {
                sb7.append(" when '");
                sb7.append(arrayListDa.get(i28));
                sb7.append("' then ");
                sb7.append(i28);
            }
            sb7.append(" end");
            str = str5 + sb7.toString();
        }
        Cursor cursorA = this.f257224d.a(str, null, 2);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                arrayList3.add(Long.valueOf(cursorA.getLong(0)));
            }
            cursorA.close();
        }
        return arrayList3;
    }

    @Override // vz1.w3
    public List Y3() {
        Cursor cursorL = this.f257224d.l("FavSearchInfo", new String[]{d4.COL_LOCALID}, "tagContent!=?", new String[]{""}, null, null, null);
        ArrayList arrayList = new ArrayList();
        while (cursorL.moveToNext()) {
            arrayList.add(Long.valueOf(cursorL.getLong(0)));
        }
        cursorL.close();
        return arrayList;
    }

    @Override // vz1.w3
    public l3 v(long j16) {
        k2 k2Var = null;
        Cursor cursorA = this.f257224d.a("select * from FavSearchInfo where localId = " + j16, null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            k2Var = new k2();
            k2Var.convertFrom(cursorA);
        }
        cursorA.close();
        return k2Var;
    }
}
