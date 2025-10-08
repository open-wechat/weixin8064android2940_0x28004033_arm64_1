package kf2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import sf2.j5;

/* loaded from: classes2.dex */
public final class g implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final int f289108d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f289109e;

    /* renamed from: f, reason: collision with root package name */
    public final String f289110f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f289111g;

    /* renamed from: h, reason: collision with root package name */
    public final long f289112h;

    public g(int i16, boolean z16, String authorFinderUsername, LinkedList linkedList, long j16) {
        o.g(authorFinderUsername, "authorFinderUsername");
        this.f289108d = i16;
        this.f289109e = z16;
        this.f289110f = authorFinderUsername;
        this.f289111g = linkedList;
        this.f289112h = j16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return -17;
    }
}
