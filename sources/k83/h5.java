package k83;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;

/* loaded from: classes12.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ScreenCastBigView f287425d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(ScreenCastBigView screenCastBigView) {
        super(0);
        this.f287425d = screenCastBigView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f287425d.findViewById(R.id.a_b);
    }
}
