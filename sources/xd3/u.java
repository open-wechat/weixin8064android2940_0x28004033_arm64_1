package xd3;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes10.dex */
public class u extends Preference {
    public static int R;
    public View K;
    public com.tencent.mm.ui.base.preference.r L;
    public String M;
    public String[] N;
    public TextUtils.TruncateAt P;
    public boolean Q;

    public u(Context context) {
        super(context);
        this.K = null;
        this.Q = false;
        this.G = R.layout.bwf;
        R = context.getResources().getColor(R.color.xz);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View B(View view, ViewGroup viewGroup) {
        if (this.K == null) {
            this.K = G(viewGroup);
        }
        F(this.K);
        return this.K;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.j_b);
        TextView textView2 = (TextView) view.findViewById(R.id.j_a);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.j__);
        textView.setText(this.f186184h);
        String[] strArr = this.N;
        if (strArr == null || strArr.length <= 1) {
            textView2.setTextColor(R);
        } else {
            textView2.setOnClickListener(new t(this, textView2, linearLayout));
        }
        textView2.setText(this.M);
    }
}
