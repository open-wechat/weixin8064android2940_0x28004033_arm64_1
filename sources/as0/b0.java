package as0;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f8845d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var) {
        super(0);
        this.f8845d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return ad.b(this.f8845d.getContext()).inflate(R.layout.c1a, (ViewGroup) null);
    }
}
