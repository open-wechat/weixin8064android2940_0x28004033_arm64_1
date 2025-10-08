package wk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f392943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(View view) {
        super(0);
        this.f392943d = view;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f392943d.findViewById(R.id.tpu);
        textView.setTextSize(1, 14.0f);
        return textView;
    }
}
