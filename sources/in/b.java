package in;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.vfs.w6;
import h21.b5;
import h21.m3;

/* loaded from: classes7.dex */
public final class b implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.y f271128a;

    /* renamed from: b, reason: collision with root package name */
    public dx4.a f271129b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.y yVar = this.f271128a;
        View view = yVar != null ? yVar.f263049a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8m, (ViewGroup) null);
        this.f271128a = new hl.y(viewInflate);
        c(null, this.f271129b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        dx4.a aVar = (dx4.a) pVar;
        dx4.a aVar2 = this.f271129b;
        this.f271129b = aVar;
        c(aVar2, aVar);
    }

    public final void c(dx4.a aVar, dx4.a aVar2) {
        String strT;
        String strY;
        String strZ;
        zm4.a aVarO;
        zm4.a aVarO2;
        hl.y yVar = this.f271128a;
        bn4.b bVarK = aVar2 != null ? aVar2.k() : null;
        if (aVar2 == null || yVar == null || bVarK == null) {
            return;
        }
        View view = yVar.f263049a;
        Context context = view.getContext();
        int i16 = bVarK.f17155e;
        int i17 = i16 + 38;
        zm4.d dVar = (zm4.d) bVarK.getCustom(i17);
        if (dVar == null || (strT = dVar.t()) == null) {
            strT = "";
        }
        b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(strT);
        String string = b5VarDa != null ? b5VarDa.field_nickname : bVarK.getString(i16 + 12);
        if (b5VarDa != null) {
            strY = b5VarDa.field_smallHeadURL;
        } else {
            zm4.d dVar2 = (zm4.d) bVarK.getCustom(i17);
            if (dVar2 == null || (strY = dVar2.y()) == null) {
                strY = "";
            }
        }
        zm4.d dVar3 = (zm4.d) bVarK.getCustom(i17);
        String sourceName = (dVar3 == null || (aVarO2 = dVar3.o()) == null) ? null : aVarO2.getSourceName();
        zm4.d dVar4 = (zm4.d) bVarK.getCustom(i17);
        String strK = (dVar4 == null || (aVarO = dVar4.o()) == null) ? null : aVarO.k();
        if (!x8.K0(sourceName) && !x8.K0(strK)) {
            string = sourceName;
        }
        if (!x8.K0(sourceName) && !x8.K0(strK)) {
            strY = strK;
        }
        int iH = is4.a.h(context, R.dimen.f36490c9);
        pe0.k kVar = new pe0.k(iH, iH);
        kVar.f326714d = 0.5f;
        kVar.f326715e = R.drawable.bhm;
        pe0.n0 n0Var = (pe0.n0) bv4.n0.c(pe0.n0.class);
        if (yVar.f263052d == null) {
            yVar.f263052d = (ImageView) view.findViewById(R.id.ne8);
        }
        ImageView imageView = yVar.f263052d;
        kotlin.jvm.internal.o.f(imageView, "getSourceIv(...)");
        if (strY == null) {
            strY = "";
        }
        ((qy2.g) n0Var).aa(imageView, strY, kVar);
        int iH2 = is4.a.h(context, R.dimen.f36535df);
        pe0.k kVar2 = new pe0.k(iH2, iH2);
        if (w6.k(aVar2.m())) {
            pe0.n0 n0Var2 = (pe0.n0) bv4.n0.c(pe0.n0.class);
            MMImageView mMImageViewA = yVar.a();
            kotlin.jvm.internal.o.f(mMImageViewA, "getThumbIv(...)");
            ((qy2.g) n0Var2).da(mMImageViewA, aVar2.m(), kVar2);
        } else {
            zm4.d dVar5 = (zm4.d) bVarK.getCustom(i17);
            if (x8.K0(dVar5 != null ? dVar5.z() : null)) {
                bn4.a aVar3 = (bn4.a) bVarK.getCustom(i16 + 8);
                if (aVar3 != null) {
                    StringBuilder sb6 = new StringBuilder("appcoverthumbdown_");
                    String strR = aVar3.r();
                    String strA = Boolean.valueOf(strR.length() > 0).booleanValue() ? strR : null;
                    if (strA == null) {
                        strA = aVar3.A();
                    }
                    sb6.append(strA);
                    iu0.a aVar4 = new iu0.a(sb6.toString());
                    if (x8.K0(aVar3.A())) {
                        aVar4.a(aVar3.k());
                        aVar4.c(aVar3.r());
                        aVar4.b(aVar3.p());
                        aVar4.f272436d = 3;
                    } else {
                        aVar4.a(aVar3.x());
                        aVar4.c(aVar3.A());
                        aVar4.b(aVar3.z());
                        String strW = aVar3.w();
                        kotlin.jvm.internal.o.g(strW, "<set-?>");
                        aVar4.f272443k = strW;
                        aVar4.f272436d = 19;
                    }
                    hn.b.a(aVar4, yVar.a(), kVar2);
                }
            } else {
                wt0.b bVar = wt0.d0.f417016a;
                MMImageView mMImageViewA2 = yVar.a();
                zm4.d dVar6 = (zm4.d) bVarK.getCustom(i17);
                if (dVar6 == null || (strZ = dVar6.z()) == null) {
                    strZ = "";
                }
                bVar.b(mMImageViewA2, strZ, null, null);
            }
        }
        if (yVar.f263053e == null) {
            yVar.f263053e = (MMTextView) view.findViewById(R.id.odf);
        }
        MMTextView mMTextView = yVar.f263053e;
        int i18 = bVarK.f437858d;
        String string2 = bVarK.getString(i18 + 2);
        if (string2 == null) {
            string2 = "";
        }
        mMTextView.setText(string2);
        if (yVar.f263051c == null) {
            yVar.f263051c = (MMTextView) view.findViewById(R.id.cut);
        }
        MMTextView mMTextView2 = yVar.f263051c;
        String string3 = bVarK.getString(i18 + 3);
        mMTextView2.setText(string3 != null ? string3 : "");
        if (yVar.f263050b == null) {
            yVar.f263050b = (MMTextView) view.findViewById(R.id.nec);
        }
        yVar.f263050b.setText(string);
        view.setOnClickListener(new a(strT, bVarK));
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271129b;
    }
}
