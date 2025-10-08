package ey2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class t1 implements di5.l {
    public t1(v1 v1Var) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        return ((TextView) view.findViewById(R.id.h57)).getText().toString() + ((Object) ((TextView) view.findViewById(R.id.h56)).getText());
    }
}
