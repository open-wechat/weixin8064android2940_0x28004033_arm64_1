package oe2;

/* loaded from: classes9.dex */
public final class b0 implements com.tencent.mm.pluginsdk.ui.s1 {

    /* renamed from: e, reason: collision with root package name */
    public static final a0 f318892e = new a0(null);

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f318893f = {"@findermsg", "@finder", "@findermsgstranger", "@findermsgalias"};

    /* renamed from: d, reason: collision with root package name */
    public z f318894d;

    @Override // com.tencent.mm.pluginsdk.ui.s1
    public com.tencent.mm.pluginsdk.ui.p1 get(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        if (!f318892e.a(tag)) {
            return null;
        }
        if (this.f318894d == null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).getClass();
            com.tencent.mm.pluginsdk.ui.p1 p1VarC = com.tencent.mm.pluginsdk.ui.u.c();
            if (p1VarC instanceof com.tencent.mm.pluginsdk.ui.w) {
                this.f318894d = new z(p1VarC);
            }
        }
        return this.f318894d;
    }
}
