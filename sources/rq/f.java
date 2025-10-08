package rq;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import vj.l6;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final g f347743a;

    /* renamed from: b, reason: collision with root package name */
    public final d f347744b;

    public f(g callback) {
        o.g(callback, "callback");
        this.f347743a = callback;
        this.f347744b = new d(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084 A[Catch: all -> 0x00e6, TryCatch #0 {, blocks: (B:4:0x003a, B:6:0x0046, B:10:0x0056, B:25:0x0084, B:30:0x00a4, B:32:0x00b2, B:35:0x00b8, B:13:0x0060, B:15:0x0064, B:20:0x0075, B:27:0x0097), top: B:42:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r10, vj.l6 r11, uq.a r12) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq.f.a(int, vj.l6, uq.a):void");
    }

    public final void b(e task) {
        o.g(task, "task");
        ((a) this.f347743a).getClass();
        StringBuilder sb6 = new StringBuilder("[onTaskExpired] id:");
        l6 l6Var = task.f347741b;
        sb6.append(l6Var.field_functionmsgid);
        sb6.append(" op:");
        sb6.append(task.f347740a);
        sb6.append(" status:");
        sb6.append(l6Var.field_status);
        m2.j("FunctionMsg.FunctionMsgEngine", sb6.toString(), null);
        task.f347742c.a(a.f347729e, a.f347732h, task);
    }
}
