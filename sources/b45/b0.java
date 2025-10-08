package b45;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@cv4.b
/* loaded from: classes7.dex */
public final class b0 extends bv4.w implements ds2.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f11984d = "MicroMsg.ForwardDialogFeatureService";

    public boolean aa(Context context, cn.a model, String str, ds2.t info) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(info, "info");
        if (str == null) {
            str = "";
        }
        return da(context, model, wk5.n0.b0(str, new String[]{","}, false, 0, 6, null), info);
    }

    public boolean da(Context context, cn.a model, List usernameList, ds2.t info) {
        c45.b bVar;
        Class clsF;
        String strS;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        kotlin.jvm.internal.o.g(info, "info");
        List list = c45.g.f19560a;
        Iterator it = c45.g.f19560a.iterator();
        while (true) {
            if (!it.hasNext()) {
                bVar = null;
                break;
            }
            bVar = (c45.b) it.next();
            if (kotlin.jvm.internal.o.b(model.getClass(), bVar.h())) {
                break;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f11984d, "showHalfScreenForwardView config:" + bVar, null);
        if (bVar == null || (clsF = bVar.f()) == null) {
            return false;
        }
        com.tencent.mm.ui.widget.dialog.f fVar = info.f215827c;
        ds2.a0.D0.getClass();
        boolean z16 = !kotlin.jvm.internal.o.b(fVar, ds2.y.f215832a);
        Bundle bundle = new Bundle();
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            strS = nt0.w1.s();
        } else {
            IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, com.tencent.mm.ui.mvvm.uic.conversation.recent.a.class);
            String str = iPCString != null ? iPCString.f64406d : null;
            strS = str == null ? "" : str;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(usernameList, 10));
        Iterator it5 = usernameList.iterator();
        while (true) {
            int i16 = 2;
            if (!it5.hasNext()) {
                bundle.putString("ForwardParams_ReportForwardObjList", ph5.n0.e0(arrayList, "#", null, null, 0, null, null, 62, null));
                bundle.putInt("ForwardParams_ReportConfirmScreenFrom", 2);
                bundle.putInt("ForwardParams_ReportFromScene", info.f215829e.f215830a);
                i10.i.f266183o.a(context, model, usernameList, clsF, z16, bundle, info.f215827c, new a0(info));
                return true;
            }
            String toUser = (String) it5.next();
            StringBuilder sb6 = new StringBuilder("{'RecieveType':");
            kotlin.jvm.internal.o.g(toUser, "toUser");
            if (com.tencent.mm.storage.d3.E4(toUser)) {
                i16 = 4;
            } else if (kotlin.jvm.internal.o.b(toUser, strS)) {
                i16 = 1;
            } else if (!kotlin.jvm.internal.o.b(toUser, "filehelper")) {
                i16 = 3;
            }
            sb6.append(i16);
            sb6.append(";'ToUserId':");
            sb6.append(toUser);
            sb6.append(";'ToUserFrom':");
            sb6.append(com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196127e);
            sb6.append('}');
            arrayList.add(sb6.toString());
        }
    }
}
