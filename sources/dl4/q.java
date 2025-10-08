package dl4;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.events.MyLifeAroundPreloadEvent;
import com.tencent.mm.autogen.events.ReceiveNewLabAppInfoEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rg0.j1;

/* loaded from: classes9.dex */
public class q {

    /* renamed from: c */
    public static final q f214902c = new q();

    /* renamed from: a */
    public final fl4.w f214903a = (fl4.w) n0.c(fl4.u.class);

    /* renamed from: b */
    public final wu0.g f214904b;

    public q() {
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417282c = true;
        this.f214904b = fVar.a();
    }

    public String a(jl4.a aVar) {
        String strP9;
        fl4.w wVarE = e(aVar.field_LabsAppId);
        if (wVarE != null) {
            strP9 = wVarE.p9(aVar.field_LabsAppId);
            m2.j("WelabMgr", "get appName from opener , appid %s, appName %s", aVar.field_LabsAppId, strP9);
        } else {
            strP9 = "";
        }
        return TextUtils.isEmpty(strP9) ? aVar.D0("field_Title") : strP9;
    }

    public jl4.a b(String str) {
        il4.a aVarC = c();
        aVarC.getClass();
        jl4.a aVar = new jl4.a();
        aVar.field_LabsAppId = str;
        aVarC.get(aVar, new String[0]);
        return aVar;
    }

    public il4.a c() {
        n nVar = (n) n0.c(n.class);
        if (nVar.f214897d[0] == null && j1.a()) {
            synchronized (nVar.f214897d) {
                il4.a[] aVarArr = nVar.f214897d;
                if (aVarArr[0] == null) {
                    aVarArr[0] = new il4.a(j1.u().f345459f);
                }
            }
        }
        return nVar.f214897d[0];
    }

    public List d() {
        int i16;
        List listX0 = c().x0();
        Iterator it = ((ArrayList) listX0).iterator();
        while (it.hasNext()) {
            jl4.a aVar = (jl4.a) it.next();
            if (!aVar.I0() || (((i16 = aVar.field_Switch) != 2 && i16 != 1) || "labs1de6f3".equals(aVar.field_LabsAppId))) {
                it.remove();
            }
        }
        m2.j("WelabMgr", "online lab %s", listX0.toString());
        return listX0;
    }

    public fl4.w e(String str) {
        zq.q qVarG = zq.g.g(fl4.w.class, str);
        if (qVarG != null) {
            return (fl4.w) qVarG.get();
        }
        return null;
    }

    public void f(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jl4.a aVar = (jl4.a) it.next();
            if (!(aVar.field_status == 1) && !aVar.F0()) {
                arrayList.add(aVar.field_LabsAppId);
            }
        }
        ReceiveNewLabAppInfoEvent receiveNewLabAppInfoEvent = new ReceiveNewLabAppInfoEvent();
        receiveNewLabAppInfoEvent.f52003g.getClass();
        receiveNewLabAppInfoEvent.e();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            if ("labs_nearbylife".equals((String) it5.next())) {
                new MyLifeAroundPreloadEvent().e();
                return;
            }
        }
    }
}
