package vi3;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f382550d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(ViewGroup viewGroup) {
        super(0);
        this.f382550d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f382550d.findViewById(R.id.b57);
    }
}
