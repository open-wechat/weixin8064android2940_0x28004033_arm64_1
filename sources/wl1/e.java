package wl1;

import aw0.b3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import gb0.i1;
import hb0.v0;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p53.t0;
import rn0.q;
import v55.w;

/* loaded from: classes3.dex */
public class e implements c {
    @Override // wl1.c
    public List b(i8 i8Var) {
        q qVarU;
        if (i8Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        y40.b bVar = (y40.b) ((t0) n0.c(t0.class));
        String strCb = bVar.cb(i8Var, w.f378991s, i8Var.I0(), false);
        c.a(arrayList, i8Var, strCb, 1);
        try {
            String strS = w6.s(strCb);
            if (!strS.endsWith("/")) {
                strS = strS.concat("/");
            }
            String str = strS + w6.r(strCb) + "_hd.mp4";
            boolean zK = w6.k(str);
            m2.j("MicroMsg.VideoMsgHandler", "local capture video, hdFilePath: %s, exist: %s", str, Boolean.valueOf(zK));
            if (zK) {
                c.a(arrayList, i8Var, str, 5);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.VideoMsgHandler", "try to get hd filePath error: %s", e16.getMessage());
        }
        String strLb = bVar.lb(i8Var, i8Var.I0(), false);
        if (i8Var.P2() && (qVarU = q.u(i8Var.X1())) != null) {
            strLb = qVarU.f347499y;
        }
        c.a(arrayList, i8Var, strLb, 2);
        v0 v0Var = (v0) n0.c(v0.class);
        String strI0 = i8Var.I0();
        ((i1) v0Var).getClass();
        t2 t2VarG = b3.g(strI0);
        if (t2VarG != null && !x8.K0(t2VarG.S)) {
            try {
                c.c(arrayList, i8Var, bVar.cb(i8Var, w.f378990r, t2VarG.S, false), 3, 0, new JSONObject().put("d", t2VarG.f9976m).toString());
                c.a(arrayList, i8Var, bVar.lb(i8Var, t2VarG.S, false), 4);
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }
}
