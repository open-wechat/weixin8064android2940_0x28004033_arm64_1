package uq;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import nt0.kc;
import vj.l6;
import vj.q7;

/* loaded from: classes13.dex */
public final class b implements rq.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rq.f f374737a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rq.e f374738b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l6 f374739c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f374740d;

    public b(rq.f fVar, rq.e eVar, l6 l6Var, q7 q7Var) {
        this.f374737a = fVar;
        this.f374738b = eVar;
        this.f374739c = l6Var;
        this.f374740d = q7Var;
    }

    @Override // rq.b
    public void a(l6 item) {
        o.g(item, "item");
        m2.j("FunctionMsg.OpDelayExecutor", "[onSuccessFetch] item:" + item, null);
        if (item.field_actionTime > kc.a() / 1000) {
            this.f374737a.a(101, item, this.f374738b.f347742c);
            return;
        }
        m2.j("FunctionMsg.OpDelayExecutor", "[onTaskExpired] to show! id" + this.f374739c.field_functionmsgid, null);
        ((hp.e) this.f374740d).a(item.field_functionmsgid, item, item.field_addMsg, item.y0());
    }

    @Override // rq.b
    public void b(l6 item) {
        o.g(item, "item");
        m2.s("FunctionMsg.OpDelayExecutor", "[onFailFetch] item:" + item, null);
        if (item.field_status == -1) {
            this.f374737a.a(-1, item, this.f374738b.f347742c);
        }
    }
}
