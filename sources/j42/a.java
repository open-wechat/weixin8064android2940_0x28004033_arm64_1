package j42;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.po;
import gf5.pr;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.lk2;

/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: a */
    public static final boolean f276602a;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f276602a = vs4.c.a();
    }

    public static final String a(gf5.o oVar) {
        ArrayList arrayList;
        if (oVar == null) {
            return "NULL";
        }
        po poVarB = oVar.b();
        StringBuilder sb6 = new StringBuilder("uuid=");
        sb6.append(poVarB.getTipsUuid());
        sb6.append(",id=");
        boolean[] zArr = poVarB.C;
        sb6.append(zArr[5] ? poVarB.f243409h : "");
        sb6.append(",type=");
        sb6.append(poVarB.f243406e);
        sb6.append(",time=");
        sb6.append(oVar.f242861e);
        sb6.append(",username=");
        sb6.append(zArr[11] ? poVarB.f243415q : "");
        sb6.append(",pathList=");
        LinkedList<pr> linkedList = poVarB.f243408g;
        if (linkedList != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (pr prVar : linkedList) {
                arrayList.add(prVar.f243433J[6] ? prVar.f243439i : "");
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        return sb6.toString();
    }

    public static final ra b(gf5.o oVar) {
        if (oVar == null) {
            return null;
        }
        String tipsUuid = oVar.b().getTipsUuid();
        boolean z16 = true;
        if (!(tipsUuid == null || tipsUuid.length() == 0)) {
            po poVarB = oVar.b();
            String str = poVarB.C[5] ? poVarB.f243409h : "";
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                ra raVar = new ra();
                po poVarB2 = oVar.b();
                kotlin.jvm.internal.o.f(poVarB2, "getSvrCtrlInfo(...)");
                byte[] byteArray = poVarB2.toByteArray();
                lk2 lk2Var = new lk2();
                lk2Var.parseFrom(byteArray);
                raVar.y0(lk2Var);
                raVar.field_time = oVar.f242861e;
                return raVar;
            }
        }
        if (f276602a) {
            m2.o("AffToLocalCtrInfo", a(oVar) + " is invalid!", new Object[0]);
            return null;
        }
        m2.j("AffToLocalCtrInfo", a(oVar) + " is invalid!", null);
        return null;
    }
}
