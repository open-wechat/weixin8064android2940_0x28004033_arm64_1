package com.tencent.mm.plugin.sns.storage;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.oa;

/* loaded from: classes4.dex */
public class e2 extends oa {

    /* renamed from: w */
    public static final ht4.e0 f156249w = oa.initAutoDBInfo(e2.class);

    /* renamed from: v */
    public int f156250v;

    @Override // gl.oa, ht4.f0
    public void convertFrom(Cursor cursor) throws Exception {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsKvReport");
        try {
            super.convertFrom(cursor);
            this.f156250v = (int) this.systemRowid;
            SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsKvReport");
        } catch (Exception e16) {
            String message = e16.getMessage();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsKvReport", "error " + message, null);
            if (message != null && message.contains("Unable to convert")) {
                r1 r1VarQb = l4.Qb();
                r1VarQb.getClass();
                SnsMethodCalculate.markStartTimeMs("droptable", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
                r1VarQb.f156381d.i("SnsComment", "DROP TABLE SnsComment");
                SnsMethodCalculate.markEndTimeMs("droptable", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            }
            try {
                SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsKvReport");
                throw e16;
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsKvReport", e17, "", new Object[0]);
            }
        }
    }

    @Override // gl.oa, ht4.f0
    public ht4.e0 getDBInfo() {
        SnsMethodCalculate.markStartTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsKvReport");
        SnsMethodCalculate.markEndTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsKvReport");
        return f156249w;
    }
}
