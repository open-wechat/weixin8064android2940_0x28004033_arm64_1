package wk2;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(View view) {
        super(0);
        this.f393137d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f393137d.findViewById(R.id.rau);
    }
}
