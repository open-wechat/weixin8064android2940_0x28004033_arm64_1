package fv0;

import bv4.n0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import ct4.f0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lfv0/n;", "Lct4/f0;", "Lfv0/l;", "Lfv0/m;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "plugin-messenger-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class n extends f0<l, m> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(ct4.z zVar, ft4.b bVar, Continuation continuation) {
        m2.j("MicroMsg.SendMsgPPC.SendMsgDoCgiPPC", "pipeline:" + this.f206001a.hashCode(), null);
        us4.i.d((LifecycleScope) ((oh5.n) ((b0) n0.c(b0.class)).f233761n).getValue(), null, new a0(null), 1, null);
        return new m(((l) bVar).f233775b);
    }
}
