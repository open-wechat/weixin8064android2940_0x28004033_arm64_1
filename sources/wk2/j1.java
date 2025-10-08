package wk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f392936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(View view) {
        super(0);
        this.f392936d = view;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f392936d.findViewById(R.id.l6q);
        textView.setTextSize(1, 12.0f);
        return textView;
    }
}
