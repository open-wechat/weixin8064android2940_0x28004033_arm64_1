package com.tencent.mm.modelimage;

import android.os.SystemClock;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import java.util.List;
import nt0.oa;

/* loaded from: classes7.dex */
public class p0 extends nt0.j implements com.tencent.mm.modelbase.i1 {
    @Override // nt0.j, com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
        o0 o0VarYa = c2.ya();
        i8 i8Var = r0Var.f66658a;
        e0 e0VarV2 = o0VarYa.v2(i8Var);
        if (e0VarV2 == null || e0VarV2.f66876a == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "deleteByMsg can't find correspond imgInfo", null);
            return;
        }
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.t.f378974a.d(e0VarV2.l()), e0VarV2.f66880e, "", "");
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar = v55.w.f378983h;
        String strBa2 = ((y40.b) t0Var).Ba(i8Var, wVar, e0VarV2.f66881f, "", "");
        String strBa3 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378986n, e0VarV2.f66885j, "", "");
        p53.t0 t0Var2 = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar2 = v55.w.f378984i;
        String strBa4 = ((y40.b) t0Var2).Ba(i8Var, wVar2, e0VarV2.f66882g, "", "");
        p53.t0 t0Var3 = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar3 = v55.w.f378985m;
        String strBa5 = ((y40.b) t0Var3).Ba(i8Var, wVar3, e0VarV2.f66882g, "", "");
        w6.h(strBa);
        w6.h(strBa2);
        w6.h(strBa3);
        w6.h(strBa4);
        w6.h(strBa5);
        w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378988p, e0VarV2.f66880e, "", ""));
        String strB = n0.b(i8Var.V0());
        String[] strArr = {"" + e0VarV2.f66876a};
        xu4.a0 a0Var = o0VarYa.f67020o;
        a0Var.delete(strB, "id=?", strArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "msgId:%s svrId:%s bigImgPath:%s midImgPath:%s hevcPath:%s thumbPath:%s hdThumbPath:%s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()), strBa, strBa2, strBa3, strBa4, strBa5);
        if (e0VarV2.j()) {
            e0 e0VarI2 = o0VarYa.i2(Long.valueOf(e0VarV2.f66894s));
            String strKa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ka(e0VarI2.f66880e, "", "", false);
            String strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.w.f378982g, e0VarI2.f66880e, "", "", false, false);
            String strBa6 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378987o, e0VarI2.f66885j, "", "");
            w6.h(strKa);
            w6.h(strCa);
            w6.h(strBa6);
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, wVar, e0VarI2.f66881f, "", ""));
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, wVar2, e0VarI2.f66882g, "", ""));
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, wVar3, e0VarI2.f66882g, "", ""));
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378989q, e0VarI2.f66880e, "", ""));
            a0Var.delete(n0.b(i8Var.V0()), "id=?", new String[]{"" + e0VarI2.f66876a});
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "deleteHdImg msgId:%s svrId:%s hdBigImgPath:%s hdHevcPath:%s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()), strKa, strBa6);
            k43.d dVar = k43.d.f286250a;
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            v40.a[] aVarArr = v40.a.f378199d;
            dVar.a(msgId, strV0, 1);
            dVar.a(i8Var.getMsgId(), i8Var.V0(), 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x046b  */
    @Override // nt0.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.storage.i8 b(com.tencent.mm.modelbase.p0 r31, java.lang.String r32, java.lang.String r33, java.lang.String r34) throws java.lang.IllegalAccessException, java.security.NoSuchAlgorithmException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 2028
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.p0.b(com.tencent.mm.modelbase.p0, java.lang.String, java.lang.String, java.lang.String):com.tencent.mm.storage.i8");
    }

    @Override // nt0.j, com.tencent.mm.modelbase.t0
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 p0Var) {
        com.tencent.mm.modelbase.q0 q0VarV5 = super.v5(p0Var);
        i8 i8Var = q0VarV5.f66650a;
        if (i8Var != null && i8Var.L2() && (i8Var.F & 4) != 4) {
            o30.w wVar = (o30.w) ((qr.y0) bv4.n0.c(qr.y0.class));
            wVar.getClass();
            i8 i8Var2 = q0VarV5.f66650a;
            if (i8Var2 != null) {
                g73.e eVar = new g73.e();
                oa.a(eVar, i8Var2);
                String strCa = wVar.Ca(eVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgDownload.MsgImgLoaderFeatureService", "loadMsgImgThumb imageKey:" + strCa + " source:ImgMsgExtension", null);
                List listK = ph5.c0.k(r30.a.class, r30.c.class, r30.g.class, r30.h.class, r30.k.class);
                oh5.l lVarFa = o30.w.Fa(wVar, eVar, false, 2, null);
                String str = (String) lVarFa.f319907d;
                String str2 = (String) lVarFa.f319908e;
                bv4.m mVarC = bv4.n0.c(p53.t0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                String strF7 = p53.t0.f7((p53.t0) mVarC, eVar, eVar.m(), false, true, 4, null);
                String strConcat = strF7.concat("hd");
                ct4.z zVar = new ct4.z();
                zVar.l("Common_ImageKey", strCa);
                zVar.l("Common_StartTimestamp", Long.valueOf(SystemClock.elapsedRealtime()));
                zVar.l("Common_ImageViewRefMap", o30.w.f316269m.a());
                zVar.l("key_thumb_path", str);
                zVar.l("key_hd_thumb_path", str2);
                zVar.l("key_write_thumb_path", strF7);
                zVar.l("key_write_hd_thumb_path", strConcat);
                zVar.l("key_msg_info", eVar);
                ((o30.w) bv4.n0.c(o30.w.class)).getClass();
                String bizName = "MsgImgLoader@" + (System.currentTimeMillis() % 4);
                kotlin.jvm.internal.o.g(bizName, "bizName");
                ct4.r rVar = new ct4.r(ph5.n0.V0(listK), zVar, bizName, null, true, 8, null);
                rVar.d();
                new WeakReference(rVar);
            }
        }
        return q0VarV5;
    }
}
