package uq;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import nt0.kc;
import vj.l6;

/* loaded from: classes13.dex */
public final class e implements rq.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rq.f f374741a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rq.e f374742b;

    public e(rq.f fVar, rq.e eVar) {
        this.f374741a = fVar;
        this.f374742b = eVar;
    }

    @Override // rq.b
    public void a(l6 item) {
        o.g(item, "item");
        m2.j("FunctionMsg.OpNoShowExecutor", "[onSuccessFetch] item:" + item, null);
        if (item.field_actionTime > kc.a() / 1000) {
            this.f374741a.a(2, item, this.f374742b.f347742c);
        }
    }

    @Override // rq.b
    public void b(l6 item) {
        o.g(item, "item");
        m2.s("FunctionMsg.OpNoShowExecutor", "[onFailFetch] item:" + item, null);
        if (item.field_status == -1) {
            this.f374741a.a(-1, item, this.f374742b.f347742c);
        }
    }
}
