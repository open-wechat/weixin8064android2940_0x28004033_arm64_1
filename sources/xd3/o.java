package xd3;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class o extends Preference {
    public View K;
    public ImageView L;
    public TextView M;
    public View.OnClickListener N;
    public String P;
    public Bitmap Q;

    public o(Context context) {
        super(context);
        this.K = null;
        this.P = "";
        this.Q = null;
        this.G = R.layout.bwb;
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
        this.M = (TextView) view.findViewById(R.id.j_2);
        this.L = (ImageView) view.findViewById(R.id.j_1);
        this.M.setText(this.P);
        this.L.setImageBitmap(this.Q);
        this.L.setOnClickListener(this.N);
        String str = this.P;
        if (str == null || str.length() <= 48) {
            return;
        }
        this.M.setTextSize(0, is4.a.h(this.f186180d, R.dimen.f36665h2));
    }
}
