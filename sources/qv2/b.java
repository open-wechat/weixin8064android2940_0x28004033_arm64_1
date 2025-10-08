package qv2;

import com.tencent.mm.sdk.platformtools.x8;
import dc0.s;
import java.io.IOException;

/* loaded from: classes6.dex */
public class b implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f340467a;

    public b(j jVar) {
        this.f340467a = jVar;
    }

    @Override // dc0.s
    public void a(String str) throws IOException {
        cm4.h.f25327b.g(false);
        if (x8.K0(str)) {
            str = zc1.h.e("gamecenter_jscore.js");
        }
        this.f340467a.f340483g.h(str, new a(this));
    }
}
