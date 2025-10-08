package ho0;

import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingVideoCaptionDisableSilk;

/* loaded from: classes12.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f263492d = new a0();

    public a0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        if (((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Na()) {
            return (x) kotlinx.coroutines.l.f(null, new z(null), 1, null);
        }
        js0.m0 m0Var = (js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class));
        m0Var.getClass();
        boolean z16 = false;
        if (zj0.h0.na(m0Var, false, 1, null)) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMovieComposingVideoCaptionDisableSilk()) == 1) {
                z16 = true;
            }
        }
        return z16 ? new x(fo0.a.f232255e, 2, 16000, 1) : new x(fo0.a.f232257g, 2, 16000, 1);
    }
}
