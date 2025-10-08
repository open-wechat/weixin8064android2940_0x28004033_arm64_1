package p22;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import tw4.g4;
import tw4.o4;
import wq4.kw5;
import wq4.nx4;
import wq4.zg2;

/* loaded from: classes2.dex */
public final class d implements o4 {

    /* renamed from: d */
    public final /* synthetic */ h f323760d;

    /* renamed from: e */
    public final /* synthetic */ kw5 f323761e;

    public d(h hVar, kw5 kw5Var) {
        this.f323760d = hVar;
        this.f323761e = kw5Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        String str;
        boolean z16;
        nx4 nx4Var;
        if (g4Var.z()) {
            h hVar = this.f323760d;
            String string = hVar.f441035d.getString(R.string.yh);
            o.f(string, "getString(...)");
            String string2 = hVar.f441035d.getString(R.string.f54);
            o.f(string2, "getString(...)");
            String string3 = hVar.f441035d.getString(R.string.eu6);
            o.f(string3, "getString(...)");
            String string4 = hVar.f441035d.getString(R.string.eun);
            o.f(string4, "getString(...)");
            if (this.f323761e == null) {
                string = a3.f181960a.getString(R.string.f3u);
                o.f(string, "getString(...)");
                String string5 = a3.f181960a.getString(R.string.f3v);
                o.f(string5, "getString(...)");
                str = string5;
                z16 = true;
            } else {
                str = string2;
                z16 = false;
            }
            g4Var.j(20002, string, R.raw.finder_icons_filled_share, hVar.f441035d.getResources().getColor(R.color.m), z16);
            g4Var.j(20003, str, R.raw.bottomsheet_icon_moment, 0, z16);
            zg2 zg2Var = hVar.f323766f;
            if (zg2Var == null || (nx4Var = (nx4) zg2Var.getCustom(9)) == null) {
                return;
            }
            if (nx4Var.getInteger(0) == 1) {
                g4Var.f(20005, string3);
            }
            if (nx4Var.getInteger(1) == 1) {
                g4Var.f(20006, string4);
            }
        }
    }
}
