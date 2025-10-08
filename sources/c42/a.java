package c42;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.tb2;

/* loaded from: classes2.dex */
public final class a implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final tb2 f19512d;

    /* renamed from: e, reason: collision with root package name */
    public int f19513e;

    /* renamed from: f, reason: collision with root package name */
    public int f19514f;

    public a(tb2 dramaData) {
        o.g(dramaData, "dramaData");
        this.f19512d = dramaData;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f19512d.getLong(0);
    }

    @Override // c75.c
    public int h() {
        return a.class.hashCode();
    }
}
