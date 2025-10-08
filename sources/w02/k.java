package w02;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import java.util.Set;
import nt0.b2;
import r53.i3;
import rg0.j1;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.vl0;

/* loaded from: classes7.dex */
public class k extends c {
    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Resources.NotFoundException {
        View viewInflate;
        j jVar;
        Context context = viewGroup.getContext();
        if (view == null) {
            jVar = new j();
            viewInflate = View.inflate(context, R.layout.abb, null);
            a(viewInflate, jVar, d2Var);
            jVar.f388187k = (ImageView) viewInflate.findViewById(R.id.dum);
            TextView textView = (TextView) viewInflate.findViewById(R.id.dwp);
            jVar.f388188l = textView;
            textView.setSingleLine(false);
            jVar.f388188l.setMaxLines(2);
            jVar.f388189m = (TextView) viewInflate.findViewById(R.id.f40899du0);
            jVar.f388190n = (TextView) viewInflate.findViewById(R.id.dvy);
        } else {
            viewInflate = view;
            jVar = (j) view.getTag();
        }
        f(jVar, d2Var);
        b8 b8VarP3 = ((u1) ((i3) j1.s(i3.class))).Ka().P3(o1.G(d2Var).f416081f);
        String str = b8VarP3.f183259a;
        if (str == null || str.length() <= 0) {
            m2.e("MicroMsg.FavCardListItem", "parse possible friend msg failed", null);
        }
        if (x8.K0(l(b8VarP3))) {
            jVar.f388189m.setVisibility(8);
        } else {
            jVar.f388189m.setText(l(b8VarP3));
        }
        jVar.f388190n.setText(R.string.cay);
        jVar.f388190n.setVisibility(0);
        ImageView imageView = jVar.f388187k;
        String str2 = b8VarP3.f183259a;
        if (x8.K0(str2)) {
            imageView.setImageResource(R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str2);
        }
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        j jVar = (j) view.getTag();
        Context context = view.getContext();
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, jVar.f388165a, vl0Var);
    }

    public String l(b8 b8Var) {
        String str = b8Var.f183261c;
        boolean z16 = false;
        if (x8.K0(str)) {
            str = b8Var.f183259a;
            if (d3.y3(str) || d3.u4(str)) {
                z16 = true;
            }
        }
        boolean z17 = (z16 || ((u1) ((i3) j1.s(i3.class))).fa().h(str)) ? z16 : true;
        int i16 = b8Var.f183275q;
        Set set = b2.f314095a;
        return (z17 || d3.C3(i16)) ? "" : str;
    }
}
