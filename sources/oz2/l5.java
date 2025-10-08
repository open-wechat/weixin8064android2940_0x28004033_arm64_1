package oz2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f323363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(View view) {
        super(0);
        this.f323363d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f323363d.findViewById(R.id.hiq);
    }
}
