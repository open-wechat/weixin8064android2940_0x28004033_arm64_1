package ey2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public class q implements di5.l {
    public q(p pVar) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        return ((TextView) view.findViewById(R.id.h2k)).getText() + a3.f181960a.getString(R.string.fwh, ((TextView) view.findViewById(R.id.h2i)).getText());
    }
}
