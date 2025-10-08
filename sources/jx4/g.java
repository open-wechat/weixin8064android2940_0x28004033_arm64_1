package jx4;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import as.w;
import bs.c0;
import bs.x;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.o3;
import ej.m;
import java.util.List;
import kotlin.jvm.internal.o;
import pe0.k;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f284607a = new g();

    public final void a(Activity context, i1 bottomSheet, List msgList, d3 d3Var, j jVar, di5.a aVar, m adInfo) {
        o.g(context, "context");
        o.g(bottomSheet, "bottomSheet");
        o.g(msgList, "msgList");
        o.g(adInfo, "adInfo");
        StringBuilder sb6 = new StringBuilder("shareToYuanBao, msgList: ");
        sb6.append(msgList.size());
        sb6.append(", talker: ");
        sb6.append(d3Var != null ? d3Var.h1() : null);
        m2.j("MicroMsg.ForwardBottomSheetHelper", sb6.toString(), null);
        qx4.c cVar = new qx4.c(context, msgList, d3Var);
        cVar.f340889k = px4.f.f331801a.b(context, d3Var == null ? new d3() : d3Var);
        o3 o3Var = new o3(context, 1, 2);
        o3Var.q(context.getResources().getString(R.string.o7s));
        View viewInflate = ad.b(context).inflate(R.layout.ebn, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.a1p);
        ((w) ((c0) n0.c(c0.class))).getClass();
        String string = context.getString(R.string.obm);
        o.f(string, "getString(...)");
        textView.setText(string);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.a17);
        k kVar = new k(imageView.getWidth(), imageView.getHeight());
        kVar.f326714d = 0.5f;
        ((qy2.g) ((pe0.n0) n0.c(pe0.n0.class))).aa(imageView, oj.C() ? adInfo.f221729e : adInfo.f221728d, kVar);
        x xVar = (x) n0.c(x.class);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.t6x);
        ((x60.g) xVar).getClass();
        boolean zA = z60.i.f442042a.a(textView2, 8, false);
        ((TextView) viewInflate.findViewById(R.id.tgt)).setText(context.getString(R.string.f48635i25, Integer.valueOf(cVar.a().size())));
        ((TextView) viewInflate.findViewById(R.id.cwk)).setOnClickListener(new a(cVar, context));
        o3Var.m(context.getString(R.string.f46319sg), context.getString(zA ? R.string.f46540yq : R.string.f46329sq));
        b bVar = new b(o3Var);
        d dVar = new d(o3Var, cVar, adInfo, context, jVar, aVar, d3Var);
        o3Var.D = bVar;
        o3Var.E = dVar;
        o3Var.f198538g.setBackgroundResource(R.drawable.cw_);
        o3Var.j(viewInflate);
        o3Var.A();
    }
}
