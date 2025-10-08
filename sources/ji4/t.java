package ji4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f280313d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(View view) {
        super(0);
        this.f280313d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f280313d.findViewById(R.id.t98);
    }
}
