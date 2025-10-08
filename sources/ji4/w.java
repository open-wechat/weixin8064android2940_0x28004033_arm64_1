package ji4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f280316d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar) {
        super(0);
        this.f280316d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewI = this.f280316d.i();
        if (viewI != null) {
            return viewI.findViewById(R.id.t8j);
        }
        return null;
    }
}
