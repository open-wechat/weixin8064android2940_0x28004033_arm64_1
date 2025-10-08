package xd3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class q extends Preference {
    public View K;
    public View.OnClickListener L;
    public String M;

    public q(Context context) {
        super(context);
        this.K = null;
        this.L = null;
        this.G = R.layout.bwd;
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
        TextView textView = (TextView) view.findViewById(R.id.j_6);
        textView.setText(this.M);
        textView.setOnClickListener(this.L);
    }
}
