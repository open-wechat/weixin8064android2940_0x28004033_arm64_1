package o30;

import android.util.Base64;
import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigSendingImgMarkFail;
import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import d30.c0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import nt1.z;
import org.json.JSONException;
import org.json.JSONObject;
import p53.t0;
import qr.x0;
import sn0.g0;
import wk5.i0;

@cv4.b
/* loaded from: classes7.dex */
public final class r extends ug0.o implements x0 {

    /* renamed from: m */
    public final oh5.g f316258m = oh5.h.a(m.f316250d);

    /* renamed from: n */
    public final oh5.g f316259n = oh5.h.a(p.f316256d);

    /* renamed from: o */
    public final oh5.g f316260o = oh5.h.a(q.f316257d);

    /* renamed from: p */
    public final oh5.g f316261p = oh5.h.a(j.f316247d);

    /* renamed from: q */
    public final oh5.g f316262q = oh5.h.a(k.f316248d);

    /* renamed from: r */
    public final oh5.g f316263r = oh5.h.a(l.f316249d);

    public static final void Ca(r rVar, i8 i8Var) {
        rVar.getClass();
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        e0 e0VarV2 = c2.ya().v2(i8Var);
        t0 t0Var = (t0) n0.c(t0.class);
        v55.w wVarD = v55.t.f378974a.d(e0VarV2.l());
        String str = e0VarV2.f66880e;
        if (str == null) {
            str = "";
        }
        String strBa = ((y40.b) t0Var).Ba(i8Var, wVarD, str, "", "");
        String str2 = (wk5.n0.K(strBa) ^ true) && w6.k(strBa) ? strBa : null;
        if (str2 == null) {
            m2.j("MicroMsg.ImgUpload.MsgImgFeatureService", "updateMsgImgHashInfoInner midPath is null or not exist ".concat(strBa), null);
            return;
        }
        if (!y1.g(str2)) {
            rVar.Ia(strBa.hashCode(), str2);
            return;
        }
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0("MsgImg_PHash");
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        String strO = new r6(r6VarI0, i8Var.getMsgId() + "_pHash_hevc").o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        if (w6.k(strO)) {
            w6.h(strO);
        }
        m2.j("MicroMsg.ImgUpload.MsgImgFeatureService", "updateMsgImgHashInfo hevc_ret:" + ((z) ((qt1.u) n0.c(qt1.u.class))).Ca(str2, strO, 1), null);
        rVar.Ia(strBa.hashCode(), strO);
        w6.h(strO);
    }

    public void Fa(k30.b taskListener) {
        kotlin.jvm.internal.o.g(taskListener, "taskListener");
        ((HashSet) ((oh5.n) this.f316258m).getValue()).add(taskListener);
    }

    public final void Ia(int i16, String str) {
        if (!w6.k(str)) {
            m2.j("MicroMsg.ImgUpload.MsgImgFeatureService", "computePHash fileNotExist:" + str, null);
        } else {
            if (((HashMap) ((oh5.n) this.f316263r).getValue()).containsKey(Integer.valueOf(i16))) {
                return;
            }
            s50.f fVar = (s50.f) n0.c(s50.f.class);
            i iVar = new i(i16, this);
            ((r50.e) fVar).getClass();
            o73.l lVar = o73.l.f317168a;
            kotlinx.coroutines.l.f(null, new o73.h(str, iVar, null), 1, null);
        }
    }

    public int Ka(i8 i8Var) {
        String strJ;
        qn4.f fVarO;
        if (i8Var == null || (strJ = i8Var.j()) == null) {
            return 0;
        }
        on4.d dVar = new on4.d();
        dVar.fromXml(strJ);
        qn4.d dVarS = dVar.s();
        return (dVarS == null || (fVarO = dVarS.o()) == null) ? i8Var.R : fVarO.k();
    }

