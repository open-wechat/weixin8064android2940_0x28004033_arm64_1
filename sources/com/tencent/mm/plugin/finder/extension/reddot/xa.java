package com.tencent.mm.plugin.finder.extension.reddot;

import android.content.ContentValues;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.a14;
import wq4.pk2;
import wq4.t14;
import wq4.u50;

/* loaded from: classes9.dex */
public final class xa extends gl.t4 {
    public static final ht4.e0 P = gl.t4.initAutoDBInfo(xa.class);

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        vs4.c.a();
    }

    public static void E0(xa xaVar, ht4.l0 storage, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        xaVar.getClass();
        kotlin.jvm.internal.o.g(storage, "storage");
        ua uaVar = new ua(storage, xaVar);
        if (z16) {
            ah0.v.N("Finder.RedDotCtrInfo", new ta(uaVar));
        } else {
            uaVar.invoke();
        }
    }

    public static boolean G0(xa xaVar, String source, ht4.l0 storage, boolean z16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        xaVar.getClass();
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(storage, "storage");
        String str = xaVar.field_freqControlId;
        if (!(str == null || str.length() == 0)) {
            wa waVar = new wa(storage, xaVar.D0(), source, xaVar, System.currentTimeMillis());
            if (z16) {
                ah0.v.N("Finder.RedDotCtrInfo", new va(waVar));
                return true;
            }
            waVar.invoke();
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqCtrlInfo", xaVar.field_freqControlId + ' ' + xaVar.field_findTabRedDotPath + " is inValid", null);
        return false;
    }

    public final xa D0() {
        Object objM311constructorimpl;
        xa xaVar = new xa();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(convertTo());
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        ContentValues contentValuesConvertTo = (ContentValues) objM311constructorimpl;
        if (contentValuesConvertTo == null) {
            contentValuesConvertTo = convertTo();
        }
        xaVar.convertFrom(contentValuesConvertTo, true);
        String str = xaVar.field_freqControlId;
        if (!(!(str == null || str.length() == 0))) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqCtrlInfo", "[cloneInstance] error! " + this.field_freqControlId + ' ' + this.field_findTabRedDotPath, null);
            ah0.z.a(np2.b.f313277b, "FreqCtrInfoCloneFail", false, null, null, false, false, new sa(this), 60, null);
        }
        return xaVar;
    }

    public final boolean F0(pk2 freqConfig) {
        kotlin.jvm.internal.o.g(freqConfig, "freqConfig");
        oh5.o oVarB = z9.b(freqConfig, this);
        return oVarB != null && ((Number) oVarB.f319916e).intValue() < ((u50) oVarB.f319917f).getInteger(1);
    }

    @Override // gl.t4, ht4.f0
    public ht4.e0 getDBInfo() {
        return P;
    }

    public String toString() {
        if (this.field_isBusinessTypeBanModel) {
            return "[" + this.field_freqControlId + ',' + this.field_businessTypeBanModel.getList(1) + ",index=" + this.field_businessTypeBanModel.getInteger(0) + ']';
        }
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(this.field_freqControlId);
        sb6.append(',');
        sb6.append(this.field_findTabRedDotPath);
        sb6.append(":(");
        a14 a14Var = this.field_exposeCnt;
        sb6.append(a14Var != null ? Integer.valueOf(a14Var.getInteger(0)) : null);
        sb6.append(',');
        a14 a14Var2 = this.field_banCnt;
        sb6.append(a14Var2 != null ? Integer.valueOf(a14Var2.getInteger(0)) : null);
        sb6.append("),");
        sb6.append(this.field_businessType);
        sb6.append(",exposeCnt=");
        a14 a14Var3 = this.field_exposeCnt;
        sb6.append(a14Var3 != null ? Integer.valueOf(a14Var3.getInteger(0)) : null);
        sb6.append(" remain_expose=");
        sb6.append(this.field_exposeCnt.getInteger(3));
        sb6.append(",banCnt=");
        a14 a14Var4 = this.field_banCnt;
        sb6.append(a14Var4 != null ? Integer.valueOf(a14Var4.getInteger(0)) : null);
        sb6.append("(acc:");
        a14 a14Var5 = this.field_banCnt;
        sb6.append(a14Var5 != null ? Integer.valueOf(a14Var5.getInteger(1)) : null);
        sb6.append(") remain_ban=");
        a14 a14Var6 = this.field_banCnt;
        sb6.append(a14Var6 != null ? Integer.valueOf(a14Var6.getInteger(3)) : null);
        sb6.append(",accExpST=");
        sb6.append(this.field_accRedDotExpStartTime);
        sb6.append(",exposeCntLimit=");
        sb6.append(this.field_exposeCntLimit);
        sb6.append(',');
        sb6.append(this.field_exposeCntStrategy);
        sb6.append(']');
        return sb6.toString();
    }

    public final boolean y0(String removePath) {
        t14 t14Var;
        String str;
        kotlin.jvm.internal.o.g(removePath, "removePath");
        t14 t14Var2 = this.field_businessTypeBanModel;
        LinkedList list = t14Var2 != null ? t14Var2.getList(1) : null;
        if ((list == null || list.isEmpty()) || (t14Var = this.field_businessTypeBanModel) == null) {
            return false;
        }
        if (t14Var.getInteger(0) < 0 || t14Var.getInteger(0) >= t14Var.getList(1).size()) {
            LinkedList list2 = t14Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getBanPathList(...)");
            str = (String) ph5.n0.X(list2);
            if (str == null) {
                str = "";
            }
        } else {
            str = (String) t14Var.getList(1).get(t14Var.getInteger(0));
        }
        LinkedList list3 = t14Var.getList(1);
        if (list3 != null) {
            list3.remove(removePath);
        }
        LinkedList list4 = t14Var.getList(1);
        int size = list4 != null ? list4.size() : 0;
        if (size <= 0) {
            t14Var.set(0, 0);
        } else if (kotlin.jvm.internal.o.b(str, removePath)) {
            t14Var.set(0, Integer.valueOf(t14Var.getInteger(0) % size));
        } else {
            LinkedList list5 = t14Var.getList(1);
            kotlin.jvm.internal.o.f(list5, "getBanPathList(...)");
            Iterator it = list5.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (kotlin.jvm.internal.o.b((String) it.next(), str)) {
                    break;
                }
                i16++;
            }
            if (i16 < 0) {
                i16 = 0;
            }
            t14Var.set(0, Integer.valueOf(i16));
        }
        return true;
    }
}
