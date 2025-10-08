package tw4;

import android.content.Context;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class h3 extends com.tencent.mm.ui.widget.dialog.o3 {
    public final TextView L;
    public final TextView M;
    public final Button N;

    public h3(Context context) {
        super(context);
        i(R.layout.biw);
        this.L = (TextView) this.f198538g.findViewById(R.id.f43510ob2);
        this.M = (TextView) this.f198538g.findViewById(R.id.oad);
        this.N = (Button) this.f198538g.findViewById(R.id.kao);
    }
}
