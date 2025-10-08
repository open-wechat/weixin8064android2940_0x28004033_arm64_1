package ey2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final /* synthetic */ class p$$a implements di5.l {
    @Override // di5.l
    public final Object invoke(Object obj) {
        View view = (View) obj;
        return ((TextView) view.findViewById(R.id.h3_)).getText().toString() + ((Object) ((TextView) view.findViewById(R.id.h3a)).getText());
    }
}
