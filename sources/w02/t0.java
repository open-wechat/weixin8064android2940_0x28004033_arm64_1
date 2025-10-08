package w02;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import vz1.d2;
import wq4.vl0;

/* loaded from: classes7.dex */
public class t0 extends c {
    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) {
        return new View(viewGroup.getContext());
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        if (view != null) {
            co.a.makeText(view.getContext(), R.string.cdu, 0).show();
        }
    }
}
