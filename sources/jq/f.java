package jq;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class f extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final int f281923f;

    /* renamed from: g, reason: collision with root package name */
    public final d f281924g;

    public f(int i16) {
        this.f281923f = i16;
        this.f281924g = new d(i16, new e(this));
    }

    @Override // pj0.d
    public void a() {
        m2.j("MicroMsg.EmojiDesignerTask", "call: " + this.f281923f, null);
        this.f281924g.b();
    }

    @Override // pj0.d
    public String d() {
        return String.valueOf(this.f281923f);
    }
}
