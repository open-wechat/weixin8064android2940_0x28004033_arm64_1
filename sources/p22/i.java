package p22;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import oh5.f0;
import tw4.g4;
import tw4.o4;
import wk5.i0;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class i implements o4 {

    /* renamed from: d */
    public final /* synthetic */ m f323767d;

    /* renamed from: e */
    public final /* synthetic */ kw5 f323768e;

    public i(m mVar, kw5 kw5Var) {
        this.f323767d = mVar;
        this.f323768e = kw5Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        f0 f0Var;
        boolean z16;
        String str;
        boolean z17;
        boolean z18 = g4Var.z();
        m mVar = this.f323767d;
        if (z18) {
            String string = mVar.f441035d.getString(R.string.yh);
            o.f(string, "getString(...)");
            String string2 = mVar.f441035d.getString(R.string.guw);
            o.f(string2, "getString(...)");
            String string3 = mVar.f441035d.getString(R.string.gux);
            o.f(string3, "getString(...)");
            boolean z19 = false;
            kw5 kw5Var = this.f323768e;
            if (kw5Var != null) {
                mVar.getClass();
                String string4 = kw5Var.getString(5);
                if (string4 != null && i0.w(string4, "UgcPoiEx_", false)) {
                    string = mVar.f441035d.getString(R.string.guz);
                    o.f(string, "getString(...)");
                    z16 = true;
                } else {
                    z16 = false;
                }
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
                z16 = false;
            }
            if (f0Var == null) {
                String string5 = a3.f181960a.getString(R.string.f3u);
                o.f(string5, "getString(...)");
                str = string5;
                z17 = true;
                z19 = true;
            } else {
                str = string;
                z17 = z16;
            }
            g4Var.j(20002, str, R.raw.finder_icons_filled_share, mVar.f441035d.getResources().getColor(R.color.m), z17);
            g4Var.j(20007, string2, R.raw.finder_icons_filled_share, mVar.f441035d.getResources().getColor(R.color.m), z19);
            g4Var.j(20006, string3, R.raw.finder_icons_filled_share, mVar.f441035d.getResources().getColor(R.color.m), z17);
        }
        mVar.w("poi_forward_actionsheet", "view_exp", null);
    }
}
