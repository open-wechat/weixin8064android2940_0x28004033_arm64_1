package oe2;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.f40;

/* loaded from: classes4.dex */
public class z3 extends a {

    /* renamed from: e */
    public final String f319171e;

    /* renamed from: f */
    public final f40 f319172f;

    /* renamed from: g */
    public final oh5.g f319173g;

    /* renamed from: h */
    public final oh5.g f319174h;

    public z3(String str, f40 mediaType) {
        kotlin.jvm.internal.o.g(mediaType, "mediaType");
        this.f319171e = str;
        this.f319172f = mediaType;
        this.f319173g = oh5.h.a(new y3(this));
        this.f319174h = oh5.h.a(new x3(this));
    }

    @Override // oe2.q3
    public String M() {
        String str = this.f319171e;
        return str == null ? "" : str;
    }

    @Override // oe2.q3
    public f40 getMediaType() {
        return this.f319172f;
    }

    @Override // oe2.q3
    public String getPath() {
        j9 j9Var = j9.f96800a;
        return j9.f96805f + m();
    }

    @Override // oe2.q3
    public String getUrl() {
        String str = this.f319171e;
        return str == null ? "" : str;
    }

    @Override // oe2.q3
    public String h() {
        return "";
    }

    @Override // oe2.q3
    public String i() {
        return "";
    }

    @Override // oe2.q3
    public String l() {
        return "";
    }

    @Override // sj0.c
    public String m() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f319172f.f119640d);
        sb6.append("_finder_");
        Object value = ((oh5.n) this.f319174h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        sb6.append((String) value);
        return sb6.toString();
    }
}
