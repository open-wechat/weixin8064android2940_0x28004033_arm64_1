package wk2;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f392874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(u5 u5Var) {
        super(0);
        this.f392874d = u5Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f392874d.w().findViewById(R.id.muc);
    }
}
