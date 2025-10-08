package oe2;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q04;

/* loaded from: classes2.dex */
public class a4 extends a {

    /* renamed from: e */
    public final q04 f318888e;

    /* renamed from: f */
    public final f40 f318889f;

    public a4(q04 mediaObj, f40 type, String username) {
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.f(nt0.w1.s(), "getUsernameFromUserInfo(...)");
        this.f318888e = mediaObj;
        this.f318889f = type;
        if (mediaObj.getString(0) == null) {
            StringBuilder sb6 = new StringBuilder("mediaObj.url == null ");
            boolean z16 = x8.f182599a;
            sb6.append(new com.tencent.mm.sdk.platformtools.c4());
            String string = sb6.toString();
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.e("FinderVideoCover", string, null);
        }
    }

    @Override // oe2.q3
    public String M() {
        String string = this.f318888e.getString(16);
        return string == null ? "" : string;
    }

    @Override // oe2.q3
    public f40 getMediaType() {
        return this.f318889f;
    }

    @Override // oe2.q3
    public String getPath() {
        j9 j9Var = j9.f96800a;
        return j9.f96805f + m();
    }

    @Override // oe2.q3
    public String getUrl() {
        String string = this.f318888e.getString(16);
        return string == null ? "" : string;
    }

    @Override // oe2.q3
    public String h() {
        String string = this.f318888e.getString(17);
        return string == null ? "" : string;
    }

    @Override // oe2.q3
    public String i() {
        String string = this.f318888e.getString(20);
        return string == null ? "" : string;
    }

    @Override // oe2.q3
    public String l() {
        String string = this.f318888e.getString(20);
        return string == null ? "" : string;
    }

    @Override // sj0.c
    public String m() {
        StringBuilder sb6 = new StringBuilder("finder_video_cover_");
        sb6.append(this.f318889f.f119640d);
        sb6.append('_');
        String string = this.f318888e.getString(16);
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(string.getBytes()));
        return sb6.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a4(q04 q04Var, f40 f40Var, String str, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 4) != 0) {
            str = nt0.w1.s();
            kotlin.jvm.internal.o.f(str, "getUsernameFromUserInfo(...)");
        }
        this(q04Var, f40Var, str);
    }
}
