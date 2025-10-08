package md2;

/* loaded from: classes13.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f303969d;

    /* renamed from: e */
    public final /* synthetic */ String f303970e;

    /* renamed from: f */
    public final /* synthetic */ d f303971f;

    /* renamed from: g */
    public final /* synthetic */ kotlinx.coroutines.q f303972g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(kotlin.jvm.internal.c0 c0Var, String str, d dVar, kotlinx.coroutines.q qVar) {
        super(0);
        this.f303969d = c0Var;
        this.f303970e = str;
        this.f303971f = dVar;
        this.f303972g = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.c0 c0Var = this.f303969d;
        if (!c0Var.f292771d) {
            ah0.z.a(np2.b.f313277b, this.f303970e + "_timeout", false, null, null, false, false, null, 124, null);
            ((g70.f) ((h70.i) bv4.n0.c(h70.i.class))).Ba(this.f303971f);
            e.a(c0Var, this.f303972g, new com.tencent.mm.plugin.finder.assist.v0(null));
        }
        return oh5.f0.f319900a;
    }
}
