package j55;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.cropview.BorderView;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BorderView f277362d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BorderView borderView) {
        super(0);
        this.f277362d = borderView;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(this.f277362d.getContext().getResources().getDimension(R.dimen.pa));
    }
}
