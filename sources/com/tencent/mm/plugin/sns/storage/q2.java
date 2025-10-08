package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.model.j4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q2 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f156369e = {ht4.l0.getCreateSQLs(p2.f156364t, "SnsWsFoldGroup")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f156370d;

    public q2(ht4.i0 i0Var) {
        super(i0Var, l2.f156315t, "SnsWsFoldGroup", null);
        this.f156370d = i0Var;
    }

    public boolean x0(p2 p2Var) {
        SnsMethodCalculate.markStartTimeMs("insertWsFoldGroup", "com.tencent.mm.plugin.sns.storage.SnsWsFoldGroupStorage");
        if (p2Var.field_size >= j4.i()) {
            p2Var.field_state = 1;
        }
        boolean z16 = this.f156370d.d("SnsWsFoldGroup", "bottom", p2Var.convertTo()) > 0;
        SnsMethodCalculate.markEndTimeMs("insertWsFoldGroup", "com.tencent.mm.plugin.sns.storage.SnsWsFoldGroupStorage");
        return z16;
    }
}
