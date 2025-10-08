package h52;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import oh5.f0;
import rg0.j1;
import tw4.e1;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f259153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar) {
        super(0);
        this.f259153d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        int iO = j1.d().o();
        if (iO != 6 && iO != 4) {
            x xVar = this.f259153d;
            if (xVar.f259165i == 1) {
                MMActivity mMActivity = xVar.f259157a;
                e1.r(mMActivity, mMActivity.getString(R.string.f46471wu), "");
                xVar.c();
            }
        }
        return f0.f319900a;
    }
}
