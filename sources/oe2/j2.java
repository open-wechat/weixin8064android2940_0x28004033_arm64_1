package oe2;

import android.view.animation.AlphaAnimation;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j2 f318972d = new j2();

    public j2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.f270474h = R.color.f35353u;
        fVar.f270472f = 640;
        fVar.f270471e = 480;
        fVar.f270476j = new AlphaAnimation(0.0f, 1.0f);
        return fVar.a();
    }
}
