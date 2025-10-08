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
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import pa0.m4;
import vj.k9;
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.al0;
import wq4.rh4;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class s0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final int f388220f;

    /* renamed from: g, reason: collision with root package name */
    public final Set f388221g;

    /* renamed from: h, reason: collision with root package name */
    public final View.OnClickListener f388222h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(fa imageServer) {
        super(imageServer);
        kotlin.jvm.internal.o.g(imageServer, "imageServer");
        this.f388222h = new r0(imageServer, this);
        this.f388220f = is4.a.h(imageServer.f95260a, R.dimen.f36587ew);
        this.f388221g = new HashSet();
    }

    public static final void l(s0 s0Var, ImageView imageView) {
        HashSet hashSet = (HashSet) s0Var.f388221g;
        m2.j("MicroMsg.FavTingMusicListItem", "mask iv set size is %d", Integer.valueOf(hashSet.size()));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ImageView imageView2 = (ImageView) it.next();
            if (imageView2 == imageView) {
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.as6);
                }
            } else if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.as8);
            }
        }
    }

    @Override // w02.c
    public Integer c(zk0 zk0Var) {
        return Integer.valueOf(R.raw.fav_type_music);
    }

    @Override // w02.c
    public View d(View view, ViewGroup parent, d2 d2Var) throws Throwable {
        View view2;
        q0 q0Var;
        ImageView imageView;
        TextView textView;
        String string;
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (view == null) {
            q0 q0Var2 = new q0();
            View viewInflate = View.inflate(context, R.layout.abb, null);
            a(viewInflate, q0Var2, d2Var);
            View viewFindViewById = viewInflate.findViewById(R.id.dum);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            q0Var2.f388214k = (ImageView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(R.id.dwp);
            kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            q0Var2.f388216m = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(R.id.f40899du0);
            kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            View viewFindViewById4 = viewInflate.findViewById(R.id.dur);
            kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            q0Var2.f388215l = (ImageView) viewFindViewById4;
            View viewFindViewById5 = viewInflate.findViewById(R.id.dvy);
            kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewFindViewById5).setVisibility(8);
            ImageView imageView2 = q0Var2.f388215l;
            if (imageView2 != null) {
                imageView2.setOnClickListener(this.f388222h);
            }
            ImageView imageView3 = q0Var2.f388215l;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ((HashSet) this.f388221g).add(q0Var2.f388215l);
            c.i(q0Var2.f388214k, 32, o1.G(d2Var));
            q0Var = q0Var2;
            view2 = viewInflate;
        } else {
            try {
                Object tag = view.getTag();
                view2 = view;
                q0Var = tag instanceof q0 ? (q0) tag : null;
            } catch (Exception e16) {
                m2.e("MicroMsg.FavTingMusicListItem", "invalid type, message:" + e16.getMessage(), null);
                return view;
            }
        }
        if (q0Var == null) {
            return view2;
        }
        f(q0Var, d2Var);
        zk0 zk0VarG = o1.G(d2Var);
        if (zk0VarG == null) {
            m2.s("MicroMsg.FavTingMusicListItem", "getView, data item is null", null);
            return view2;
        }
        String str = zk0VarG.f416077d;
        String str2 = zk0VarG.f416081f;
        al0 al0Var = zk0VarG.A1;
        rh4 rh4Var = al0Var != null ? al0Var.C : null;
        String string2 = rh4Var != null ? rh4Var.getString(4) : null;
        boolean z16 = true;
        if (!(string2 == null || string2.length() == 0)) {
            if (rh4Var == null || (string = rh4Var.getString(4)) == null) {
                string = "";
            }
            str2 = string;
        }
        if (rh4Var != null) {
            rh4Var.getString(16);
        }
        TextView textView2 = q0Var.f388216m;
        if (textView2 != null) {
            textView2.setText(str);
        }
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (!z16 && (textView = q0Var.f388167c) != null) {
            textView.setText(str2);
        }
        if (zk0VarG.A1 == null) {
            zk0VarG.A1 = new al0();
        }
        al0 al0Var2 = zk0VarG.A1;
        if (al0Var2.C == null) {
            al0Var2.C = new rh4();
        }
        fa faVar = this.f388128c;
        ImageView imageView4 = q0Var.f388214k;
        int iBa = ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).Ba();
        int i16 = this.f388220f;
        faVar.c(imageView4, zk0VarG, d2Var, iBa, i16, i16);
        ImageView imageView5 = q0Var.f388215l;
        if (imageView5 != null) {
            imageView5.setTag(d2Var);
        }
        ImageView imageView6 = q0Var.f388215l;
        if (imageView6 != null) {
            imageView6.setVisibility(0);
        }
        if (o1.f0(zk0VarG)) {
            ImageView imageView7 = q0Var.f388215l;
            if (imageView7 != null) {
                imageView7.setImageResource(R.drawable.as6);
            }
            ImageView imageView8 = q0Var.f388215l;
            if (imageView8 != null) {
                imageView8.setContentDescription(context.getString(R.string.f46482x5));
            }
        } else {
            ImageView imageView9 = q0Var.f388215l;
            if (imageView9 != null) {
                imageView9.setImageResource(R.drawable.as8);
            }
            ImageView imageView10 = q0Var.f388215l;
            if (imageView10 != null) {
                imageView10.setContentDescription(context.getString(R.string.f46491xf));
            }
        }
        if (rh4Var != null && rh4Var.getInteger(18) > 0) {
            k9 k9Var = (k9) bv4.n0.c(k9.class);
            int integer = rh4Var.getInteger(18);
            ((m4) k9Var).getClass();
            if (!c94.v.b(context, integer, false) && (imageView = q0Var.f388215l) != null) {
                imageView.setVisibility(8);
            }
        }
        return view2;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        kotlin.jvm.internal.o.g(view, "view");
        if (i9.SessionMusic.k(view.getContext(), null)) {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.listitem.FavTingMusicListItem.FavTingMusicHolder");
            ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(view.getContext(), ((q0) tag).f388165a, vl0Var);
        }
    }

    @Override // w02.c
    public void g(g holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
