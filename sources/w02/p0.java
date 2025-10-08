package w02;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import vz1.d2;
import vz1.s3;
import wq4.vl0;

/* loaded from: classes7.dex */
public class p0 extends c {
    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Resources.NotFoundException {
        View viewInflate;
        o0 o0Var;
        Context context = viewGroup.getContext();
        if (view == null) {
            o0Var = new o0();
            viewInflate = View.inflate(context, R.layout.abk, null);
            a(viewInflate, o0Var, d2Var);
            o0Var.f388208k = (TextView) viewInflate.findViewById(R.id.dwn);
        } else {
            viewInflate = view;
            o0Var = (o0) view.getTag();
        }
        f(o0Var, d2Var);
        String str = d2Var.field_favProto.f410848s;
        if (str == null || str.length() <= 0) {
            o0Var.f388208k.setText("");
            return viewInflate;
        }
        TextView textView = o0Var.f388208k;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = o0Var.f388208k.getContext();
        String str2 = d2Var.field_favProto.f410848s;
        float textSize = o0Var.f388208k.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str2, textSize));
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        o0 o0Var = (o0) view.getTag();
        Context context = view.getContext();
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, o0Var.f388165a, vl0Var);
    }
}
