package oe2;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import x52.nl;

/* loaded from: classes3.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y2 f319163d = new y2();

    public y2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        Drawable drawable = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.drawable.bql);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        fVar.f270475i = drawable;
        nl nlVar = nl.f420402a;
        fVar.f270472f = nlVar.o();
        fVar.f270471e = nlVar.o();
        return fVar.a();
    }
}
