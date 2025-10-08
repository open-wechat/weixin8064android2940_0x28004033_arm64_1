package com.tencent.mm.plugin.sns.storage;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class m2 extends ht4.l0 implements cw3.m0 {

    /* renamed from: e */
    public static final String[] f156325e = {ht4.l0.getCreateSQLs(l2.f156315t, "snsTagInfo2")};

    /* renamed from: d */
    public final ht4.i0 f156326d;

    public m2(ht4.i0 i0Var) {
        super(i0Var, l2.f156315t, "snsTagInfo2", null);
        this.f156326d = i0Var;
    }

    public List G0() {
        SnsMethodCalculate.markStartTimeMs("getAllId", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        Cursor cursorK = this.f156326d.k("snsTagInfo2", new String[]{"tagId"}, null, null, null, null, null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorK.moveToNext()) {
            arrayList.add(Long.valueOf(cursorK.getLong(0)));
        }
        cursorK.close();
        SnsMethodCalculate.markEndTimeMs("getAllId", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        return arrayList;
    }

    public l2 O0(long j16) {
        SnsMethodCalculate.markStartTimeMs("getBySnsTagId", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        SnsMethodCalculate.markStartTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        SnsMethodCalculate.markEndTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        Cursor cursorA = this.f156326d.a("select *, rowid from snsTagInfo2 where tagId = ? ", new String[]{"" + j16}, 2);
        l2 l2Var = new l2();
        if (cursorA.moveToFirst()) {
            l2Var.convertFrom(cursorA);
        }
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("getBySnsTagId", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        return l2Var;
    }

    public Cursor R0() {
        SnsMethodCalculate.markStartTimeMs("getCursor", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        SnsMethodCalculate.markStartTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        SnsMethodCalculate.markEndTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        Cursor cursorJ = this.f156326d.j("select *, rowid from snsTagInfo2 where tagId > 5", null);
        SnsMethodCalculate.markEndTimeMs("getCursor", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        return cursorJ;
    }

    public List S0(long j16) {
        SnsMethodCalculate.markStartTimeMs("getMembersBySnsTagId", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        l2 l2VarO0 = O0(j16);
        String str = l2VarO0.field_memberList;
        if (str == null || str.equals("")) {
            ArrayList arrayList = new ArrayList();
            SnsMethodCalculate.markEndTimeMs("getMembersBySnsTagId", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
            return arrayList;
        }
        ArrayList arrayListP1 = x8.P1(l2VarO0.field_memberList.split(","));
        SnsMethodCalculate.markEndTimeMs("getMembersBySnsTagId", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        return arrayListP1;
    }

    public boolean d1(String str, long j16) {
        SnsMethodCalculate.markStartTimeMs("isInTagList", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        l2 l2VarO0 = O0(j16);
        if (x8.K0(l2VarO0.field_memberList)) {
            SnsMethodCalculate.markEndTimeMs("isInTagList", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
            return false;
        }
        boolean zContains = x8.P1(l2VarO0.field_memberList.split(",")).contains(str);
        SnsMethodCalculate.markEndTimeMs("isInTagList", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        return zContains;
    }

    public boolean e1(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("isTagNameExist", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        StringBuilder sb6 = new StringBuilder("select tagId, tagName, count, rowid from snsTagInfo2 where tagId > 5 AND  tagName  =\"");
        SnsMethodCalculate.markStartTimeMs("getBirefSelect", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        SnsMethodCalculate.markEndTimeMs("getBirefSelect", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        x8.n(str);
        sb6.append(str);
        sb6.append("\" AND  tagId != ");
        sb6.append(j16);
        Cursor cursorA = this.f156326d.a(sb6.toString(), null, 2);
        boolean zMoveToFirst = cursorA.moveToFirst();
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("isTagNameExist", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        return zMoveToFirst;
    }

    public boolean g1(l2 l2Var) {
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        long j16 = l2Var.field_tagId;
        if (j16 == 0) {
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("isTagIdExist", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        SnsMethodCalculate.markStartTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        SnsMethodCalculate.markEndTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        Cursor cursorA = this.f156326d.a("select *, rowid from snsTagInfo2 where tagId = ? ", new String[]{"" + j16}, 2);
        boolean zMoveToFirst = cursorA.moveToFirst();
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("isTagIdExist", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        if (zMoveToFirst) {
            super.replace(l2Var);
        } else {
            super.insert(l2Var);
        }
        doNotify(l2Var.field_tagId + "", 0, l2Var);
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        return true;
    }

    @Override // ht4.l0
    public /* bridge */ /* synthetic */ boolean replace(ht4.f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        boolean zG1 = g1((l2) f0Var);
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        return zG1;
    }

    public int x0(long j16) {
        SnsMethodCalculate.markStartTimeMs("delBySnsTagId", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        int iDelete = this.f156326d.delete("snsTagInfo2", " tagId = ? ", new String[]{"" + j16});
        SnsMethodCalculate.markEndTimeMs("delBySnsTagId", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
        return iDelete;
    }
}
