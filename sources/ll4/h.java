package ll4;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dl4.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import rg0.j1;
import x20.i;

/* loaded from: classes9.dex */
public class h {

    /* renamed from: c */
    public static final h f298711c = new h();

    /* renamed from: a */
    public final Map f298712a = new HashMap();

    /* renamed from: b */
    public String f298713b;

    public h() {
        String[] strArrSplit;
        this.f298713b = "";
        this.f298713b = (String) j1.u().d().m(y2.USERINFO_WELAB_REDPOINT_STRING, null);
        m2.j("WeLabRedPointMgr", "load red tag " + this.f298713b, null);
        if (TextUtils.isEmpty(this.f298713b)) {
            return;
        }
        for (String str : this.f298713b.split("&")) {
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("=")) != null && strArrSplit.length == 2) {
                this.f298712a.put(strArrSplit[0], Integer.valueOf(x8.D1(strArrSplit[1], 0)));
            }
        }
    }

    public boolean a(jl4.a aVar) {
        if (aVar.field_RedPoint == 1) {
            return ((aVar.F0() || aVar.field_Switch == 3) || b(aVar.field_LabsAppId)) ? false : true;
        }
        return false;
    }

    public boolean b(String str) {
        Map map = this.f298712a;
        return ((HashMap) map).containsKey(str) && ((Integer) ((HashMap) map).get(str)).intValue() == 1;
    }

    public void c(jl4.a aVar) {
        if (aVar.field_RedPoint == 1 && !b(aVar.field_LabsAppId) && aVar.G0()) {
            ((w20.e) ((i) n0.c(i.class))).getClass();
            ke0.a.g().p(266267, true);
        }
    }

    public final void d() {
        boolean z16;
        List listD = q.f214902c.d();
        ((ArrayList) listD).isEmpty();
        Iterator it = ((ArrayList) listD).iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = true;
                break;
            }
            jl4.a aVar = (jl4.a) it.next();
            if (aVar != null && f298711c.a(aVar)) {
                z16 = false;
                break;
            }
        }
        if (z16) {
            ((w20.e) ((i) n0.c(i.class))).getClass();
            ke0.a.g().h(266267, 266241);
        }
    }
}
