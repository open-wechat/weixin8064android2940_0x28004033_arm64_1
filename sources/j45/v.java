package j45;

import android.R;
import android.widget.TextView;
import com.tencent.mm.ui.vas.VASCommonActivity;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonActivity f276847d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(VASCommonActivity vASCommonActivity) {
        super(0);
        this.f276847d = vASCommonActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f276847d.M6().findViewById(R.id.text1);
    }
}
