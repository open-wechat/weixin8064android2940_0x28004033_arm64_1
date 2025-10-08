package com.tencent.mm.storage;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class h2 extends ht4.y0 implements s53.o {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f183427e = {ht4.l0.getCreateSQLs(g2.f183403x, "ChatroomMsgSeq")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f183428f = {"CREATE INDEX IF NOT EXISTS  ChatroomMsgSeqTalkerIndex ON ChatroomMsgSeq ( username )"};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f183429d;

    public h2(xu4.a0 a0Var) {
        this.f183429d = a0Var;
        a0Var.i("ChatroomMsgSeq", f183428f[0]);
    }

    @Override // ht4.y0
    public boolean f() {
        return true;
    }

    public long g(String str) {
        return this.f183429d.delete("ChatroomMsgSeq", "username = ?", new String[]{str});
    }

    public boolean h() {
        long jDelete = this.f183429d.delete("ChatroomMsgSeq", "", null);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomMsgSeqStorage", "[deleteTable] result:" + jDelete + " table:ChatroomMsgSeq", null);
        return jDelete >= 0;
    }

    public g2 i(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMsgSeqStorage", "[getChatroomMsgSeq] username:%s", str);
        g2 g2Var = new g2();
        StringBuilder sb6 = new StringBuilder("select * from ChatroomMsgSeq where username = \"");
        String str2 = "" + str;
        com.tencent.mm.sdk.platformtools.x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        Cursor cursorA = this.f183429d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            return g2Var;
        }
        if (cursorA.moveToFirst()) {
            g2Var.convertFrom(cursorA);
        }
        cursorA.close();
        return g2Var;
    }

    public long j(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return -1L;
        }
        StringBuilder sb6 = new StringBuilder("select lastLocalCreateTime from ChatroomMsgSeq where username = \"");
        String str2 = "" + str;
        com.tencent.mm.sdk.platformtools.x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        Cursor cursorA = this.f183429d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMsgSeqStorage", "getLastLocalSeq failed " + str, null);
            return -2L;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return -3L;
        }
        long j16 = cursorA.getLong(0);
        cursorA.close();
        return j16;
    }

    public long k(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return -1L;
        }
        StringBuilder sb6 = new StringBuilder("select lastLocalSeq from ChatroomMsgSeq where username = \"");
        String str2 = "" + str;
        com.tencent.mm.sdk.platformtools.x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        Cursor cursorA = this.f183429d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMsgSeqStorage", "getLastLocalSeq failed " + str, null);
            return -2L;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return -3L;
        }
        long j16 = cursorA.getLong(0);
        cursorA.close();
        return j16;
    }

    public mn.d l(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMsgSeqStorage", "getSeqBlockInfo failed username is null!", null);
            return new mn.d();
        }
        StringBuilder sb6 = new StringBuilder("select seqBlockInfo from ChatroomMsgSeq where username = \"");
        String str2 = "" + str;
        com.tencent.mm.sdk.platformtools.x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        Cursor cursorA = this.f183429d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMsgSeqStorage", "getSeqBlockInfo failed " + str, null);
            return new mn.d();
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return new mn.d();
        }
        byte[] blob = cursorA.getBlob(0);
        if (com.tencent.mm.sdk.platformtools.x8.M0(blob)) {
            cursorA.close();
            return new mn.d();
        }
        mn.d dVar = new mn.d();
        try {
            dVar.parseFrom(blob);
        } catch (Exception unused) {
        }
        cursorA.close();
        return dVar;
    }

    public long m(g2 g2Var, boolean z16) {
        if (g2Var == null) {
            return -1L;
        }
        long jY = this.f183429d.y("ChatroomMsgSeq", gl.d4.COL_USERNAME, g2Var.convertTo(), false);
        if (jY >= 0) {
            s53.n nVar = new s53.n();
            nVar.f351971a = 4;
            nVar.f351972b = g2Var.field_username;
            nVar.f351973c = z16;
            b(4, this, nVar);
        }
        return jY;
    }

    public boolean n(String str) {
        StringBuilder sb6 = new StringBuilder("select count(*) from ChatroomMsgSeq where username = \"");
        String str2 = "" + str;
        com.tencent.mm.sdk.platformtools.x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        Cursor cursorA = this.f183429d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMsgSeqStorage", "getLastPushSeq failed " + str, null);
            return false;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return false;
        }
        long j16 = cursorA.getLong(0);
        cursorA.close();
        return j16 > 0;
    }

    public long o(g2 g2Var) {
        if (g2Var == null) {
            return -1L;
        }
        return this.f183429d.e("ChatroomMsgSeq", g2Var.convertTo(), "username = ?", new String[]{g2Var.field_username});
    }

    public boolean p(String str, long j16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("update ChatroomMsgSeq set lastPushCreateTime =  ");
        sb6.append(j16);
        sb6.append(" where username = \"");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("\"");
        return this.f183429d.i("ChatroomMsgSeq", sb6.toString());
    }

    public boolean q(String str, long j16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("update ChatroomMsgSeq set lastPushSeq =  ");
        sb6.append(j16);
        sb6.append(" where username = \"");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("\"");
        boolean zI = this.f183429d.i("ChatroomMsgSeq", sb6.toString());
        if (zI) {
            s53.n nVar = new s53.n();
            nVar.f351971a = 4;
            nVar.f351972b = str;
            b(2, this, nVar);
        }
        return zI;
    }
}
