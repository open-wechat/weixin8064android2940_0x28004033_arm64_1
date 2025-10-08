package li4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f298317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(View view) {
        super(0);
        this.f298317d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f298317d.findViewById(R.id.obc);
    }
}
