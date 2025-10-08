package ct4;

import ft4.b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lct4/f0;", "Lft4/b;", "InAction", "OutAction", "Lct4/t;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public abstract class f0<InAction extends ft4.b, OutAction extends ft4.b> extends t {

    /* renamed from: b */
    public final oh5.g f205965b;

    /* renamed from: c */
    public Class f205966c;

    /* renamed from: d */
    public Class f205967d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
        this.f205965b = oh5.h.a(new e0(pipeline));
    }

    @Override // ct4.t
    public void c() {
        f(new b0(this));
        b(new d0(this));
    }

    public abstract Object i(z zVar, ft4.b bVar, Continuation continuation);
}
