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
import vz1.d2;
import vz1.o1;
import vz1.s3;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class z extends c {

    /* renamed from: f, reason: collision with root package name */
    public final int f388243f;

    /* renamed from: g, reason: collision with root package name */
    public final Set f388244g;

    /* renamed from: h, reason: collision with root package name */
    public final View.OnClickListener f388245h;

    public z(fa faVar) {
        super(faVar);
        this.f388245h = new x(this);
        this.f388243f = is4.a.h(faVar.f95260a, R.dimen.f36587ew);
        this.f388244g = new HashSet();
    }

    public static void l(z zVar, ImageView imageView) {
        HashSet hashSet = (HashSet) zVar.f388244g;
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
        View viewInflate;
        y yVar;
        Context context = viewGroup.getContext();
        if (view == null) {
            yVar = new y();
            viewInflate = View.inflate(context, R.layout.abb, null);
            a(viewInflate, yVar, d2Var);
            yVar.f388238k = (ImageView) viewInflate.findViewById(R.id.dum);
            yVar.f388240m = (TextView) viewInflate.findViewById(R.id.dwp);
            yVar.f388241n = (TextView) viewInflate.findViewById(R.id.f40899du0);
            yVar.f388239l = (ImageView) viewInflate.findViewById(R.id.dur);
            ((TextView) viewInflate.findViewById(R.id.dvy)).setVisibility(8);
            yVar.f388239l.setOnClickListener(this.f388245h);
            yVar.f388239l.setVisibility(0);
            ((HashSet) this.f388244g).add(yVar.f388239l);
        } else {
            try {
                viewInflate = view;
                yVar = (y) view.getTag();
            } catch (Exception e16) {
                m2.e("MicroMsg.FavBaseListItem", "invalid type, message:" + e16.getMessage(), null);
                return view;
            }
        }
        f(yVar, d2Var);
        zk0 zk0VarG = o1.G(d2Var);
        yVar.f388240m.setText(zk0VarG.f416077d);
        c.h(yVar.f388238k, 7);
        yVar.f388167c.setText(zk0VarG.f416081f);
        yVar.f388241n.setVisibility(0);
        fa faVar = this.f388128c;
        ImageView imageView = yVar.f388238k;
        int i16 = this.f388243f;
        faVar.c(imageView, zk0VarG, d2Var, R.raw.app_attach_file_icon_music, i16, i16);
        yVar.f388239l.setTag(d2Var);
        if (o1.f0(zk0VarG)) {
            yVar.f388239l.setImageResource(R.drawable.as6);
            yVar.f388239l.setContentDescription(context.getString(R.string.f46482x5));
        } else {
            yVar.f388239l.setImageResource(R.drawable.as8);
            yVar.f388239l.setContentDescription(context.getString(R.string.f46491xf));
        }
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        if (i9.SessionMusic.k(view.getContext(), null)) {
            y yVar = (y) view.getTag();
            Context context = view.getContext();
            ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, yVar.f388165a, vl0Var);
        }
    }

    @Override // w02.c
    public void g(g gVar) {
    }
}
