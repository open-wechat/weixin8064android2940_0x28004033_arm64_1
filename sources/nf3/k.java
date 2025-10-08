package nf3;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rg0.j1;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a */
    public final List f310918a;

    public k() {
        ArrayList arrayList = new ArrayList();
        this.f310918a = arrayList;
        arrayList.clear();
        j1.i();
        Iterator it = x8.P1(((String) j1.u().d().l(270340, "")).split(";")).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!x8.K0(str)) {
                arrayList.add(str);
            }
        }
    }

    public final boolean a() {
        List list = this.f310918a;
        ((ArrayList) list).size();
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!x8.K0(str) && !str.contains(";")) {
                stringBuffer.append(str);
            }
        }
        j1.i();
        j1.u().d().w(270340, stringBuffer.toString());
        return true;
    }
}
