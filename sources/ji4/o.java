package ji4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f280295d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(y yVar) {
        super(0);
        this.f280295d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewH = this.f280295d.h();
        if (viewH != null) {
            return viewH.findViewById(R.id.rqz);
        }
        return null;
    }
}
