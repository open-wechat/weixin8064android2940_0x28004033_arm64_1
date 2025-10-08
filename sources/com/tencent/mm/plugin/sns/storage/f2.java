package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.oa;
import java.util.LinkedList;
import wq4.jw5;
import wq4.zt3;

/* loaded from: classes4.dex */
public class f2 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f156256e = {ht4.l0.getCreateSQLs(e2.f156249w, "SnsReportKv")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f156257d;

    public f2(ht4.i0 i0Var) {
        super(i0Var, e2.f156249w, "SnsReportKv", oa.f251554m);
        this.f156257d = i0Var;
    }

    public final int G0(jw5 jw5Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("addKvImpl", "com.tencent.mm.plugin.sns.storage.SnsKvReportStg");
        try {
            byte[] byteArray = jw5Var.toByteArray();
            e2 e2Var = new e2();
            e2Var.field_value = byteArray;
            e2Var.field_logtime = System.currentTimeMillis();
            e2Var.field_logsize = i16;
            e2Var.field_offset = 0;
            int iC = (int) this.f156257d.c("SnsReportKv", "", e2Var.convertTo());
            SnsMethodCalculate.markEndTimeMs("addKvImpl", "com.tencent.mm.plugin.sns.storage.SnsKvReportStg");
            return iC;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("addKvImpl", "com.tencent.mm.plugin.sns.storage.SnsKvReportStg");
            return 0;
        }
    }

    public int x0(jw5 jw5Var) {
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("addKv", "com.tencent.mm.plugin.sns.storage.SnsKvReportStg");
        jw5 jw5Var2 = new jw5();
        int i16 = 0;
        int length = 0;
        int i17 = 0;
        while (true) {
            int size = jw5Var.f402731d.size();
            linkedList = jw5Var2.f402731d;
            if (i16 >= size) {
                break;
            }
            zt3 zt3Var = (zt3) jw5Var.f402731d.get(i16);
            byte[] bArr = zt3Var.f416366e.f181696a;
            if (bArr.length + length > 51200) {
                G0(jw5Var2, length);
                i17++;
                linkedList.clear();
                length = 0;
            } else {
                length += bArr.length;
                linkedList.add(zt3Var);
            }
            i16++;
        }
        if (linkedList.size() > 0) {
            i17++;
            G0(jw5Var2, length);
        }
        SnsMethodCalculate.markEndTimeMs("addKv", "com.tencent.mm.plugin.sns.storage.SnsKvReportStg");
        return i17;
    }
}
