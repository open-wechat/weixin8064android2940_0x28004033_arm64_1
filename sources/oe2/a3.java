package oe2;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a3 f318887d = new a3();

    public a3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.f270474h = R.color.BW_97;
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
        kotlin.jvm.internal.o.d(resources);
        fVar.f270471e = resources.getDimensionPixelSize(R.dimen.f36546dr);
        Resources resources2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
        kotlin.jvm.internal.o.d(resources2);
        fVar.f270472f = resources2.getDimensionPixelSize(R.dimen.f36546dr);
        return fVar.a();
    }
}
