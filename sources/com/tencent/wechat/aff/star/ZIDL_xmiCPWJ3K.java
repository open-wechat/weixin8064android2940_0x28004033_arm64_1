package com.tencent.wechat.aff.star;

import a93.k;
import a93.q;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.dw;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.d0;
import ph5.g0;
import ph5.n0;
import ph5.p0;
import rg0.j1;
import rj1.f0;
import sj1.u;
import wq4.gx6;

/* loaded from: classes9.dex */
class ZIDL_xmiCPWJ3K {
    static {
        new AtomicLong(0L);
    }

    private void ZIDL_BX(Object obj, boolean z16) {
        d93.b bVarJ3;
        d93.b bVarJ32;
        k kVar = (k) ((c) obj);
        kVar.getClass();
        m2.j("MicroMsg.MultiTaskAffFsc", "insertByIdAsync result: " + z16, null);
        if (z16) {
            boolean z17 = kVar.f1784a;
            q qVar = kVar.f1787d;
            MultiTaskInfo multiTaskInfo = kVar.f1786c;
            if (z17 && kVar.f1785b) {
                if (multiTaskInfo == null || (bVarJ32 = qVar.J3()) == null) {
                    return;
                }
                d93.c cVar = d93.c.f209241g;
                String field_id = multiTaskInfo.field_id;
                o.f(field_id, "field_id");
                kt4.c cVar2 = new kt4.c(cVar, field_id, "MicroMsg.MultiTask.MultiTaskLiveStorage");
                cVar2.f294028d = multiTaskInfo;
                bVarJ32.C3().notify(cVar2);
                return;
            }
            if (multiTaskInfo == null || (bVarJ3 = qVar.J3()) == null) {
                return;
            }
            kt4.b bVar = kt4.b.f294020c;
            String field_id2 = multiTaskInfo.field_id;
            o.f(field_id2, "field_id");
            kt4.c cVar3 = new kt4.c(bVar, field_id2, "MicroMsg.MultiTask.MultiTaskLiveStorage");
            cVar3.f294028d = multiTaskInfo;
            bVarJ3.C3().notify(cVar3);
        }
    }

    private void ZIDL_CX(Object obj, boolean z16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_DX(Object obj, boolean z16) {
        ((a) obj).complete(z16);
    }

    private void ZIDL_FX(Object obj, byte[][] bArr) {
        ArrayList arrayListMmpbListUnSerializeFromBasic = ZidlUtil.mmpbListUnSerializeFromBasic(dw.f239420g, bArr);
        a93.j jVar = (a93.j) ((b) obj);
        jVar.getClass();
        q qVar = jVar.f1782a;
        d93.b bVarJ3 = qVar.J3();
        ArrayList arrayList = new ArrayList(bVarJ3 != null ? n0.Q0(bVarJ3.N3(null)) : p0.f327427d);
        o.d(arrayListMmpbListUnSerializeFromBasic);
        ArrayList arrayList2 = new ArrayList(d0.q(arrayListMmpbListUnSerializeFromBasic, 10));
        int i16 = 0;
        for (Object obj2 : arrayListMmpbListUnSerializeFromBasic) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            dw dwVar = (dw) obj2;
            o.d(dwVar);
            arrayList2.add(qVar.L3(i16, dwVar));
            i16 = i17;
        }
        ArrayList arrayList3 = new ArrayList(n0.Q0(arrayList2));
        m2.j("MicroMsg.MultiTaskAffFsc", "getAllStarData, allAffStarData size: " + arrayListMmpbListUnSerializeFromBasic.size() + ", localMultiTaskInfos size: " + arrayList.size(), null);
        arrayList.addAll(arrayList3);
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            MultiTaskInfo multiTaskInfo = (MultiTaskInfo) next;
            if (hashSet.add(multiTaskInfo.field_id + '_' + multiTaskInfo.field_type + '}')) {
                arrayList4.add(next);
            }
        }
        if (arrayList.size() > 1) {
            g0.t(arrayList, new a93.i());
        }
        r4 r4VarH = r4.H("multitask_data_config");
        if (!r4VarH.getBoolean("multitask_key_web", false)) {
            r4VarH.putBoolean("multitask_key_web", true);
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                MultiTaskInfo multiTaskInfo2 = (MultiTaskInfo) it5.next();
                if (multiTaskInfo2.field_type == 2) {
                    gx6 gx6Var = new gx6();
                    try {
                        gx6Var.parseFrom(multiTaskInfo2.field_data);
                    } catch (Exception unused) {
                    }
                    if (((f0) ((u) j1.s(u.class))).n(gx6Var.getString(1))) {
                        multiTaskInfo2.field_type = 26;
                        d93.b bVarJ32 = qVar.J3();
                        if (bVarJ32 != null) {
                            bVarJ32.L3(multiTaskInfo2);
                        }
                    }
                }
            }
        }
        c93.b bVar = jVar.f1783b;
        if (bVar != null) {
            bVar.a(arrayList);
        }
    }

    public native boolean ZIDL_A(long j16, String str);

    public native void ZIDL_BV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_CV(long j16, Object obj, long j17);

    public native void ZIDL_DV(long j16, Object obj, String str, int i16);

    public native byte[] ZIDL_E(long j16, String str, int i16);

    public native void ZIDL_FV(long j16, Object obj, long j17);

    public native boolean ZIDL_G(long j16);

    public native void ZIDL_xmiCPWJ3C(Object obj, String str, String str2);
}
