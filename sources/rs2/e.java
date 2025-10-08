package rs2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gl.n8;

/* loaded from: classes9.dex */
public abstract class e extends js2.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f349019b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(fVar);
        this.f349019b = fVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        int i16;
        d dVar = (d) eVar;
        f fVar = (f) gVar;
        View view = dVar.f348997a;
        f fVar2 = this.f349019b;
        e3.h(view, fVar2.f283906d);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(dVar.f348998b, fVar.f349035s);
        e3.a(fVar.f349036t, dVar.f348999c);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).aa(dVar.f348999c, fVar.f349035s, is4.a.h(context, R.dimen.f36511cs));
        e3.a(fVar.f349037u, dVar.f349000d);
        if (x8.K0(fVar.f349038v)) {
            dVar.f349003g.setVisibility(8);
        } else {
            e3.b("@" + fVar.f349038v, dVar.f349003g);
        }
        if (d3.g4(fVar2.f349035s)) {
            n8 n8VarGa = ((ox0.t1) ((mx0.y) bv4.n0.c(mx0.y.class))).ga(fVar2.f349035s);
            if (n8VarGa == null || !((i16 = n8VarGa.field_kefuType) == 2 || i16 == 3)) {
                dVar.f349001e.setVisibility(8);
            } else {
                dVar.f349001e.setVisibility(0);
            }
        }
        if (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ga(fVar2.f349035s)) {
            dVar.f349002f.setVisibility(0);
        } else {
            dVar.f349001e.setVisibility(8);
            dVar.f349002f.setVisibility(8);
        }
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bbw, viewGroup, false);
        d dVar = this.f349019b.f349039w;
        dVar.f348998b = (ImageView) viewInflate.findViewById(R.id.a_4);
        dVar.f348999c = (TextView) viewInflate.findViewById(R.id.odf);
        dVar.f349000d = (TextView) viewInflate.findViewById(R.id.cut);
        dVar.f349003g = (TextView) viewInflate.findViewById(R.id.hhi);
        dVar.f348997a = viewInflate.findViewById(R.id.d0v);
        dVar.f349001e = (ImageView) viewInflate.findViewById(R.id.hhr);
        dVar.f349002f = (ImageView) viewInflate.findViewById(R.id.f40302sj1);
        viewInflate.setTag(dVar);
        return viewInflate;
    }
}
