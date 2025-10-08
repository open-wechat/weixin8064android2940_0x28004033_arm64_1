package wk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f392878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(View view) {
        super(0);
        this.f392878d = view;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f392878d.findViewById(R.id.r0c);
        textView.setTextSize(1, 14.0f);
        h12.f.n(h12.f.f257991a, textView, true, false, false, 6, null);
        return textView;
    }
}
