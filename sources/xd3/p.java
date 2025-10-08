package xd3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import rg0.j1;

/* loaded from: classes10.dex */
public class p extends Preference {
    public View K;
    public View.OnClickListener L;
    public String M;
    public String N;

    public p(Context context) {
        super(context);
        this.K = null;
        this.G = R.layout.bwc;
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
        String str;
        super.F(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.j_4);
        TextView textView = (TextView) view.findViewById(R.id.j_5);
        imageView.setImageBitmap(null);
        if (!x8.K0(this.N)) {
            wu0.f fVar = new wu0.f();
            sd3.f.aa().getClass();
            if (j1.a()) {
                str = py2.a.a() + "order";
            } else {
                str = "";
            }
            fVar.f417286g = str;
            fVar.f417281b = true;
            fVar.f417298s = true;
            fVar.f417299t = true;
            vu0.a.b().h(this.N, imageView, fVar.a());
        }
        textView.setText(this.M);
        view.findViewById(R.id.j_3).setOnClickListener(this.L);
    }
}
