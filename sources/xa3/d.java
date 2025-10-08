package xa3;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: f, reason: collision with root package name */
    public static final c f421878f = new c(null);

    /* renamed from: g, reason: collision with root package name */
    public static int f421879g = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f421880a;

    /* renamed from: b, reason: collision with root package name */
    public final int f421881b;

    /* renamed from: c, reason: collision with root package name */
    public final int f421882c;

    /* renamed from: d, reason: collision with root package name */
    public final long f421883d;

    /* renamed from: e, reason: collision with root package name */
    public final String f421884e;

    public d(String name, int i16, int i17, long j16, String thumbPath, int i18, kotlin.jvm.internal.i iVar) {
        thumbPath = (i18 & 16) != 0 ? "" : thumbPath;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        this.f421880a = name;
        this.f421881b = i16;
        this.f421882c = i17;
        this.f421883d = j16;
        this.f421884e = thumbPath;
    }

    public final String a() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().e() + "music/cover/");
        sb6.append("mv_default_video/");
        String strI = w6.i(new r6(sb6.toString(), this.f421880a).o(), false);
        return strI == null ? "" : strI;
    }
}
