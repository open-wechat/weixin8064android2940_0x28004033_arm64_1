package w02;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import vz1.d2;
import vz1.g4;
import vz1.o1;
import vz1.s3;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class m extends c {
    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Resources.NotFoundException {
        View viewInflate;
        l lVar;
        String strL;
        Context context = viewGroup.getContext();
        if (view == null) {
            lVar = new l();
            viewInflate = View.inflate(context, R.layout.abc, null);
            a(viewInflate, lVar, d2Var);
            lVar.f388194k = (ImageView) viewInflate.findViewById(R.id.dum);
            lVar.f388195l = (TextView) viewInflate.findViewById(R.id.dwp);
            lVar.f388196m = (TextView) viewInflate.findViewById(R.id.f40900du3);
        } else {
            viewInflate = view;
            lVar = (l) view.getTag();
        }
        f(lVar, d2Var);
        zk0 zk0VarG = o1.G(d2Var);
        String strSubstring = d2Var.field_favProto.f410846q;
        if (x8.K0(strSubstring) || (d2Var.f387299u1 && zk0VarG != null)) {
            strSubstring = zk0VarG.f416077d;
        }
        if (x8.K0(strSubstring)) {
            lVar.f388195l.setText("");
            lVar.f388196m.setText(o1.L(zk0VarG.R));
        } else {
            int iLastIndexOf = strSubstring.lastIndexOf(".");
            if (iLastIndexOf != -1) {
                String upperCase = strSubstring.substring(iLastIndexOf + 1).toUpperCase();
                strSubstring = strSubstring.substring(0, iLastIndexOf);
                strL = upperCase + " " + o1.L(zk0VarG.R);
            } else {
                strL = o1.L(zk0VarG.R);
            }
            lVar.f388195l.setText(strSubstring);
            lVar.f388196m.setText(strL);
        }
        if (zk0VarG.O1 == 2) {
            lVar.f388196m.setText(">" + ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Db() + "MB");
        }
        c.j(lVar.f388195l, d2Var);
        lVar.f388194k.setImageResource(com.tencent.mm.plugin.fav.ui.o1.d(zk0VarG.K));
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        d2 d2Var = ((l) view.getTag()).f388165a;
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(view.getContext(), d2Var, vl0Var);
    }
}
