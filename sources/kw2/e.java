package kw2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.z2;
import cw2.m0;

/* loaded from: classes9.dex */
public final class e implements sj0.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f294370d;

    /* renamed from: e, reason: collision with root package name */
    public final String f294371e;

    public e(String str) {
        this.f294370d = str;
        str = str == null ? "" : str;
        char[] cArr = z2.f182641a;
        this.f294371e = z2.b(str.getBytes());
    }

    public final String getPath() {
        return ((String) ((oh5.n) ((m0) n0.c(m0.class)).f206543f).getValue()) + m();
    }

    @Override // sj0.c
    public String m() {
        return "gamelife_avatar_" + this.f294371e;
    }
}
