package j42;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import tw4.t7;

/* loaded from: classes2.dex */
public final class w0 implements t7 {

    /* renamed from: a, reason: collision with root package name */
    public static final w0 f276642a = new w0();

    @Override // tw4.t7
    public final void a(View view) {
        TextView textView;
        if (view == null || (textView = (TextView) view.findViewById(R.id.f43533oe3)) == null) {
            return;
        }
        textView.setTextSize(1, 14.0f);
    }
}
