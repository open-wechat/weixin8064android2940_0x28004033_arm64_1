package j45;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASCommonActivity;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonActivity f276851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(VASCommonActivity vASCommonActivity) {
        super(0);
        this.f276851d = vASCommonActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ConstraintLayout) this.f276851d.findViewById(R.id.hyv);
    }
}
