package w02;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.sl0;
import wq4.vl0;

/* loaded from: classes7.dex */
public class g0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final int f388175f;

    /* renamed from: g, reason: collision with root package name */
    public final String f388176g;

    public g0(fa faVar) {
        super(faVar);
        this.f388175f = is4.a.h(faVar.f95260a, R.dimen.f36587ew);
        this.f388176g = faVar.f95260a.getString(R.string.cbz);
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Throwable {
        View viewInflate;
        f0 f0Var;
        Context context = viewGroup.getContext();
        if (view == null) {
            f0Var = new f0();
            viewInflate = View.inflate(context, R.layout.abb, null);
            a(viewInflate, f0Var, d2Var);
            f0Var.f388162k = (ImageView) viewInflate.findViewById(R.id.dum);
            f0Var.f388163l = (TextView) viewInflate.findViewById(R.id.dwp);
            ((TextView) viewInflate.findViewById(R.id.f40899du0)).setVisibility(8);
            TextView textView = (TextView) viewInflate.findViewById(R.id.dvy);
            f0Var.f388164m = textView;
            textView.setVisibility(0);
            c.h(f0Var.f388162k, 11);
        } else {
            viewInflate = view;
            f0Var = (f0) view.getTag();
        }
        f(f0Var, d2Var);
        sl0 sl0Var = d2Var.field_favProto.f410854y;
        TextView textView2 = f0Var.f388163l;
        String str = sl0Var.f409983d;
        if (str == null) {
            str = "";
        }
        textView2.setText(str);
        TextView textView3 = f0Var.f388164m;
        String strV = o1.v(context, d2Var.field_favProto.f410836d.f395719w);
        if (strV == null) {
            strV = this.f388176g;
        }
        textView3.setText(strV);
        fa faVar = this.f388128c;
        ImageView imageView = f0Var.f388162k;
        int i16 = this.f388175f;
        faVar.c(imageView, null, d2Var, R.raw.app_attach_file_icon_unknow, i16, i16);
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        f0 f0Var = (f0) view.getTag();
        Context context = view.getContext();
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, f0Var.f388165a, vl0Var);
    }
}
