package kj2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;

/* loaded from: classes2.dex */
public final class a implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final int f290566d;

    /* renamed from: e, reason: collision with root package name */
    public final String f290567e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f290568f;

    public a(int i16, String wording, di5.a aVar) {
        o.g(wording, "wording");
        this.f290566d = i16;
        this.f290567e = wording;
        this.f290568f = aVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return 1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return a.class.hashCode();
    }
}
