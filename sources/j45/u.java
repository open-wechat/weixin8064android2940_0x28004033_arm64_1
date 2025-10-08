package j45;

import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASCommonActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes12.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonActivity f276846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(VASCommonActivity vASCommonActivity) {
        super(0);
        this.f276846d = vASCommonActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f276846d.M6().findViewById(R.id.actionbar_up_indicator_btn);
    }
}
