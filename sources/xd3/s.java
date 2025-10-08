package xd3;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes10.dex */
public class s extends Preference {
    public View K;
    public String L;
    public int M;
    public boolean N;
    public int P;
    public int Q;
    public View.OnClickListener R;

    public s(Context context) {
        super(context);
        this.K = null;
        this.M = Integer.MAX_VALUE;
        this.P = -1;
        this.Q = -1;
        this.G = R.layout.bwe;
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
        TextView textView = (TextView) view.findViewById(R.id.j_8);
        TextView textView2 = (TextView) view.findViewById(R.id.j_7);
        textView.setText(this.f186184h);
        int i16 = this.M;
        if (i16 != Integer.MAX_VALUE) {
            textView2.setTextColor(i16);
        }
        boolean z16 = this.N;
        Context context = this.f186180d;
        if (!z16) {
            textView2.setOnClickListener(null);
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            String str = this.L;
            float textSize = textView2.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(a0.j(context, str, textSize));
            return;
        }
        if (this.P >= 0 && this.Q > 0) {
            yd3.b bVar = new yd3.b(context);
            SpannableString spannableString = new SpannableString(this.L);
            bVar.f434978e = new r(this);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            spannableString.setSpan(bVar, this.P, this.Q, 33);
            textView2.setText(spannableString);
            return;
        }
        textView2.setTextColor(context.getResources().getColor(R.color.f36205xs));
        textView2.setOnClickListener(this.R);
        x90.x xVar2 = (x90.x) n0.c(x90.x.class);
        String str2 = this.L;
        float textSize2 = textView2.getTextSize();
        ((w90.e) xVar2).getClass();
        textView2.setText(a0.j(context, str2, textSize2));
    }

    public void T(String str) {
        this.L = str;
        this.N = false;
    }
}
