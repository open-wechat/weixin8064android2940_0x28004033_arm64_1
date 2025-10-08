package gd1;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v f237588d = new v();

    public v() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r6 r6Var = new r6(vj0.b.D(), "ThumbVideoCache/CdnDownload/Cache");
        w6.v(r6Var.o());
        r6 r6Var2 = new r6(r6Var, com.tencent.mm.plugin.appbrand.video.player.thumb.l.a());
        w6.v(r6Var2.o());
        return r6Var2;
    }
}
