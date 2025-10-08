package n52;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.storage.y2;
import di5.l;
import gf5.xk;
import kotlin.Result;
import kotlin.jvm.internal.o;
import mz.m;
import nz.r;
import pp2.xa;
import rg0.j1;
import tw4.u7;
import wq4.ns0;

/* loaded from: classes.dex */
public final class d implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f308927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f308928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f308929f;

    public d(long j16, e eVar, l lVar) {
        this.f308927d = j16;
        this.f308928e = eVar;
        this.f308929f = lVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        xk req = (xk) obj;
        o.g(req, "req");
        o.g(ret, "ret");
        int i16 = req.f246156d;
        int i17 = (int) this.f308927d;
        l lVar = this.f308929f;
        if (i16 != i17) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
            return;
        }
        if (i16 == 5 || i16 == 2) {
            String str = i16 == 5 ? "person_recent_page_close_clear_pop_close" : "person_recent_page_close_pop_close";
            z3 z3Var = z3.f97244a;
            ((m) ((r) n0.c(r.class))).getClass();
            z3Var.b("354", fx1.b.c(), str, "");
            j1.u().d().x(y2.USERINFO_LIVE_RECENT_WATCH_SETTING_BOOLEAN_SYNC, Boolean.FALSE);
            Context context = this.f308928e.f308930d;
            u7.h(context, context.getResources().getString(R.string.mao));
        }
        Result.Companion companion2 = Result.INSTANCE;
        lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
    }
}
