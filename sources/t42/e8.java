package t42;

/* loaded from: classes2.dex */
public final class e8 implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final y42.l0 f360887d;

    /* renamed from: e, reason: collision with root package name */
    public int f360888e;

    public e8(y42.l0 jumpInfoEx) {
        kotlin.jvm.internal.o.g(jumpInfoEx, "jumpInfoEx");
        this.f360887d = jumpInfoEx;
        this.f360888e = -1;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof e8) && kotlin.jvm.internal.o.b(((e8) obj).f360887d.f429607a.getJump_id(), this.f360887d.f429607a.getJump_id())) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return e8.class.hashCode();
    }
}
