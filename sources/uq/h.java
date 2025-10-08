package uq;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import nt0.kc;
import vj.l6;
import vj.q7;

/* loaded from: classes13.dex */
public final class h implements rq.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rq.f f374743a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rq.e f374744b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l6 f374745c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f374746d;

    public h(rq.f fVar, rq.e eVar, l6 l6Var, q7 q7Var) {
        this.f374743a = fVar;
        this.f374744b = eVar;
        this.f374745c = l6Var;
        this.f374746d = q7Var;
    }

    @Override // rq.b
    public void a(l6 item) {
        o.g(item, "item");
        m2.j("FunctionMsg.OpUpdateExecutor", "[onSuccessFetch] item:" + item, null);
        if (item.field_actionTime > kc.a() / 1000) {
            this.f374743a.a(0, item, this.f374744b.f347742c);
            return;
        }
        m2.j("FunctionMsg.OpUpdateExecutor", "[onTaskExpired] to show! id:" + this.f374745c.field_functionmsgid, null);
        ((hp.e) this.f374746d).a(item.field_functionmsgid, item, item.field_addMsg, item.y0());
    }

    @Override // rq.b
    public void b(l6 item) {
        o.g(item, "item");
        m2.s("FunctionMsg.OpUpdateExecutor", "[onFailFetch] item:" + item, null);
        if (item.field_status == -1) {
            this.f374743a.a(-1, item, this.f374744b.f347742c);
        }
    }
}
