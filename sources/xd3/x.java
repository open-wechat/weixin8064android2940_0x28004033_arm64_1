package xd3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.model.MallOrderDetailObject$HelpCenter;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class x extends Preference {
    public View K;
    public View.OnClickListener L;
    public String M;
    public View.OnClickListener N;
    public List P;

    public x(Context context) {
        super(context);
        this.K = null;
        this.L = null;
        this.N = null;
        this.P = new LinkedList();
        this.G = R.layout.bwn;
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
        Context context;
        super.F(view);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.j_g);
        linearLayout.removeAllViews();
        if (this.P == null) {
            return;
        }
        int size = (x8.K0(this.M) || this.N == null) ? this.P.size() - 1 : this.P.size();
        if (size == 0) {
            size = -1;
        }
        int i16 = 0;
        int i17 = 0;
        while (true) {
            int size2 = this.P.size();
            context = this.f186180d;
            if (i16 >= size2) {
                break;
            }
            MallOrderDetailObject$HelpCenter mallOrderDetailObject$HelpCenter = (MallOrderDetailObject$HelpCenter) this.P.get(i16);
            TextView textView = new TextView(context);
            textView.setTextColor(context.getResources().getColor(R.color.a0c));
            textView.setTextSize(0, is4.a.h(context, R.dimen.f36708ia));
            textView.setIncludeFontPadding(false);
            textView.setText(mallOrderDetailObject$HelpCenter.f143975d);
            textView.setTag(mallOrderDetailObject$HelpCenter);
            textView.setGravity(17);
            textView.setOnClickListener(this.L);
            if (i17 == size) {
                textView.setTextColor(context.getResources().getColor(R.color.f36036su));
            }
            linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (i17 < size) {
                View view2 = new View(context);
                view2.setBackgroundColor(context.getResources().getColor(R.color.a4m));
                linearLayout.addView(view2, new LinearLayout.LayoutParams(is4.a.h(context, R.dimen.f36454be), -1));
            }
            i17++;
            i16++;
        }
        if (x8.K0(this.M) || this.N == null) {
            return;
        }
        TextView textView2 = new TextView(context);
        textView2.setTextColor(context.getResources().getColor(R.color.a0c));
        textView2.setTextSize(0, is4.a.h(context, R.dimen.f36708ia));
        textView2.setIncludeFontPadding(false);
        textView2.setText(this.M);
        textView2.setGravity(17);
        textView2.setOnClickListener(this.N);
        if (i17 == size) {
            textView2.setTextColor(context.getResources().getColor(R.color.f36036su));
        }
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
    }
}
