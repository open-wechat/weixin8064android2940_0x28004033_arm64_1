package com.tencent.mm.ui.chatting.component;

import android.database.Cursor;
import com.tencent.mm.autogen.mmdata.rpt.MuteRoomStayTimeStruct;

/* loaded from: classes7.dex */
public class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f187161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f187162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f187163f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f187164g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d6 f187165h;

    public c6(d6 d6Var, String str, int i16, int i17, int i18, int i19) {
        this.f187165h = d6Var;
        this.f187161d = str;
        this.f187162e = i16;
        this.f187163f = i18;
        this.f187164g = i19;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        String str = this.f187161d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        int iAa = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str);
        s53.e0 e0VarV = nt0.n8.b().v();
        d6 d6Var = this.f187165h;
        long j16 = d6Var.f187236r;
        long j17 = d6Var.f187237s;
        com.tencent.mm.storage.k8 k8Var = (com.tencent.mm.storage.k8) e0VarV;
        k8Var.getClass();
        if (j17 < j16) {
            j16 = j17;
            j17 = j16;
        }
        int i17 = 0;
        Cursor cursorA = k8Var.f183579r.a("SELECT * FROM " + k8Var.ya(str) + " WHERE" + k8Var.Ba(str) + "AND createTime >= " + j16 + " AND createTime <= " + j17, null, 0);
        if (cursorA == null || !cursorA.moveToFirst()) {
            i16 = 0;
        } else {
            com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
            i16 = 0;
            do {
                i8Var.convertFrom(cursorA);
                if (i8Var.J0() == 1) {
                    i16++;
                } else {
                    i17++;
                }
            } while (cursorA.moveToNext());
        }
        if (cursorA != null) {
            cursorA.close();
        }
        d6Var.f186947d.getClass();
        MuteRoomStayTimeStruct muteRoomStayTimeStruct = new MuteRoomStayTimeStruct();
        muteRoomStayTimeStruct.f56528d = muteRoomStayTimeStruct.b("ChatRoomID", str, true);
        muteRoomStayTimeStruct.f56529e = d6Var.f187237s - d6Var.f187236r;
        muteRoomStayTimeStruct.f56530f = iAa;
        int i18 = d6Var.f187238t;
        muteRoomStayTimeStruct.f56531g = i17 + i18;
        muteRoomStayTimeStruct.f56532h = i16;
        muteRoomStayTimeStruct.f56533i = i18;
        muteRoomStayTimeStruct.f56534j = this.f187162e;
        muteRoomStayTimeStruct.f56535k = this.f187164g;
        String str2 = d6Var.f186947d.f315270r;
        if (str2 == null) {
            str2 = "";
        }
        muteRoomStayTimeStruct.f56536l = muteRoomStayTimeStruct.b("SessionId", str2, true);
        muteRoomStayTimeStruct.f56537m = d6Var.f187227f;
        muteRoomStayTimeStruct.f56538n = this.f187163f;
        muteRoomStayTimeStruct.f56539o = d6Var.f187240v;
        ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
        muteRoomStayTimeStruct.f56540p = nt0.s1.y(str) ? 1L : 0L;
        muteRoomStayTimeStruct.f56542r = muteRoomStayTimeStruct.b("RedWord", d6Var.f187241w, true);
        muteRoomStayTimeStruct.k();
    }
}
