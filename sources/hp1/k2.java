package hp1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import nt0.w6;
import nt0.x7;

/* loaded from: classes.dex */
public class k2 extends Preference {
    public View K;
    public TextView L;
    public ImageView M;
    public String N;
    public String P;
    public final Context Q;

    public k2(Context context) {
        super(context);
        this.K = null;
        this.L = null;
        this.M = null;
        this.N = null;
        this.P = null;
        this.Q = null;
        this.Q = context;
        this.G = R.layout.f44759zi;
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
        this.L = (TextView) view.findViewById(android.R.id.title);
        this.M = (ImageView) view.findViewById(R.id.c4q);
        TextView textView = this.L;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = this.P;
        float textSize = this.L.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this.Q, str, textSize));
        if (x8.K0(this.N)) {
            this.M.setVisibility(8);
            return;
        }
        this.M.setVisibility(0);
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarF0 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(this.N);
        if (d3VarF0 != null && ((int) d3VarF0.f61774x2) > 0) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.M, this.N);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((w6) x7.a()).a(this.N, "", new j2(this, jCurrentTimeMillis));
        }
    }

    public k2(Context context, int i16) {
        super(context);
        this.K = null;
        this.L = null;
        this.M = null;
        this.N = null;
        this.P = null;
        this.Q = null;
        this.Q = context;
        this.G = i16;
    }
}
