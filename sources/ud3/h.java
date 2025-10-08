package ud3;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import rg0.j1;

/* loaded from: classes10.dex */
public class h {

    /* renamed from: a */
    public final List f372424a = new ArrayList();

    /* renamed from: b */
    public final List f372425b;

    public h() {
        List list;
        int iO;
        r rVarA;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ArrayList arrayList = new ArrayList();
        this.f372425b = arrayList;
        Cursor all = sd3.f.aa().fa().getAll();
        if (all != null && all.getCount() > 0) {
            all.moveToFirst();
            int columnIndex = all.getColumnIndex("msgId");
            int columnIndex2 = all.getColumnIndex("msgContentXml");
            int columnIndex3 = all.getColumnIndex("isRead");
            while (!all.isAfterLast()) {
                vd3.a aVar = new vd3.a();
                aVar.field_msgId = all.getString(columnIndex);
                aVar.field_msgContentXml = all.getString(columnIndex2);
                aVar.field_isRead = all.getString(columnIndex3);
                all.moveToNext();
                arrayList.add(aVar);
            }
        }
        if (all != null) {
            all.close();
        }
        int i16 = 0;
        while (true) {
            int size = arrayList.size();
            list = this.f372424a;
            if (i16 >= size) {
                break;
            }
            vd3.a aVar2 = (vd3.a) arrayList.get(i16);
            r rVar = null;
            Map mapC = da.c(aVar2.field_msgContentXml, "sysmsg", null);
            if (mapC != null) {
                rVar = new r();
                rVar.f372464b = (String) mapC.get(".sysmsg.paymsg.PayMsgType");
                rVar.f372465c = (String) mapC.get(".sysmsg.paymsg.Brief.CreateTime");
                rVar.f372466d = (String) mapC.get(".sysmsg.paymsg.StatusSection.IconUrl");
                rVar.f372467e = (String) mapC.get(".sysmsg.paymsg.StatusSection.StatusDesc");
                rVar.f372468f = (String) mapC.get(".sysmsg.paymsg.StatusSection.Content");
                rVar.f372469g = (String) mapC.get(".sysmsg.paymsg.StatusSection.JumpUrl");
                rVar.f372470h = (String) mapC.get(".sysmsg.paymsg.ContactSection.AppUserName");
                rVar.f372471i = (String) mapC.get(".sysmsg.paymsg.ContactSection.AppTelephone");
                int i17 = 0;
                while (true) {
                    if (i17 == 0) {
                        str = (String) mapC.get(".sysmsg.paymsg.StatusSection.Button.Name");
                        str2 = (String) mapC.get(".sysmsg.paymsg.StatusSection.Button.JumpUrl");
                    } else {
                        str = (String) mapC.get(".sysmsg.paymsg.StatusSection.Button" + i17 + ".Name");
                        str2 = (String) mapC.get(".sysmsg.paymsg.StatusSection.Button" + i17 + ".JumpUrl");
                    }
                    if (TextUtils.isEmpty(str)) {
                        break;
                    }
                    p pVar = new p();
                    pVar.f372458a = str;
                    pVar.f372459b = str2;
                    if (rVar.f372472j == null) {
                        rVar.f372472j = new ArrayList();
                    }
                    ((ArrayList) rVar.f372472j).add(pVar);
                    i17++;
                }
                int i18 = 0;
                while (true) {
                    if (i18 == 0) {
                        str3 = (String) mapC.get(".sysmsg.paymsg.NormalSection.Name");
                        str5 = (String) mapC.get(".sysmsg.paymsg.NormalSection.Value");
                        str4 = (String) mapC.get(".sysmsg.paymsg.NormalSection.JumpUrl");
                    } else {
                        str3 = (String) mapC.get(".sysmsg.paymsg.NormalSection" + i18 + ".Name");
                        String str6 = (String) mapC.get(".sysmsg.paymsg.NormalSection" + i18 + ".Value");
                        str4 = (String) mapC.get(".sysmsg.paymsg.NormalSection" + i18 + ".JumpUrl");
                        str5 = str6;
                    }
                    if (TextUtils.isEmpty(str3)) {
                        break;
                    }
                    q qVar = new q();
                    qVar.f372460a = str3;
                    qVar.f372461b = str5;
                    qVar.f372462c = str4;
                    if (rVar.f372473k == null) {
                        rVar.f372473k = new ArrayList();
                    }
                    ((ArrayList) rVar.f372473k).add(qVar);
                    i18++;
                }
            }
            rVar.f372463a = aVar2.field_msgId;
            ((ArrayList) list).add(rVar);
            i16++;
        }
        if (list != null && ((ArrayList) list).size() != 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                r rVar2 = (r) arrayList2.get(i19);
                String str7 = rVar2.f372464b;
                if (str7 != null && yd3.d.a(str7) && (iO = x8.O(rVar2.f372464b, 0)) != 2 && iO != 1) {
                    String str8 = rVar2.f372463a;
                    if (!TextUtils.isEmpty(str8) && (rVarA = a(str8)) != null) {
                        ((ArrayList) this.f372424a).remove(rVarA);
                        int i26 = 0;
                        while (true) {
                            ArrayList arrayList3 = (ArrayList) this.f372425b;
                            if (i26 < arrayList3.size()) {
                                vd3.a aVar3 = (vd3.a) arrayList3.get(i26);
                                if (rVarA.f372463a.equals(aVar3.field_msgId)) {
                                    arrayList3.remove(aVar3);
                                    sd3.f.aa().fa().delete(aVar3, new String[0]);
                                    break;
                                }
                                i26++;
                            }
                        }
                    }
                }
            }
        }
        int iB = b();
        j1.i();
        j1.u().d().w(204820, Integer.valueOf(iB));
    }

    public final r a(String str) {
        List list = this.f372424a;
        if (list != null && !TextUtils.isEmpty(str)) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                r rVar = (r) list.get(i16);
                if (str.equals(rVar.f372463a)) {
                    return rVar;
                }
            }
        }
        return null;
    }

    public int b() {
        List list = this.f372425b;
        if (list == null || list.size() == 0) {
            return 0;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < list.size(); i17++) {
            vd3.a aVar = (vd3.a) list.get(i17);
            if (aVar != null && "0".equals(aVar.field_isRead)) {
                i16++;
            }
        }
        return i16;
    }

    public boolean c(String str) {
        List list = this.f372424a;
        if (list != null && !TextUtils.isEmpty(str)) {
            for (int i16 = 0; i16 < ((ArrayList) list).size(); i16++) {
                r rVar = (r) ((ArrayList) list).get(i16);
                if (rVar != null && rVar.f372463a.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
