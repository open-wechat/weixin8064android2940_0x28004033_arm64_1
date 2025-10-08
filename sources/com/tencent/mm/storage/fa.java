package com.tencent.mm.storage;

import android.database.Cursor;

/* loaded from: classes4.dex */
public class fa extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f183398e = {ht4.l0.getCreateSQLs(ea.f183363r, "VoiceTransText")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f183399d;

    public fa(ht4.i0 i0Var) {
        super(i0Var, ea.f183363r, "VoiceTransText", null);
        this.f183399d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(ht4.f0 f0Var) {
        ea eaVar = (ea) f0Var;
        if (eaVar == null) {
            return false;
        }
        return this.f183399d.d("VoiceTransText", "msgId", eaVar.convertTo()) >= 0;
    }

    public ea x0(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        ea eaVar = new ea();
        Cursor cursorK = this.f183399d.k("VoiceTransText", null, "cmsgId=?", new String[]{"" + str}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            eaVar.convertFrom(cursorK);
        }
        cursorK.close();
        return eaVar;
    }
}
