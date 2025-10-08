package uq0;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f374757d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar) {
        super(0);
        this.f374757d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        return ad.b(this.f374757d.getContext()).inflate(R.layout.dv_, (ViewGroup) null);
    }
}
