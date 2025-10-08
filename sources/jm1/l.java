package jm1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import oh5.f0;
import rg0.j1;
import wq4.b33;
import wq4.qr;

/* loaded from: classes4.dex */
public final class l implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final l f281039a = new l();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CgiGetCardEntranceStyle", "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            b33 b33Var = (b33) fVar.f66523d;
            m2.j("MicroMsg.CgiGetCardEntranceStyle", "retCode: %s", Integer.valueOf(b33Var.f395265d));
            if (b33Var.f395265d == 0) {
                boolean z16 = b33Var.f395267f;
                m2.j("MicroMsg.CgiGetCardEntranceStyle", "new version: %s, new version style: %s, trade area: %s, is_card_home_page_v2: %s", Boolean.valueOf(z16), Integer.valueOf(b33Var.f395268g), Integer.valueOf(b33Var.f395269h), Boolean.valueOf(b33Var.f395271m));
                j1.u().d().x(y2.USERINFO_CARD_ENTRANCE_SWITCH_INT_SYNC, Integer.valueOf(z16 ? 1 : 0));
                j1.u().d().x(y2.USERINFO_CARD_ENTRANCE_SHOW_SORT_INT_SYNC, Integer.valueOf(b33Var.f395268g));
                j1.u().d().x(y2.USERINFO_CARD_ENTRANCE_TRADE_AREA_INT_SYNC, Integer.valueOf(b33Var.f395269h));
                b33Var.f395271m = true;
                j1.u().d().x(y2.USERINFO_CARD_ENTRANCE_SWITCH_V2_BOOLEAN_SYNC, Boolean.valueOf(b33Var.f395271m));
                qr qrVar = b33Var.f395270i;
                if (qrVar != null) {
                    byte[] byteArray = qrVar.toByteArray();
                    kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
                    j1.u().d().x(y2.USERINFO_CARD_ENTRANCE_TRADE_AREA_INFO_STRING_SYNC, new String(byteArray, wk5.c.f393262c));
                }
            }
        }
        return f0.f319900a;
    }
}
