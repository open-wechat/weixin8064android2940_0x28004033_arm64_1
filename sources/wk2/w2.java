package wk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393131d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(View view) {
        super(0);
        this.f393131d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f393131d.findViewById(R.id.l7k);
    }
}
