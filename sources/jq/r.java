package jq;

import com.tencent.mm.autogen.events.RefreshSmileyPanelEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.d4;
import com.tencent.mm.storage.r4;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f281993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f281994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, y2 y2Var) {
        super(2);
        this.f281993d = tVar;
        this.f281994e = y2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        ArrayList arrayList = (ArrayList) r4.f().c().i2(0);
        int size = arrayList.size();
        t tVar = this.f281993d;
        if (size > 0) {
            tVar.getClass();
            m2.j("MicroMsg.EmojiSyncFetchList", "try to sync emoji downloadList:%d", Integer.valueOf(arrayList.size()));
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            int i16 = tVar.f282001a;
            g0Var.c(11595, 2, Integer.valueOf(i16));
            if (w4.y(a3.f181960a)) {
                g0Var.c(11595, 3, Integer.valueOf(i16));
            }
        } else {
            j1.u().d().x(this.f281994e, Boolean.FALSE);
            tVar.getClass();
            m2.j("MicroMsg.EmojiSyncFetchList", "no things need to download.", null);
        }
        if (tVar.f282001a == 1) {
            bq.t.g().m(true);
            k0.f281943q.a(false).b(true);
        } else {
            bq.t.g().n(true);
            bq.t.g().l(true);
            k0.f281943q.b(false).b(true);
        }
        bq.v.f17352a.a(true);
        new RefreshSmileyPanelEvent().e();
        if (tVar.f282002b != null) {
            d4.f183316j.g();
        }
        return oh5.f0.f319900a;
    }
}