    public String Ma(long j16, String str) throws JSONException {
        oh5.l lVar;
        if (str == null) {
            str = "";
        }
        i8 i8VarK = g0.U0.k(str, j16);
        if (i8VarK != null) {
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            e0 e0VarV2 = c2.ya().v2(i8VarK);
            t0 t0Var = (t0) n0.c(t0.class);
            v55.w wVarD = v55.t.f378974a.d(e0VarV2 != null ? e0VarV2.l() : false);
            String str2 = e0VarV2 != null ? e0VarV2.f66880e : null;
            String strBa = ((y40.b) t0Var).Ba(i8VarK, wVarD, str2 == null ? "" : str2, "", "");
            lVar = (oh5.l) ((HashMap) ((oh5.n) this.f316263r).getValue()).get(Integer.valueOf(strBa != null ? strBa.hashCode() : 0));
        } else {
            lVar = null;
        }
        if (lVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phash", wk5.n0.q0((String) lVar.f319907d).toString());
            jSONObject.put("pdqHash", wk5.n0.q0((String) lVar.f319908e).toString());
        } catch (Exception unused) {
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String string2 = wk5.n0.q0(string).toString();
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
        byte[] bytes = string2.getBytes(UTF_8);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        return Base64.encodeToString(bytes, 0);
    }

    public l30.a Na(String talker, long j16) {
        kotlin.jvm.internal.o.g(talker, "talker");
        return new y30.n(talker, j16);
    }

    public final HashMap Pa() {
        return (HashMap) ((oh5.n) this.f316260o).getValue();
    }

    public boolean Ra(String str) {
        if (str != null && i0.l(str, "@findermsg", false)) {
            return true;
        }
        if (str != null && i0.l(str, "@gamelifesess", false)) {
            return true;
        }
        if (str != null && i0.l(str, "@status", false)) {
            return true;
        }
        return str != null && i0.l(str, "@bizfansmsg", false);
    }

    public void Sa(k30.b taskListener) {
        kotlin.jvm.internal.o.g(taskListener, "taskListener");
        ((HashSet) ((oh5.n) this.f316258m).getValue()).remove(taskListener);
    }

    public kotlinx.coroutines.flow.j Ta(k30.g params) {
        kotlin.jvm.internal.o.g(params, "params");
        r rVar = (r) n0.c(r.class);
        ug0.f fVar = ug0.g.f372751e;
        kotlin.jvm.internal.o.d(rVar);
        x30.f fVar2 = (x30.f) fVar.a(rVar, x30.f.class);
        fVar2.getClass();
        h2 h2VarB = q2.b(1, 0, null, 6, null);
        us4.i.d((SequenceLifecycleScope) ((oh5.n) fVar2.f419712g).getValue(), null, new x30.e(params, fVar2, h2VarB, null), 1, null);
        return h2VarB;
    }

    public kotlinx.coroutines.flow.j cb(k30.g params, h30.l preBuildResultItem) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(preBuildResultItem, "preBuildResultItem");
        r rVar = (r) n0.c(r.class);
        kotlin.jvm.internal.o.d(rVar);
        if (!ug0.g.class.isAssignableFrom(x30.f.class)) {
            throw new IllegalArgumentException(rVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(rVar.getViewModel(), new ug0.e(rVar)).a(x30.f.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        x30.f fVar = (x30.f) ((ug0.g) c1VarA);
        if (qy1.d.g().c(new RepairerConfigSendingImgMarkFail()) == 1) {
            i73.h.f268044a.a(new g73.a(preBuildResultItem.f258664a, preBuildResultItem.f258667d));
        }
        h2 h2VarB = q2.b(1, 0, null, 6, null);
        us4.i.d((SequenceLifecycleScope) ((oh5.n) fVar.f419711f).getValue(), null, new x30.c(params, preBuildResultItem, h2VarB, null), 1, null);
        return h2VarB;
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(y30.m.class);
        set.add(x30.r.class);
        set.add(x30.f.class);
        set.add(w30.a.class);
        set.add(v30.e.class);
        set.add(q30.f.class);
        set.add(q30.h.class);
        set.add(p30.b.class);
        set.add(w30.c.class);
        set.add(s30.b.class);
        set.add(p30.d.class);
    }

    public void hb(i8 i8Var, int i16) {
        if (!g0.U0.h() && i8Var != null) {
            i8Var.R = i16;
            i8Var.f253154r = true;
        }
        StringBuilder sb6 = new StringBuilder("talker: ");
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(", msgId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", downloadControlType: ");
        sb6.append(i16);
        m2.j("MicroMsg.ImgUpload.MsgImgFeatureService", sb6.toString(), null);
    }

    public void lb(i8 i8Var, String str) {
        if (!g0.U0.h() && i8Var != null) {
            i8Var.Q = str;
            i8Var.f253154r = true;
        }
        StringBuilder sb6 = new StringBuilder("talker: ");
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(", msgId: ");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", expIdStr: ");
        sb6.append(str);
        m2.j("MicroMsg.ImgUpload.MsgImgFeatureService", sb6.toString(), null);
    }
}
