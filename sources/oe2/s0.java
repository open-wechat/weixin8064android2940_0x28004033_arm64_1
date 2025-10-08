package oe2;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.f40;

/* loaded from: classes2.dex */
public final class s0 extends a {

    /* renamed from: e */
    public final String f319099e;

    /* renamed from: f */
    public final String f319100f;

    public s0(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        this.f319099e = url;
        this.f319100f = "finder_cover_" + com.tencent.mm.sdk.platformtools.z2.a(url);
    }

    @Override // oe2.q3
    public String M() {
        return this.f319099e;
    }

    @Override // oe2.q3
    public f40 getMediaType() {
        return f40.f119621e;
    }

    @Override // oe2.q3
    public String getPath() {
        j9 j9Var = j9.f96800a;
        return j9.f96808i + this.f319100f;
    }

    @Override // oe2.q3
    public String getUrl() {
        return this.f319099e;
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
        return this.f319100f;
    }
}
