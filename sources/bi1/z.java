package bi1;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f16307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var) {
        super(0);
        this.f16307d = a0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String str;
        a0 a0Var = this.f16307d;
        a0Var.i2().b(a0Var.f16239s);
        a0Var.t2(a0Var.F, null);
        BallInfo.BallBlurInfo ballBlurInfo = a0Var.f87720d.f87643p;
        gi1.b bVar = a0Var.f16239s;
        ballBlurInfo.f87656f = x74.l.g(bVar != null ? bVar.f394660p : 0) ? Integer.valueOf(a3.a(R.color.f35335f)) : null;
        String str2 = a0Var.f87720d.f87643p.f87654d;
        gi1.b bVar2 = a0Var.f16239s;
        if (!kotlin.jvm.internal.o.b(str2, bVar2 != null ? bVar2.f394656i : null)) {
            BallInfo.BallBlurInfo ballBlurInfo2 = a0Var.f87720d.f87643p;
            gi1.b bVar3 = a0Var.f16239s;
            if (bVar3 == null || (str = bVar3.f394656i) == null) {
                str = "";
            }
            ballBlurInfo2.f87654d = str;
            a0Var.V1(ballBlurInfo2);
        }
        return oh5.f0.f319900a;
    }
}
