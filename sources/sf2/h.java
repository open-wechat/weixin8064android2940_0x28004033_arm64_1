package sf2;

import com.tencent.mm.plugin.finder.storage.s40;

/* loaded from: classes2.dex */
public final class h implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final s40 f355379d;

    public h(s40 localItem) {
        kotlin.jvm.internal.o.g(localItem, "localItem");
        this.f355379d = localItem;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof h) && ((h) obj).f355379d.a(this.f355379d)) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return ((Number) ((oh5.n) this.f355379d.f120380b).getValue()).longValue();
    }

    @Override // c75.c
    public int h() {
        return this.f355379d.f120379a.getInteger(0);
    }

    public String toString() {
        return "ItemId=" + getItemId() + ",ItemType=" + h() + ' ';
    }
}
