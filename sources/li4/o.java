package li4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f298316d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(View view) {
        super(0);
        this.f298316d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMSwitchBtn) this.f298316d.findViewById(R.id.ntc);
    }
}
