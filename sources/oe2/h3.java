package oe2;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes3.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h3 f318963d = new h3();

    public h3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        Drawable drawable = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.drawable.f38204si);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        fVar.f270475i = drawable;
        fVar.f270473g = R.drawable.f38204si;
        a20 a20Var = a20.f118939a;
        fVar.f270472f = a20Var.M0();
        fVar.f270471e = a20Var.N0();
        return fVar.a();
    }
}
