package w02;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.plugin.fav.ui.p6;
import java.util.HashSet;
import java.util.LinkedList;
import rg0.j1;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class l0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f388197f;

    public l0(fa faVar) {
        super(faVar);
        this.f388197f = new HashSet();
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Throwable {
        View viewInflate;
        k0 k0Var;
        b(viewGroup);
        Context context = viewGroup.getContext();
        if (view == null) {
            k0Var = new k0();
            viewInflate = View.inflate(context, R.layout.abj, null);
            a(viewInflate, k0Var, d2Var);
            k0Var.f388192k = (ImageView) viewInflate.findViewById(R.id.duu);
            k0Var.f388193l = (TextView) viewInflate.findViewById(R.id.dx7);
            c.j(k0Var.f388192k, d2Var);
        } else {
            viewInflate = view;
            k0Var = (k0) view.getTag();
        }
        LinkedList linkedList = d2Var.field_favProto.f410838f;
        if (linkedList.size() > 0) {
            int i16 = ((zk0) linkedList.getFirst()).f416120y;
            k0Var.f388193l.setText(p6.b(context, i16));
            if (i16 <= 1) {
                HashSet hashSet = this.f388197f;
                if (!hashSet.contains(Long.valueOf(d2Var.field_localId))) {
                    hashSet.add(Long.valueOf(d2Var.field_localId));
                    j1.e().j(new j0(this, d2Var));
                }
            }
            k0Var.f388193l.setVisibility(0);
        } else {
            k0Var.f388193l.setVisibility(8);
        }
        f(k0Var, d2Var);
        zk0 zk0VarG = o1.G(d2Var);
        k(k0Var.f388192k);
        fa faVar = this.f388128c;
        ImageView imageView = k0Var.f388192k;
        int i17 = this.f388126a;
        faVar.c(imageView, zk0VarG, d2Var, R.raw.app_attach_file_icon_video, i17, i17);
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        k0 k0Var = (k0) view.getTag();
        Context context = view.getContext();
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, k0Var.f388165a, vl0Var);
    }
}
