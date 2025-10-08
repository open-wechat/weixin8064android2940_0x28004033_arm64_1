package rq;

import kotlin.jvm.internal.o;
import vj.l6;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a */
    public final int f347740a;

    /* renamed from: b */
    public final l6 f347741b;

    /* renamed from: c */
    public final uq.a f347742c;

    public e(int i16, l6 item, uq.a executor) {
        o.g(item, "item");
        o.g(executor, "executor");
        this.f347740a = i16;
        this.f347741b = item;
        this.f347742c = executor;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return o.b(((e) obj).f347741b.field_functionmsgid, this.f347741b.field_functionmsgid);
        }
        return false;
    }

    public String toString() {
        return "FunctionMsgTask(mOpCode=" + this.f347740a + ", mItem=" + this.f347741b + ')';
    }
}
