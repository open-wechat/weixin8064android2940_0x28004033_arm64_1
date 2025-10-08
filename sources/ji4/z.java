package ji4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f280330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(View view) {
        super(0);
        this.f280330d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f280330d.findViewById(R.id.f41565t74);
    }
}
