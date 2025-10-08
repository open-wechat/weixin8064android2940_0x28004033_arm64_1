package w02;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import java.security.NoSuchAlgorithmException;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class s extends c {
    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Resources.NotFoundException, NoSuchAlgorithmException {
        View viewInflate;
        r rVar;
        Context context = viewGroup.getContext();
        b(viewGroup);
        if (view == null) {
            rVar = new r();
            viewInflate = View.inflate(context, R.layout.abh, null);
            a(viewInflate, rVar, d2Var);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.duu);
            rVar.f388217k = imageView;
            k(imageView);
        } else {
            viewInflate = view;
            rVar = (r) view.getTag();
        }
        f(rVar, d2Var);
        c.j(rVar.f388217k, d2Var);
        zk0 zk0VarG = o1.G(d2Var);
        ImageView imageView2 = rVar.f388217k;
        int i16 = this.f388126a;
        fa.d(imageView2, R.raw.fav_list_img_default, zk0VarG, d2Var, false, i16, i16);
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        r rVar = (r) view.getTag();
        Context context = view.getContext();
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, rVar.f388165a, vl0Var);
    }
}
