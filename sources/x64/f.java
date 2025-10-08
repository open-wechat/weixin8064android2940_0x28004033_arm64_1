package x64;

import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class f extends r64.a {
    public final ArrayList A;
    public int B;

    /* renamed from: y, reason: collision with root package name */
    public float f421148y;

    /* renamed from: z, reason: collision with root package name */
    public String f421149z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String mediaId, String path, String url, int i16, int i17) {
        super(mediaId, path, url, i16, i17);
        o.g(mediaId, "mediaId");
        o.g(path, "path");
        o.g(url, "url");
        this.f421148y = 1.0f;
        this.A = new ArrayList();
    }

    public final boolean a() {
        return this.A.contains(1);
    }
}
