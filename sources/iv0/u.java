package iv0;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import da3.k2;
import da3.q0;
import iw1.d0;
import java.util.LinkedList;
import pp2.hb;
import v55.y;
import wq4.q84;
import wq4.r50;
import wq4.rh4;
import x50.e0;
import y50.j0;

/* loaded from: classes9.dex */
public abstract class u extends s {
    public static r b(int i16, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, t tVar) {
        rh4 rh4Var;
        r rVarA = s.a(i16, str, str2, (tVar == null || (rh4Var = tVar.f272628b) == null || x8.K0(rh4Var.getString(4))) ? str3 : tVar.f272628b.getString(4), str4, str5, str6, str7, str8, str9, str10, str11);
        d(rVarA, tVar);
        return rVarA;
    }

    public static r c(String str, TimeLineObject timeLineObject, int i16, t tVar) {
        r50 r50Var;
        LinkedList linkedList;
        if (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null || (linkedList = r50Var.f408750h) == null || linkedList.size() <= 0) {
            return null;
        }
        q84 q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0);
        if (q84Var == null) {
            return null;
        }
        r rVar = new r();
        rVar.f272607d = i16;
        rVar.f272608e = timeLineObject.Id;
        rVar.f272609f = 0.0f;
        rVar.f272612i = "";
        if (!TextUtils.isEmpty(q84Var.P)) {
            rVar.f272624x = q84Var.P;
        }
        rVar.f272613m = q84Var.f408104i;
        rVar.f272618r = null;
        rVar.f272617q = q84Var.Q;
        rVar.f272610g = q84Var.f408108o;
        rh4 rh4Var = timeLineObject.ContentObj.f408762w;
        if (rh4Var == null || x8.K0(rh4Var.getString(4))) {
            rVar.f272611h = q84Var.f408101f;
        } else {
            rVar.f272611h = timeLineObject.ContentObj.f408762w.getString(4);
        }
        rh4 rh4Var2 = timeLineObject.ContentObj.f408762w;
        if (rh4Var2 != null) {
            rVar.P = rh4Var2.getString(11);
        }
        r50 r50Var2 = timeLineObject.ContentObj;
        rVar.f272616p = r50Var2 != null ? r50Var2.f408749g : null;
        rVar.f272615o = q84Var.f408112q;
        rVar.f272614n = q84Var.f408102g;
        rVar.f272621u = q84Var.f408106m;
        rVar.f272623w = q84Var.f408099d;
        rVar.f272620t = timeLineObject.AppInfo.f397209d;
        rVar.f272626z = timeLineObject.UserName;
        rVar.f272606J = timeLineObject.Id;
        rVar.T = true;
        ((e0) ((j0) n0.c(j0.class))).getClass();
        rVar.M = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).ya(d0.clicfg_new_music_use_network_data_play, y.RepairerConfig_Mv_UseNetworkDataPlay_Int, 0) == 1;
        d(rVar, tVar);
        return rVar;
    }

    public static void d(r rVar, t tVar) {
        rh4 rh4Var;
        j0 j0Var = (j0) n0.c(j0.class);
        String str = rVar.f272620t;
        ((e0) j0Var).getClass();
        if (kotlin.jvm.internal.o.b("wx5aa333606550dfd5", str)) {
            rVar.T = true;
        } else if (tVar != null) {
            rVar.T = !hb.a(tVar.f272628b);
        } else {
            rVar.T = false;
        }
        if (tVar != null && (rh4Var = tVar.f272628b) != null) {
            if (x8.K0(rh4Var.getString(14)) && !x8.K0(rVar.f272610g)) {
                rh4Var.set(14, rVar.f272610g);
            }
            if (x8.K0(rh4Var.getString(15)) && !x8.K0(rVar.f272617q)) {
                rh4Var.set(15, rVar.f272617q);
            }
            if (!x8.K0(rh4Var.getString(11))) {
                rVar.P = rh4Var.getString(11);
            }
        }
        ((k2) ((jv0.j) n0.c(jv0.j.class))).getClass();
        q0.e(rVar, tVar);
    }
}
