package qt2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public class y5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f340102d;

    public y5(View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.bdh);
        this.f340102d = textView;
        oj.o0(textView.getPaint(), 0.8f);
    }
}
