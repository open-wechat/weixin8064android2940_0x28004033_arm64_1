package si3;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q0 f356616d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(q0 q0Var) {
        super(0);
        this.f356616d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return ad.b(this.f356616d.getContext()).inflate(R.layout.cd7, (ViewGroup) null);
    }
}
