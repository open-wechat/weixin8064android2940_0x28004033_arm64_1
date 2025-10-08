package w02;

import android.content.Context;
import android.content.res.Resources;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.m3;
import java.security.NoSuchAlgorithmException;
import vz1.d2;
import vz1.o1;
import wq4.vl0;
import wq4.wk0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class b extends c {

    /* renamed from: f, reason: collision with root package name */
    public final int f388121f;

    public b(fa faVar) {
        super(faVar);
        this.f388121f = is4.a.h(faVar.f95260a, R.dimen.f36587ew);
    }

    @Override // w02.c
    public Integer c(zk0 zk0Var) {
        return Integer.valueOf(R.raw.icons_outlined_mini_program);
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Resources.NotFoundException, NoSuchAlgorithmException {
        View viewInflate;
        a aVar;
        Context context = viewGroup.getContext();
        if (view == null) {
            aVar = new a();
            viewInflate = View.inflate(context, R.layout.aba, null);
            a(viewInflate, aVar, d2Var);
            aVar.f388117k = (ImageView) viewInflate.findViewById(R.id.dum);
            aVar.f388118l = (ImageView) viewInflate.findViewById(R.id.dut);
            aVar.f388119m = (TextView) viewInflate.findViewById(R.id.dwp);
        } else {
            viewInflate = view;
            aVar = (a) view.getTag();
        }
        f(aVar, d2Var);
        zk0 zk0VarG = o1.G(d2Var);
        String str = d2Var.field_favProto.f410846q;
        if (x8.K0(str)) {
            str = zk0VarG.f416077d;
        }
        aVar.f388119m.setText(str);
        wk0 wk0Var = d2Var.field_favProto.I;
        if (wk0Var == null || wk0Var.f413511r != 1) {
            aVar.f388118l.setVisibility(8);
        } else {
            aVar.f388118l.setVisibility(0);
        }
        Pair pairBh = d2Var.field_favProto.I != null ? ((h4) bv4.n0.c(h4.class)).Bh(d2Var.field_favProto.I.f413502f) : null;
        if (pairBh == null || x8.K0((String) pairBh.first)) {
            aVar.f388168d.setText((CharSequence) null);
            aVar.f388168d.setVisibility(8);
        } else {
            aVar.f388168d.setText((CharSequence) pairBh.first);
            aVar.f388168d.setBackgroundResource(((Integer) pairBh.second).intValue());
            aVar.f388168d.setVisibility(0);
        }
        ImageView imageView = aVar.f388117k;
        int i16 = this.f388121f;
        fa.d(imageView, R.raw.fav_list_icon_miniprogram_default, zk0VarG, d2Var, false, i16, i16);
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        wk0 wk0Var = ((g) view.getTag()).f388165a.field_favProto.I;
        if (wk0Var == null) {
            m2.e("MicroMsg.FavAppBrandListItem", "onListItemClick appBrandItem null", null);
            return;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = wk0Var.f413500d;
        w0Var.f275952b = wk0Var.f413501e;
        w0Var.f275954c = wk0Var.f413502f;
        w0Var.f275956d = wk0Var.f413507n;
        w0Var.f275960f = wk0Var.f413505i;
        w0Var.f275967k = 1010;
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        w0Var.f275975s = appBrandLaunchReferrer;
        appBrandLaunchReferrer.f72898h = wk0Var.f413510q;
        appBrandLaunchReferrer.f72894d = 6;
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(view.getContext(), w0Var);
    }

    @Override // w02.c
    public void g(g gVar) {
        String string = gVar.f388167c.getContext().getString(R.string.f46586a00);
        wk0 wk0Var = gVar.f388165a.field_favProto.I;
        if (wk0Var != null) {
            h21.b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(wk0Var.f413500d);
            string = b5VarDa != null ? b5VarDa.field_nickname : gVar.f388167c.getContext().getString(R.string.f46586a00);
        }
        gVar.f388167c.setText(string);
    }
}
