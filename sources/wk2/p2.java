package wk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(View view) {
        super(0);
        this.f393036d = view;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f393036d.findViewById(R.id.l7o);
        textView.setTextSize(1, 12.0f);
        return textView;
    }
}
