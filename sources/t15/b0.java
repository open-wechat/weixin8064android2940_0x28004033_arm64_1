package t15;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.a;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f360243d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(View view) {
        super(0);
        this.f360243d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f360243d.findViewById(R.id.kjf);
    }
}
