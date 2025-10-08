package w02;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.ui.MMImageView;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.em0;
import wq4.vl0;

/* loaded from: classes7.dex */
public class n0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final int f388205f;

    /* renamed from: g, reason: collision with root package name */
    public final String f388206g;

    public n0(fa faVar) {
        super(faVar);
        this.f388205f = is4.a.h(faVar.f95260a, R.dimen.f36587ew);
        this.f388206g = "";
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Throwable {
        View viewInflate;
        m0 m0Var;
        Context context = viewGroup.getContext();
        if (view == null) {
            m0Var = new m0();
            viewInflate = View.inflate(context, R.layout.abb, null);
            a(viewInflate, m0Var, d2Var);
            m0Var.f388198k = (MMImageView) viewInflate.findViewById(R.id.dum);
            m0Var.f388199l = (TextView) viewInflate.findViewById(R.id.dwp);
            m0Var.f388200m = (TextView) viewInflate.findViewById(R.id.f40899du0);
            TextView textView = (TextView) viewInflate.findViewById(R.id.dvy);
            m0Var.f388201n = textView;
            textView.setVisibility(0);
            c.j(m0Var.f388199l, d2Var);
        } else {
            viewInflate = view;
            m0Var = (m0) view.getTag();
        }
        f(m0Var, d2Var);
        em0 em0Var = d2Var.field_favProto.C;
        if (em0Var != null) {
            TextView textView2 = m0Var.f388199l;
            String str = em0Var.f398288d;
            if (str == null) {
                str = "";
            }
            textView2.setText(str);
            TextView textView3 = m0Var.f388200m;
            String str2 = em0Var.f398290f;
            textView3.setText(str2 != null ? str2 : "");
        } else {
            m0Var.f388199l.setText("");
            m0Var.f388200m.setText("");
        }
        TextView textView4 = m0Var.f388201n;
        String strV = o1.v(context, d2Var.field_favProto.f410836d.f395719w);
        if (strV == null) {
            strV = this.f388206g;
        }
        textView4.setText(strV);
        fa faVar = this.f388128c;
        MMImageView mMImageView = m0Var.f388198k;
        int i16 = this.f388205f;
        faVar.c(mMImageView, null, d2Var, R.raw.app_attach_file_icon_unknow, i16, i16);
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        m0 m0Var = (m0) view.getTag();
        Context context = view.getContext();
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, m0Var.f388165a, vl0Var);
    }
}
