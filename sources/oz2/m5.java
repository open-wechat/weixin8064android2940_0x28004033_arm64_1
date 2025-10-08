package oz2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f323372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(View view) {
        super(0);
        this.f323372d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f323372d.findViewById(R.id.hhv);
    }
}
