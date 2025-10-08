package oe2;

import com.tencent.mm.plugin.finder.storage.f40;

/* loaded from: classes2.dex */
public final class n0 extends z3 {

    /* renamed from: i, reason: collision with root package name */
    public final f40 f319012i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String str, f40 blurMediaType) {
        super(str, blurMediaType);
        kotlin.jvm.internal.o.g(blurMediaType, "blurMediaType");
        this.f319012i = blurMediaType;
    }

    @Override // oe2.z3, sj0.c
    public String m() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f319012i.f119640d);
        sb6.append("_finder_blur_");
        Object value = ((oh5.n) this.f319174h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        sb6.append((String) value);
        return sb6.toString();
    }
}
