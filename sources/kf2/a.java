package kf2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.p20;

/* loaded from: classes2.dex */
public final class a implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final p20 f289100d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f289101e;

    public a(p20 info, boolean z16, String username) {
        o.g(info, "info");
        o.g(username, "username");
        this.f289100d = info;
        this.f289101e = z16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return -20;
    }
}
