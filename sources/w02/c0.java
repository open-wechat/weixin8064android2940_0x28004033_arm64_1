package w02;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.al0;
import wq4.rh4;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class c0 extends c {

    /* renamed from: f */
    public final int f388136f;

    /* renamed from: g */
    public final Set f388137g;

    /* renamed from: h */
    public final View.OnClickListener f388138h;

    public c0(fa faVar) {
        super(faVar);
        this.f388138h = new a0(this);
        this.f388136f = is4.a.h(faVar.f95260a, R.dimen.ew);
        this.f388137g = new HashSet();
    }

    public static void l(c0 c0Var, ImageView imageView) {
        HashSet hashSet = (HashSet) c0Var.f388137g;
        m2.j("MicroMsg.FavBaseListItem", "mask iv set size is %d", Integer.valueOf(hashSet.size()));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ImageView imageView2 = (ImageView) it.next();
            if (imageView2 == imageView) {
                imageView2.setImageResource(R.drawable.as6);
            } else {
                imageView2.setImageResource(R.drawable.as8);
            }
        }
    }

    @Override // w02.c
    public Integer c(zk0 zk0Var) {
        return Integer.valueOf(R.raw.fav_type_music);
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Throwable {
        View view2;
        b0 b0Var;
        String string;
        Context context = viewGroup.getContext();
        if (view == null) {
            b0 b0Var2 = new b0();
            View viewInflate = View.inflate(context, R.layout.abb, null);
            a(viewInflate, b0Var2, d2Var);
            b0Var2.f388122k = (ImageView) viewInflate.findViewById(R.id.dum);
            b0Var2.f388124m = (TextView) viewInflate.findViewById(R.id.dwp);
            b0Var2.f388125n = (TextView) viewInflate.findViewById(R.id.du0);
            b0Var2.f388123l = (ImageView) viewInflate.findViewById(R.id.dur);
            ((TextView) viewInflate.findViewById(R.id.dvy)).setVisibility(8);
            b0Var2.f388123l.setOnClickListener(this.f388138h);
            b0Var2.f388123l.setVisibility(0);
            ((HashSet) this.f388137g).add(b0Var2.f388123l);
            c.h(b0Var2.f388122k, 7);
            b0Var = b0Var2;
            view2 = viewInflate;
        } else {
            try {
                view2 = view;
                b0Var = (b0) view.getTag();
            } catch (Exception e16) {
                m2.e("MicroMsg.FavBaseListItem", "invalid type, message:" + e16.getMessage(), null);
                return view;
            }
        }
        f(b0Var, d2Var);
        if (d2Var.field_sourceType == 31) {
            TextView textView = b0Var.f388167c;
            textView.setText(textView.getContext().getString(R.string.clc));
        }
        zk0 zk0VarG = o1.G(d2Var);
        if (zk0VarG == null) {
            m2.s("MicroMsg.FavBaseListItem", "getView, data item is null", null);
            return view2;
        }
        String str = zk0VarG.f416077d;
        String string2 = zk0VarG.f416081f;
        al0 al0Var = zk0VarG.A1;
        rh4 rh4Var = al0Var != null ? al0Var.C : null;
        if (rh4Var != null) {
            if (!x8.K0(rh4Var.getString(3))) {
                string2 = rh4Var.getString(3) + context.getString(R.string.h47);
                str = str + String.format("\u00b7%s", zk0VarG.f416081f);
            } else if (!x8.K0(rh4Var.getString(4))) {
                string2 = rh4Var.getString(4);
            }
            string = rh4Var.getString(2);
            if (x8.K0(string)) {
                string = rh4Var.getString(16);
            }
        } else {
            string = "";
        }
        b0Var.f388124m.setText(str);
        if (!x8.K0(string2)) {
            b0Var.f388167c.setText(string2);
            b0Var.f388125n.setVisibility(0);
        }
        if (zk0VarG.A1 == null) {
            zk0VarG.A1 = new al0();
        }
        al0 al0Var2 = zk0VarG.A1;
        if (al0Var2.C == null) {
            al0Var2.C = new rh4();
        }
        if (x8.K0(string)) {
            fa faVar = this.f388128c;
            ImageView imageView = b0Var.f388122k;
            int i16 = this.f388136f;
            faVar.c(imageView, zk0VarG, d2Var, R.raw.app_attach_file_icon_music, i16, i16);
        } else {
            wu0.f fVar = new wu0.f();
            String strC = pa3.c.c(string.hashCode() + "", false);
            fVar.f417285f = strC;
            fVar.f417281b = true;
            fVar.f417299t = true;
            fVar.f417280a = true;
            fVar.f417298s = true;
            fVar.f417300u = is4.a.b(context, 2);
            vu0.a.b().h(string, b0Var.f388122k, fVar.a());
            zk0VarG.A1.C.set(13, strC);
        }
        b0Var.f388123l.setTag(d2Var);
        if (o1.f0(zk0VarG)) {
            b0Var.f388123l.setImageResource(R.drawable.as6);
            b0Var.f388123l.setContentDescription(context.getString(R.string.x5));
        } else {
            b0Var.f388123l.setImageResource(R.drawable.as8);
            b0Var.f388123l.setContentDescription(context.getString(R.string.xf));
        }
        return view2;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        if (i9.SessionMusic.k(view.getContext(), null)) {
            b0 b0Var = (b0) view.getTag();
            Context context = view.getContext();
            ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, b0Var.f388165a, vl0Var);
        }
    }

    @Override // w02.c
    public void g(g gVar) {
    }
}
