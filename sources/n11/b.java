package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.s27;
import wq4.t27;

/* loaded from: classes4.dex */
public class b extends a {
    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        t27 t27Var = (t27) obj;
        q11.b bVar = (q11.b) h9.Ma(q11.b.class);
        bVar.getClass();
        boolean zL0 = x8.L0(t27Var.f410427f);
        LinkedList linkedList = t27Var.f410427f;
        LinkedList linkedList2 = t27Var.f410426e;
        boolean zUpdate = false;
        if (zL0 || x8.L0(linkedList2)) {
            Object[] objArr = new Object[4];
            objArr[0] = str;
            objArr[1] = str2;
            objArr[2] = Integer.valueOf(linkedList == null ? -1 : linkedList.size());
            objArr[3] = Integer.valueOf(linkedList2 != null ? linkedList2.size() : -1);
            m2.e("MicroMsg.AppBrand.Predownload.CmdBlockCgiPersistentStorage", "saveBlockList with username(%s) appId(%s) sceneList.size(%d), blockCgi.size(%d), skip", objArr);
        } else {
            q11.a aVar = new q11.a();
            aVar.field_username = str;
            boolean z16 = bVar.get(aVar, new String[0]);
            aVar.field_appId = str2;
            aVar.field_startTime = t27Var.f410428g;
            aVar.field_endTime = t27Var.f410429h;
            StringBuilder sb6 = new StringBuilder(";");
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb6.append(((Integer) it.next()).intValue());
                sb6.append(";");
            }
            aVar.field_sceneList = sb6.toString();
            StringBuilder sb7 = new StringBuilder(";");
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                sb7.append(((Integer) it5.next()).intValue());
                sb7.append(";");
            }
            aVar.field_cgiList = sb7.toString();
            aVar.field_reportId = t27Var.f410425d.f409550f;
            m2.j("MicroMsg.AppBrand.Predownload.CmdBlockCgiPersistentStorage", "saveBlockList, record( %s ), doUpdate %b", aVar, Boolean.valueOf(z16));
            zUpdate = z16 ? bVar.update(aVar, new String[0]) : bVar.insert(aVar);
        }
        m2.j("MicroMsg.AppBrand.Predownload.CmdBlockCgiRequest", "saveBlockList with username(%s) appId(%s), ret %b", str, str2, Boolean.valueOf(zUpdate));
        return Boolean.valueOf(zUpdate);
    }

    @Override // n11.a
    public s27 d(Object obj) {
        return ((t27) obj).f410425d;
    }

    @Override // n11.a
    public String e() {
        return "CmdBlockCgiRequest";
    }
}
