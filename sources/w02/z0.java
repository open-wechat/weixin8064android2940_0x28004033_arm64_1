package w02;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.vl0;

/* loaded from: classes7.dex */
public class z0 extends c {
    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Resources.NotFoundException {
        View viewInflate;
        y0 y0Var;
        Context context = viewGroup.getContext();
        if (view == null) {
            y0Var = new y0();
            viewInflate = View.inflate(context, R.layout.abl, null);
            a(viewInflate, y0Var, d2Var);
            y0Var.f388242k = (TextView) viewInflate.findViewById(R.id.dwp);
        } else {
            viewInflate = view;
            y0Var = (y0) view.getTag();
        }
        f(y0Var, d2Var);
        float f16 = o1.G(d2Var).f416120y / 1000.0f;
        if (f16 < 1.0f) {
            f16 = 1.0f;
        }
        if (f16 > 60.0f) {
            f16 = 60.0f;
        }
        TextView textView = y0Var.f388242k;
        Context context2 = this.f388128c.f95260a;
        textView.setText(iRound <= 0 ? context2.getString(R.string.f47157ce0, 0) : context2.getString(R.string.f47157ce0, Integer.valueOf(iRound)));
        c.j(y0Var.f388242k, d2Var);
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        y0 y0Var = (y0) view.getTag();
        Context context = view.getContext();
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, y0Var.f388165a, vl0Var);
    }
}
