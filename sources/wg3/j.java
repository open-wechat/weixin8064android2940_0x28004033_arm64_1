package wg3;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import rg0.j1;
import xg3.x0;

/* loaded from: classes4.dex */
public class j implements com.tencent.mm.ipcinvoker.j, u0 {

    /* renamed from: d, reason: collision with root package name */
    public String f391901d;

    /* renamed from: e, reason: collision with root package name */
    public r f391902e;

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        IPCString iPCString = (IPCString) obj;
        m2.j("MicroMsg.SearchMailAddrTask", "search mail  %s", iPCString.f64406d);
        this.f391902e = rVar;
        String str = iPCString.f64406d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        this.f391901d = str;
        j1.d().g(new zg3.d(str));
        j1.d().a(11016, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        LinkedList<x0> linkedList;
        m2.j("MicroMsg.SearchMailAddrTask", "search mail, errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        zg3.d dVar = (zg3.d) n1Var;
        dVar.getClass();
        boolean z16 = x8.f182599a;
        String str2 = dVar.f444709f;
        if (str2 == null) {
            str2 = "";
        }
        if (!str2.equals(this.f391901d)) {
            m2.s("MicroMsg.SearchMailAddrTask", "not my scene, ignore", null);
            return;
        }
        j1.d().s(11016, this);
        if (this.f391902e != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("err_type", i16);
            bundle.putInt("err_code", i17);
            bundle.putString("err_msg", str);
            bundle.putString("search_text", this.f391901d);
            if (i16 == 0 && i17 == 0 && (linkedList = ((xg3.j1) dVar.f444707d.f66621b.f66604a).f423470d) != null && !linkedList.isEmpty()) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (x0 x0Var : linkedList) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(oa.b.ITEM_NAME, x0Var.f423538d);
                    bundle2.putString("item_addr", x0Var.f423539e);
                    arrayList.add(bundle2);
                }
                bundle.putParcelableArrayList("search_addr_list", arrayList);
            }
            this.f391902e.a(bundle);
        }
    }
}
