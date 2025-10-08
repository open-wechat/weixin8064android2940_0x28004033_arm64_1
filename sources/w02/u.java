package w02;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.ea;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vz1.d2;
import vz1.s3;
import wq4.il0;
import wq4.tl0;
import wq4.vl0;

/* loaded from: classes7.dex */
public class u extends c {
    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Resources.NotFoundException {
        View viewInflate;
        t tVar;
        Context context = viewGroup.getContext();
        if (view == null) {
            tVar = new t();
            viewInflate = View.inflate(context, R.layout.abc, null);
            a(viewInflate, tVar, d2Var);
            tVar.f388223k = (ImageView) viewInflate.findViewById(R.id.dum);
            tVar.f388224l = (TextView) viewInflate.findViewById(R.id.dwp);
            tVar.f388225m = (TextView) viewInflate.findViewById(R.id.f40900du3);
            c.j(tVar.f388224l, d2Var);
        } else {
            viewInflate = view;
            tVar = (t) view.getTag();
        }
        f(tVar, d2Var);
        tVar.f388223k.setImageResource(R.drawable.f38271bi4);
        tl0 tl0Var = d2Var.field_favProto;
        il0 il0Var = tl0Var.f410840h;
        String str = tl0Var.f410844o;
        String str2 = "";
        if (!x8.K0(str)) {
            TextView textView = tVar.f388224l;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = tVar.f388224l.getContext();
            float textSize = tVar.f388224l.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str, textSize));
            if (ea.c(l(il0Var))) {
                tVar.f388225m.setText(l(il0Var));
            } else {
                TextView textView2 = tVar.f388225m;
                if (il0Var == null) {
                    m2.j("MicroMsg.FavBaseListItem", "getLabel but locItem is null", null);
                } else {
                    str2 = il0Var.f401693m;
                }
                textView2.setText(str2);
            }
        } else if (ea.c(l(il0Var))) {
            tVar.f388224l.setText(l(il0Var));
            TextView textView3 = tVar.f388225m;
            if (il0Var == null) {
                m2.j("MicroMsg.FavBaseListItem", "getLabel but locItem is null", null);
            } else {
                str2 = il0Var.f401693m;
            }
            textView3.setText(str2);
        } else {
            TextView textView4 = tVar.f388224l;
            if (il0Var == null) {
                m2.j("MicroMsg.FavBaseListItem", "getLabel but locItem is null", null);
            } else {
                str2 = il0Var.f401693m;
            }
            textView4.setText(str2);
            tVar.f388225m.setVisibility(8);
        }
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        if (i9.SessionLocation.k(view.getContext(), null)) {
            t tVar = (t) view.getTag();
            Context context = view.getContext();
            ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, tVar.f388165a, vl0Var);
        }
    }

    public final String l(il0 il0Var) {
        if (il0Var != null) {
            return il0Var.f401695o;
        }
        m2.j("MicroMsg.FavBaseListItem", "getPoiname but locItem is null", null);
        return "";
    }
}
