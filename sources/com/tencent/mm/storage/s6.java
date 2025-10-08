package com.tencent.mm.storage;

import android.content.Context;
import android.database.Cursor;
import java.util.List;
import nt0.kc;

/* loaded from: classes7.dex */
public class s6 extends ht4.l0 implements ht4.o0, s53.q {

    /* renamed from: g */
    public static final String[] f183774g = {ht4.l0.getCreateSQLs(q6.f183708y0, "fmessage_conversation")};

    /* renamed from: h */
    public static final String[] f183775h = {"CREATE INDEX IF NOT EXISTS  fmessageConversationTalkerIndex ON fmessage_conversation ( talker )", "CREATE INDEX IF NOT EXISTS  fmconversation_isnew_Index ON fmessage_conversation ( isNew )"};

    /* renamed from: d */
    public final ht4.i0 f183776d;

    /* renamed from: e */
    public final Context f183777e;

    /* renamed from: f */
    public final Runnable f183778f;

    public s6(ht4.i0 i0Var) {
        super(i0Var, q6.f183708y0, "fmessage_conversation", f183775h);
        this.f183778f = new r6(this);
        this.f183776d = i0Var;
        this.f183777e = com.tencent.mm.sdk.platformtools.a3.f181960a;
    }

    public q6 G0(String str) {
        q6 q6Var = null;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageConversationStorage", "get fail, encryptTalker is null", null);
            return null;
        }
        Cursor cursorA = this.f183776d.a("select * from fmessage_conversation  where encryptTalker=" + xu4.a0.q(str), null, 2);
        if (cursorA.moveToFirst()) {
            q6Var = new q6();
            q6Var.convertFrom(cursorA);
        }
        cursorA.close();
        return q6Var;
    }

    public q6 O0(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageConversationStorage", "get fail, talker is null", null);
            return null;
        }
        q6 q6Var = new q6();
        q6Var.field_talker = str;
        if (super.get(q6Var, new String[0])) {
            return q6Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FMessageConversationStorage", "get fail, maybe not exist, talker = ".concat(str), null);
        return null;
    }

    public int R0() {
        Cursor cursorA = this.f183776d.a(String.format("select count(*) from %s where %s = 1 and %s < 2", "fmessage_conversation", "isNew", "fmsgIsSend"), null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public int S0() {
        lt4.i0 i0Var = gl.a3.f248143y;
        lt4.a aVar = gl.a3.f248144z;
        lt4.d0 d0VarH = i0Var.h(aVar.h());
        lt4.u uVar = (lt4.u) gl.a3.B.i(1).d(new lt4.u0(aVar.z()));
        uVar.f(gl.a3.D.x(2));
        uVar.f(gl.a3.E.q(1));
        uVar.f(gl.a3.C.i(30));
        d0VarH.f300465d = uVar;
        lt4.g0 g0VarA = d0VarH.a();
        Cursor cursorJ = this.f183776d.j(g0VarA.f300524a, g0VarA.f300525b);
        int i16 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
        cursorJ.close();
        return i16;
    }

    public List d1(int i16) {
        lt4.d0 d0VarI = gl.a3.f248143y.i();
        lt4.u uVar = (lt4.u) gl.a3.B.i(1).d(new lt4.u0(gl.a3.f248144z.z()));
        uVar.f(gl.a3.D.x(2));
        uVar.f(gl.a3.E.q(1));
        uVar.f(gl.a3.C.i(30));
        d0VarI.f300465d = uVar;
        d0VarI.e(gl.a3.A.u());
        d0VarI.c(i16, 0);
        return d0VarI.a().k(this.f183776d, q6.class);
    }

    public boolean e1(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageConversationStorage", "unsetNew fail, talker is null", null);
            return false;
        }
        q6 q6VarO0 = O0(str);
        if (q6VarO0 == null || !str.equals(q6VarO0.field_talker)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageConversationStorage", "unsetNew fail, conversation does not exist, talker = ".concat(str), null);
            return false;
        }
        q6VarO0.field_fmsgIsHasShowSelfQRCode = 1;
        return super.update(q6VarO0, new String[0]);
    }

    public boolean g1(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageConversationStorage", "unsetNew fail, talker is null", null);
            return false;
        }
        q6 q6VarO0 = O0(str);
        if (q6VarO0 == null || !str.equals(q6VarO0.field_talker)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageConversationStorage", "unsetNew fail, conversation does not exist, talker = ".concat(str), null);
            return false;
        }
        q6VarO0.field_isNew = 0;
        q6VarO0.field_fmsgIsHasShowSelfQRCode = 1;
        return super.update(q6VarO0, new String[0]);
    }

    @Override // ht4.l0
    public Cursor getAll() {
        return this.f183776d.j("select * from fmessage_conversation  ORDER BY lastModifiedTime DESC", null);
    }

    @Override // ht4.l0
    public int getCount() {
        Cursor cursorA = this.f183776d.a("select count(*) from fmessage_conversation", null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public boolean m1(String str, int i16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageConversationStorage", "updateState fail, talker is null", null);
            return false;
        }
        q6 q6VarO0 = O0(str);
        if (q6VarO0 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FMessageConversationStorage", "updateState fail, get fail, talker = ".concat(str), null);
            return false;
        }
        if (i16 == q6VarO0.field_state) {
            return true;
        }
        q6VarO0.field_state = i16;
        q6VarO0.field_lastModifiedTime = kc.c();
        if (!super.update(q6VarO0, new String[0])) {
            return false;
        }
        doNotify(str);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04e8  */
    @Override // ht4.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNotifyChange(java.lang.String r20, ht4.u0 r21) {
        /*
            Method dump skipped, instructions count: 1299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.s6.onNotifyChange(java.lang.String, ht4.u0):void");
    }

    public boolean x0(long j16, String str) {
        String string;
        Long lValueOf = Long.valueOf(j16);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FMessageConversationStorage", "deleteByTalker rowId: %d, talker: %s, stack = %s", lValueOf, str, new com.tencent.mm.sdk.platformtools.c4());
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            StringBuilder sb6 = new StringBuilder("delete from fmessage_conversation where talker = '");
            com.tencent.mm.sdk.platformtools.x8.n(str);
            sb6.append(str);
            sb6.append("'");
            string = sb6.toString();
        } else {
            if (j16 <= 0) {
                return false;
            }
            string = "delete from fmessage_conversation where fmsgSysRowId = '" + j16 + "'";
        }
        if (!this.f183776d.i("fmessage_conversation", string)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FMessageConversationStorage", "deleteByTalker success, rowId: %d, talker: %s", Long.valueOf(j16), str);
        doNotify(str);
        return true;
    }
}
