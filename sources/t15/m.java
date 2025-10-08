package t15;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.a;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f360271d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(View view) {
        super(0);
        this.f360271d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f360271d.findViewById(R.id.jg7);
    }
}
