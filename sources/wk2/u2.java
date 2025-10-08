package wk2;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(View view) {
        super(0);
        this.f393092d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f393092d.findViewById(R.id.lc_);
    }
}
