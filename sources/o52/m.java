package o52;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import b32.a1;
import b32.g1;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.plugin.fts.ui.i3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import es2.a0;
import o10.d0;
import pp2.f5;
import rt.z;

/* loaded from: classes9.dex */
public class m extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ o f316648b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar) {
        super(oVar);
        this.f316648b = oVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        n nVar = (n) eVar;
        o oVar = (o) gVar;
        q10.t tVar = (q10.t) n0.c(q10.t.class);
        View view = nVar.f316649a;
        o oVar2 = this.f316648b;
        boolean z16 = oVar2.f283906d;
        ((d0) tVar).getClass();
        e3.h(view, z16);
        ((w) ((z) n0.c(z.class))).aa(nVar.f316650b, oVar.f316659u);
        q10.t tVar2 = (q10.t) n0.c(q10.t.class);
        CharSequence charSequence = oVar.f316660v;
        TextView textView = nVar.f316651c;
        ((d0) tVar2).getClass();
        e3.a(charSequence, textView);
        q10.t tVar3 = (q10.t) n0.c(q10.t.class);
        CharSequence charSequence2 = oVar.f316661w;
        TextView textView2 = nVar.f316652d;
        ((d0) tVar3).getClass();
        e3.a(charSequence2, textView2);
        q10.t tVar4 = (q10.t) n0.c(q10.t.class);
        String str = oVar.f316662x;
        TextView textView3 = nVar.f316653e;
        ((d0) tVar4).getClass();
        e3.a(str, textView3);
        ImageView imageView = nVar.f316654f;
        if (imageView == null) {
            m2.j("MicroMsg.FTS.FTSFinderFollowerDataItem", "viewHolder.verifyIV = null.", null);
            return;
        }
        s1 s1Var = oVar2.f316655q;
        if (s1Var == null || s1Var.field_authInfo == null) {
            imageView.setVisibility(8);
            return;
        }
        ((f5) n0.c(f5.class)).getClass();
        g1.f11555a.b(nVar.f316654f, oVar2.f316655q.field_authInfo, 1);
        nVar.f316654f.setVisibility(0);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bc8, viewGroup, false);
        n nVar = this.f316648b.f316663y;
        nVar.f316650b = (ImageView) viewInflate.findViewById(R.id.a_4);
        nVar.f316651c = (TextView) viewInflate.findViewById(R.id.odf);
        nVar.f316652d = (TextView) viewInflate.findViewById(R.id.cut);
        nVar.f316653e = (TextView) viewInflate.findViewById(R.id.hhi);
        nVar.f316649a = viewInflate.findViewById(R.id.d0v);
        nVar.f316654f = (ImageView) viewInflate.findViewById(R.id.ox3);
        viewInflate.setTag(nVar);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        o oVar = (o) gVar;
        String str = oVar.f316659u;
        if (!x8.K0(str)) {
            a(this.f316648b.g(), oVar.f316657s);
            Intent intent = new Intent();
            boolean zEquals = str.equals(((k00.f) ((l00.e) n0.c(l00.e.class))).sa(context));
            intent.putExtra("finder_username", str);
            a1 a1Var = a1.f11528a;
            if (zEquals) {
                ((f5) n0.c(f5.class)).getClass();
                a1Var.u(context, intent, 30, 20);
            } else {
                ((w6) ((f5) n0.c(f5.class))).Rb(30, 20, 32, intent);
                ((f5) n0.c(f5.class)).getClass();
                a1Var.t(context, intent);
            }
        }
        s1 s1Var = oVar.f316655q;
        String str2 = s1Var != null ? s1Var.field_avatarUrl : "";
        a0 a0Var = (a0) n0.c(a0.class);
        String str3 = oVar.f316659u;
        String string = oVar.f316660v.toString();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(ns2.g.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((i3) a0Var).aa(str3, string, str2, 31, ((ns2.g) c1VarA).Q3());
        ((i3) ((a0) n0.c(a0.class))).da(oVar);
        return true;
    }
}
