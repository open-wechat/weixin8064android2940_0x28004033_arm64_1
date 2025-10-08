package xd3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes10.dex */
public class w extends Preference {
    public View K;
    public int L;
    public String M;

    public w(Context context) {
        super(context);
        this.K = null;
        this.L = Integer.MAX_VALUE;
        this.G = R.layout.bwi;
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
        TextView textView = (TextView) view.findViewById(R.id.j_e);
        TextView textView2 = (TextView) view.findViewById(R.id.j_d);
        textView.setText(this.f186184h);
        textView2.setText(this.M);
        int i16 = this.L;
        if (i16 != Integer.MAX_VALUE) {
            textView2.setTextColor(i16);
        }
    }
}
