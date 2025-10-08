package com.tencent.mm.plugin.sns.storage;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.ea;

/* loaded from: classes4.dex */
public class q1 extends ea implements Cloneable {
    public static final ht4.e0 T = ea.initAutoDBInfo(q1.class);
    public int S;

    public void D0() {
        SnsMethodCalculate.markStartTimeMs("setCommentDelFlag", "com.tencent.mm.plugin.sns.storage.SnsComment");
        this.field_commentflag |= 1;
        SnsMethodCalculate.markEndTimeMs("setCommentDelFlag", "com.tencent.mm.plugin.sns.storage.SnsComment");
    }

    public /* bridge */ /* synthetic */ Object clone() {
        SnsMethodCalculate.markStartTimeMs("clone", "com.tencent.mm.plugin.sns.storage.SnsComment");
        q1 q1VarY0 = y0();
        SnsMethodCalculate.markEndTimeMs("clone", "com.tencent.mm.plugin.sns.storage.SnsComment");
        return q1VarY0;
    }

    @Override // gl.ea, ht4.f0
    public void convertFrom(Cursor cursor) throws Exception {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsComment");
        try {
            super.convertFrom(cursor);
            this.S = (int) this.systemRowid;
            SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsComment");
        } catch (Exception e16) {
            String message = e16.getMessage();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsComment", "error " + message, null);
            if (message != null && message.contains("Unable to convert")) {
                r1 r1VarQb = l4.Qb();
                r1VarQb.getClass();
                SnsMethodCalculate.markStartTimeMs("droptable", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
                r1VarQb.f156381d.i("SnsComment", "DROP TABLE SnsComment");
                SnsMethodCalculate.markEndTimeMs("droptable", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            }
            try {
                SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsComment");
                throw e16;
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsComment", e17, "", new Object[0]);
            }
        }
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.storage.SnsComment");
        if (!(obj instanceof q1)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.SnsComment");
            return false;
        }
        long j16 = this.field_commentSvrID;
        if (j16 > 0) {
            boolean z16 = j16 == ((q1) obj).field_commentSvrID;
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.SnsComment");
            return z16;
        }
        boolean zEquals = super.equals(obj);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.SnsComment");
        return zEquals;
    }

    @Override // gl.ea, ht4.f0
    public ht4.e0 getDBInfo() {
        SnsMethodCalculate.markStartTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsComment");
        SnsMethodCalculate.markEndTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsComment");
        return T;
    }

    public q1 y0() {
        q1 q1Var;
        SnsMethodCalculate.markStartTimeMs("clone", "com.tencent.mm.plugin.sns.storage.SnsComment");
        try {
            q1Var = (q1) super.clone();
        } catch (CloneNotSupportedException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsComment", "snscomment clone error", null);
            q1Var = null;
        }
        SnsMethodCalculate.markEndTimeMs("clone", "com.tencent.mm.plugin.sns.storage.SnsComment");
        return q1Var;
    }
}
