package qe2;

import com.tencent.mm.R;
import x52.nl;

/* loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a2 f336216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(a2 a2Var) {
        super(0);
        this.f336216d = a2Var;
    }

    @Override // di5.a
    public Object invoke() {
        int height;
        a2 a2Var = this.f336216d;
        if (a2Var.f336077m) {
            float height2 = a2Var.getHEIGHT();
            float width = a2Var.getWIDTH();
            if (height2 > width) {
                height2 = width;
            }
            height = (int) (height2 - com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.cz));
        } else {
            height = (int) (a2Var.getHEIGHT() * (nl.f420402a.n() / 100.0f));
        }
        return Integer.valueOf(height);
    }
}
