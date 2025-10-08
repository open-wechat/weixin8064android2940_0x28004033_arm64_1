package com.tencent.mm.plugin.sns.storage;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.sy5;

/* loaded from: classes4.dex */
public class o2 extends ht4.l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f156351f = {"CREATE INDEX IF NOT EXISTS snsWsFoldGroupIdIndex ON SnsWsFoldGroupDetail ( groupId )"};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f156352g = {ht4.l0.getCreateSQLs(n2.f156346r, "SnsWsFoldGroupDetail")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f156353d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f156354e;

    public o2(ht4.i0 i0Var) {
        super(i0Var, l2.f156315t, "SnsWsFoldGroupDetail", f156351f);
        this.f156354e = new HashMap();
        this.f156353d = i0Var;
    }

    public boolean G0(n2 n2Var) {
        SnsMethodCalculate.markStartTimeMs("insertWsFoldDetail", "com.tencent.mm.plugin.sns.storage.SnsWsFoldDetailStorage");
        boolean z16 = this.f156353d.d("SnsWsFoldGroupDetail", "groupId", n2Var.convertTo()) > 0;
        try {
            sy5 sy5Var = new sy5();
            LinkedList linkedList = sy5Var.f410291d;
            sy5Var.parseFrom(n2Var.field_groupStrcut);
            if (!x8.L0(linkedList)) {
                ((HashMap) this.f156354e).put(Long.valueOf(n2Var.field_groupId), linkedList);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsWsFoldDetailStorage", "parse SnsWsGroupStruct fail:%s", e16.getMessage());
        }
        SnsMethodCalculate.markEndTimeMs("insertWsFoldDetail", "com.tencent.mm.plugin.sns.storage.SnsWsFoldDetailStorage");
        return z16;
    }

    public boolean O0(long j16) {
        SnsMethodCalculate.markStartTimeMs("removeByGroupId", "com.tencent.mm.plugin.sns.storage.SnsWsFoldDetailStorage");
        int iDelete = this.f156353d.delete("SnsWsFoldGroupDetail", "groupId=?", new String[]{"" + j16});
        ((HashMap) this.f156354e).remove(Long.valueOf(j16));
        boolean z16 = iDelete > 0;
        SnsMethodCalculate.markEndTimeMs("removeByGroupId", "com.tencent.mm.plugin.sns.storage.SnsWsFoldDetailStorage");
        return z16;
    }

    public n2 x0(long j16) {
        SnsMethodCalculate.markStartTimeMs("getWsFoldDetailByGroupId", "com.tencent.mm.plugin.sns.storage.SnsWsFoldDetailStorage");
        n2 n2Var = null;
        Cursor cursorA = this.f156353d.a("select *,rowid from SnsWsFoldGroupDetail  where SnsWsFoldGroupDetail.groupId=" + j16, null, 2);
        if (cursorA != null) {
            if (cursorA.moveToNext()) {
                n2 n2Var2 = new n2();
                n2Var2.convertFrom(cursorA);
                n2Var = n2Var2;
            }
            cursorA.close();
        }
        SnsMethodCalculate.markEndTimeMs("getWsFoldDetailByGroupId", "com.tencent.mm.plugin.sns.storage.SnsWsFoldDetailStorage");
        return n2Var;
    }
}
