package com.tencent.mm.plugin.sns.storage;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;

/* loaded from: classes4.dex */
public class x1 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f156435e = {ht4.l0.getCreateSQLs(w1.f156424t, "snsDraft")};

    /* renamed from: f, reason: collision with root package name */
    public static final String f156436f = " (snsDraft.extFlag & 2 != 0 ) ";

    /* renamed from: g, reason: collision with root package name */
    public static final String f156437g = " order by snsDraft.timestamp desc";

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f156438d;

    public x1(ht4.i0 i0Var) {
        super(i0Var, w1.f156424t, "snsDraft", null);
        this.f156438d = i0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsDraftStorage", "createDraftStorage " + i0Var + "  " + Thread.currentThread().getId(), null);
    }

    public void G0(int i16) {
        w1 w1Var;
        SnsMethodCalculate.markStartTimeMs("genSentDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
        Cursor cursorA = this.f156438d.a("select *,rowid from snsDraft  where " + f156436f + f156437g + " limit 1", null, 2);
        try {
            if (cursorA.moveToFirst()) {
                w1Var = new w1();
                w1Var.convertFrom(cursorA);
            } else {
                w1Var = null;
            }
            cursorA.close();
            if (w1Var != null) {
                R0("draft_sent_" + i16, w1Var.field_draft, 0);
                R0(w1Var.field_key, null, 0);
            }
            SnsMethodCalculate.markEndTimeMs("genSentDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
        } catch (Throwable th6) {
            cursorA.close();
            SnsMethodCalculate.markEndTimeMs("genSentDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
            throw th6;
        }
    }

    public w1 O0(String str) {
        SnsMethodCalculate.markStartTimeMs("readDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
        w1 w1Var = new w1();
        Cursor cursorA = this.f156438d.a("select *,rowid from snsDraft  where snsDraft.key='" + str + "' limit 1", null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            SnsMethodCalculate.markEndTimeMs("readDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
            return null;
        }
        w1Var.convertFrom(cursorA);
        cursorA.close();
        Object[] objArr = new Object[2];
        objArr[0] = str;
        byte[] bArr = w1Var.field_draft;
        objArr[1] = bArr != null ? Integer.valueOf(bArr.length) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsDraftStorage", "readDraft: %s, %s", objArr);
        SnsMethodCalculate.markEndTimeMs("readDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
        return w1Var;
    }

    public void R0(String str, byte[] bArr, int i16) {
        SnsMethodCalculate.markStartTimeMs("writeDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = bArr == null ? null : Integer.valueOf(bArr.length);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsDraftStorage", "writeDraft: %s, %s", objArr);
        w1 w1Var = new w1();
        w1Var.field_key = str;
        w1Var.field_timestamp = System.currentTimeMillis();
        w1Var.field_draft = bArr;
        w1Var.field_extFlag = i16;
        super.replace(w1Var);
        SnsMethodCalculate.markEndTimeMs("writeDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
    }

    public void x0(boolean z16) {
        String str;
        SnsMethodCalculate.markStartTimeMs("checkOldDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
        if (z16) {
            rg0.j1.i();
            str = (String) rg0.j1.u().d().m(y2.USERINFO_SNS_OPEN_UPLOAD_NEWTEXT_DRAFT_STRING_SYNC, null);
        } else {
            rg0.j1.i();
            str = (String) rg0.j1.u().d().m(y2.USERINFO_SNS_OPEN_UPLOAD_DRAFT_MEDIA_STRING_SYNC, null);
        }
        if (!x8.K0(str)) {
            byte[] bArrC = vc5.e.c(str);
            if (!x8.M0(bArrC)) {
                if (z16) {
                    rg0.j1.i();
                    rg0.j1.u().d().x(y2.USERINFO_SNS_OPEN_UPLOAD_NEWTEXT_DRAFT_STRING_SYNC, "");
                    R0("draft_text", bArrC, 0);
                } else {
                    rg0.j1.i();
                    rg0.j1.u().d().x(y2.USERINFO_SNS_OPEN_UPLOAD_DRAFT_MEDIA_STRING_SYNC, "");
                    R0("draft_normal", bArrC, 0);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkOldDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
    }
}
