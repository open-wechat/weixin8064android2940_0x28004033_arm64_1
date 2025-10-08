package wk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f392937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(View view) {
        super(0);
        this.f392937d = view;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f392937d.findViewById(R.id.tnz);
        textView.setTextSize(1, 14.0f);
        md2.k4.b3(md2.k4.f304092a, textView, 0, 0, 6, null);
        return textView;
    }
}
