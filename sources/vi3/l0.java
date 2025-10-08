package vi3;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f382606d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(ViewGroup viewGroup) {
        super(0);
        this.f382606d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f382606d.findViewById(R.id.kbs);
    }
}
