package wf1;

import com.tencent.mm.sdk.platformtools.a3;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f391549d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        InputStream inputStreamOpen = a3.f181960a.getAssets().open("avatar/default_nor_avatar.png", 3);
        kotlin.jvm.internal.o.f(inputStreamOpen, "open(...)");
        return com.tencent.mm.sdk.platformtools.x.o0(com.tencent.mm.sdk.platformtools.j.c(inputStreamOpen, is4.a.g(null)), true, r0.getWidth() * 0.5f);
    }
}
