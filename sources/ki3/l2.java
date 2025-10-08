package ki3;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f290122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(ViewGroup viewGroup) {
        super(0);
        this.f290122d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f290122d.findViewById(R.id.f40774rj5);
    }
}
