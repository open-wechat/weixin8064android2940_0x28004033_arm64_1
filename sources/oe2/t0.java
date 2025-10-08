package oe2;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.f40;

/* loaded from: classes2.dex */
public final class t0 extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f319104e;

    /* renamed from: f, reason: collision with root package name */
    public final String f319105f;

    /* renamed from: g, reason: collision with root package name */
    public final f40 f319106g;

    /* renamed from: h, reason: collision with root package name */
    public final String f319107h;

    public t0(String str, String str2, String str3, f40 mediaType) {
        kotlin.jvm.internal.o.g(mediaType, "mediaType");
        this.f319104e = str;
        this.f319105f = str3;
        this.f319106g = mediaType;
        str2 = str2 == null ? "" : str2;
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        this.f319107h = com.tencent.mm.sdk.platformtools.z2.b(str2.getBytes());
    }

    @Override // oe2.q3
    public String M() {
        String str = this.f319104e;
        return str == null ? "" : str;
    }

    @Override // oe2.q3
    public f40 getMediaType() {
        return this.f319106g;
    }

    @Override // oe2.q3
    public String getPath() {
        j9 j9Var = j9.f96800a;
        return j9.f96805f + m();
    }

    @Override // oe2.q3
    public String getUrl() {
        String str = this.f319104e;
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
        String str;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f319106g.f119640d);
        sb6.append("_finder_");
        String str2 = this.f319105f;
        if (str2 == null || str2.length() == 0) {
            str = "";
        } else {
            str = "_" + str2 + '_';
        }
        sb6.append(str);
        sb6.append(this.f319107h);
        return sb6.toString();
    }
}
