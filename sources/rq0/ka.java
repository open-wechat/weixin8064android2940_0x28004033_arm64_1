package rq0;

import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingSubtitleRemoteASREnable;

/* loaded from: classes6.dex */
public final class ka extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final ka f348097d = new ka();

    public ka() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        js0.m0 m0Var = (js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class));
        m0Var.getClass();
        boolean z16 = false;
        if (zj0.h0.na(m0Var, false, 1, null) && m0Var.ya() && m0Var.Ma()) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMovieComposingSubtitleRemoteASREnable()) == 1) {
                z16 = true;
            }
        }
        return z16 ? o9.f348227e : o9.f348226d;
    }
}
