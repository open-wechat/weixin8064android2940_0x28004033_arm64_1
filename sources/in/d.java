package in;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.ui.widget.MMTextView;
import h21.b5;
import h21.m3;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class d implements yw0.n {

    /* renamed from: a */
    public hl.z f271139a;

    /* renamed from: b */
    public dx4.b f271140b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.z zVar = this.f271139a;
        View view = zVar != null ? zVar.f263065a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8n, (ViewGroup) null);
        this.f271139a = new hl.z(viewInflate);
        c(null, this.f271140b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        dx4.b bVar = (dx4.b) pVar;
        dx4.b bVar2 = this.f271140b;
        this.f271140b = bVar;
        c(bVar2, bVar);
    }

    public final void c(dx4.b bVar, dx4.b bVar2) {
        String strT;
        hl.z zVar = this.f271139a;
        bn4.b bVarK = bVar2 != null ? bVar2.k() : null;
        if (bVar2 == null || zVar == null || bVarK == null) {
            return;
        }
        View view = zVar.f263065a;
        Context context = view.getContext();
        int i16 = bVarK.f17155e;
        int i17 = i16 + 38;
        zm4.d dVar = (zm4.d) bVarK.getCustom(i17);
        if (dVar == null || (strT = dVar.t()) == null) {
            strT = "";
        }
        b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(strT);
        String string = b5VarDa != null ? b5VarDa.field_nickname : bVarK.getString(i16 + 12);
        String string2 = b5VarDa != null ? b5VarDa.field_smallHeadURL : bVarK.getString(i16 + 14);
        int iH = is4.a.h(context, R.dimen.a6);
        pe0.k kVar = new pe0.k(iH, iH);
        kVar.f326714d = 0.5f;
        kVar.f326715e = R.drawable.bhm;
        pe0.n0 n0Var = (pe0.n0) bv4.n0.c(pe0.n0.class);
        if (zVar.f263066b == null) {
            zVar.f263066b = (ImageView) view.findViewById(R.id.sde);
        }
        ImageView imageView = zVar.f263066b;
        kotlin.jvm.internal.o.f(imageView, "getAppbrandCardAvatarIv(...)");
        ((qy2.g) n0Var).aa(imageView, string2 != null ? string2 : "", kVar);
        if (zVar.f263067c == null) {
            zVar.f263067c = (MMTextView) view.findViewById(R.id.sdh);
        }
        zVar.f263067c.setText(string);
        zm4.d dVar2 = (zm4.d) bVarK.getCustom(i17);
        int iA = dVar2 != null ? dVar2.A() : 0;
        if (iA > 0) {
            MMTextView mMTextViewA = zVar.a();
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(iA / 100.0d)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            mMTextViewA.setText(str);
            zVar.a().setVisibility(0);
            if (zVar.f263068d == null) {
                zVar.f263068d = (MMTextView) view.findViewById(R.id.sdf);
            }
            zVar.f263068d.setVisibility(0);
        } else {
            zVar.a().setVisibility(8);
            if (zVar.f263068d == null) {
                zVar.f263068d = (MMTextView) view.findViewById(R.id.sdf);
            }
            zVar.f263068d.setVisibility(8);
        }
        view.setOnClickListener(new c(strT, bVarK, context));
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271140b;
    }
}
