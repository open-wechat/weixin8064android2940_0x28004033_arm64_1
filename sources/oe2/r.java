package oe2;

import android.content.Context;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.f40;
import wq4.q04;
import wq4.v72;

/* loaded from: classes2.dex */
public final class r extends s4 {

    /* renamed from: e, reason: collision with root package name */
    public final String f319093e;

    /* renamed from: f, reason: collision with root package name */
    public final q04 f319094f;

    /* renamed from: g, reason: collision with root package name */
    public final String f319095g;

    public r(String audioUrl) {
        kotlin.jvm.internal.o.g(audioUrl, "audioUrl");
        this.f319093e = audioUrl;
        q04 q04Var = new q04();
        q04Var.set(0, audioUrl);
        String string = q04Var.getString(0);
        string = string == null ? "" : string;
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        q04Var.set(9, com.tencent.mm.sdk.platformtools.z2.b(string.getBytes()));
        this.f319094f = q04Var;
        j9 j9Var = j9.f96800a;
        f40 f40Var = f40.f119621e;
        this.f319095g = j9Var.l("img_bgm", q04Var.getString(9), q04Var.getString(0));
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        np2.c.e(context);
    }

    @Override // oe2.q3
    public String M() {
        return "";
    }

    @Override // oe2.s4
    public int b() {
        return -1;
    }

    @Override // oe2.s4
    public int c() {
        return -1;
    }

    @Override // oe2.s4
    public boolean d() {
        return false;
    }

    @Override // oe2.s4
    public q04 e() {
        return this.f319094f;
    }

    @Override // oe2.s4
    public v72 f() {
        return null;
    }

    @Override // oe2.s4
    public String g() {
        return "audio";
    }

    @Override // oe2.q3
    public f40 getMediaType() {
        return f40.Y;
    }

    @Override // oe2.q3
    public String getPath() {
        j9 j9Var = j9.f96800a;
        return j9.f96806g + m();
    }

    @Override // oe2.q3
    public String getUrl() {
        return this.f319093e;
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
        return this.f319095g;
    }
}
