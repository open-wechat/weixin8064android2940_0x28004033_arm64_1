package qt2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class r5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f340006d;

    /* renamed from: e */
    public final RecyclerView f340007e;

    public r5(View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.bdh);
        this.f340006d = textView;
        oj.o0(textView.getPaint(), 0.8f);
        this.f340007e = (RecyclerView) view.findViewById(R.id.bdg);
    }
}
