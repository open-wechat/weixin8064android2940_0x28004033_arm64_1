package sf2;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes.dex */
public final class o1 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public String f355498d;

    public o1(FinderItem feedObject, String wording) {
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(wording, "wording");
        this.f355498d = wording;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return -1L;
    }

    @Override // c75.c
    public int h() {
        return -11;
    }
}
