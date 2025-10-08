package w02;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import vz1.d2;
import vz1.s3;
import wq4.sl0;
import wq4.vl0;

/* loaded from: classes7.dex */
public class w extends c {

    /* renamed from: f, reason: collision with root package name */
    public final int f388234f;

    public w(fa faVar) {
        super(faVar);
        this.f388234f = is4.a.h(faVar.f95260a, R.dimen.f36587ew);
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Throwable {
        View viewInflate;
        v vVar;
        Context context = viewGroup.getContext();
        if (view == null) {
            vVar = new v();
            viewInflate = View.inflate(context, R.layout.abb, null);
            a(viewInflate, vVar, d2Var);
            vVar.f388230k = (ImageView) viewInflate.findViewById(R.id.dum);
            vVar.f388231l = (TextView) viewInflate.findViewById(R.id.dwp);
            vVar.f388232m = (TextView) viewInflate.findViewById(R.id.f40899du0);
            ((TextView) viewInflate.findViewById(R.id.dvy)).setVisibility(8);
            c.h(vVar.f388230k, 11);
        } else {
            viewInflate = view;
            vVar = (v) view.getTag();
        }
        f(vVar, d2Var);
        sl0 sl0Var = d2Var.field_favProto.f410854y;
        TextView textView = vVar.f388231l;
        String str = sl0Var.f409983d;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        TextView textView2 = vVar.f388232m;
        String str2 = sl0Var.f409985f;
        textView2.setText(str2 != null ? str2 : "");
        vVar.f388231l.setSingleLine(false);
        vVar.f388231l.setMaxLines(2);
        fa faVar = this.f388128c;
        ImageView imageView = vVar.f388230k;
        int i16 = this.f388234f;
        faVar.c(imageView, null, d2Var, R.raw.app_attach_file_icon_unknow, i16, i16);
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        v vVar = (v) view.getTag();
        Context context = view.getContext();
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, vVar.f388165a, vl0Var);
    }
}
