package tw4;

import android.content.Context;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;

/* loaded from: classes7.dex */
public class i3 extends com.tencent.mm.ui.widget.dialog.o3 {
    public final TextView L;
    public final TextView M;
    public final Button N;
    public final Button P;
    public final TextView Q;
    public final Context R;

    public i3(Context context) {
        super(context);
        this.R = context;
        i(R.layout.biu);
        ImageView imageView = (ImageView) this.f198538g.findViewById(R.id.dhp);
        this.Q = (TextView) this.f198538g.findViewById(R.id.dhi);
        this.L = (TextView) this.f198538g.findViewById(R.id.f43510ob2);
        this.M = (TextView) this.f198538g.findViewById(R.id.oad);
        this.N = (Button) this.f198538g.findViewById(R.id.kao);
        this.P = (Button) this.f198538g.findViewById(R.id.b5i);
        imageView.setImageDrawable(gk.e(context, R.raw.icons_outlined_error, context.getResources().getColor(R.color.f35394ao)));
    }

    @Override // com.tencent.mm.ui.widget.dialog.o3
    public int c() {
        return R.layout.byn;
    }
}
