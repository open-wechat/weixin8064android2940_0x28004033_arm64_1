package com.tencent.mm.plugin.sns.storage;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.pa;
import java.util.Iterator;
import java.util.List;
import wq4.oh5;

/* loaded from: classes4.dex */
public class l2 extends pa {

    /* renamed from: t */
    public static final ht4.e0 f156315t = pa.initAutoDBInfo(l2.class);

    @Override // gl.pa, ht4.f0
    public void convertFrom(Cursor cursor) {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsTagInfo");
        super.convertFrom(cursor);
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsTagInfo");
    }

    @Override // gl.pa, ht4.f0
    public ht4.e0 getDBInfo() {
        SnsMethodCalculate.markStartTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsTagInfo");
        SnsMethodCalculate.markEndTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsTagInfo");
        return f156315t;
    }

    public void y0(List list) {
        SnsMethodCalculate.markStartTimeMs("setMemberList", "com.tencent.mm.plugin.sns.storage.SnsTagInfo");
        this.field_memberList = "";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.field_memberList += ((oh5) it.next()).f406577d + ",";
        }
        SnsMethodCalculate.markEndTimeMs("setMemberList", "com.tencent.mm.plugin.sns.storage.SnsTagInfo");
    }
}
