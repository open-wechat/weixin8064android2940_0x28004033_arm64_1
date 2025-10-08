package vj1;

import com.tencent.mm.sdk.platformtools.z2;
import rg0.j1;

/* loaded from: classes9.dex */
public final class a implements sj0.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f383362d;

    /* renamed from: e, reason: collision with root package name */
    public final String f383363e;

    public a(String str) {
        this.f383362d = str;
        str = str == null ? "" : str;
        char[] cArr = z2.f182641a;
        this.f383363e = z2.b(str.getBytes());
    }

    public final String getPath() {
        return j1.u().e() + "bizfans/avatar/" + m();
    }

    @Override // sj0.c
    public String m() {
        return "bizfans_avatar_" + this.f383363e;
    }
}
