package ey2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public class w0 implements di5.l {
    public w0(y0 y0Var) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        return ((TextView) view.findViewById(R.id.h2o)).getText() + ((TextView) view.findViewById(R.id.h2t)).getText() + a3.f181960a.getString(R.string.fwg, ((TextView) view.findViewById(R.id.h2r)).getText()) + ((TextView) view.findViewById(R.id.h2s)).getText();
    }
}
