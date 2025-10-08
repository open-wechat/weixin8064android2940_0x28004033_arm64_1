package wy;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f418087d;

    /* renamed from: e, reason: collision with root package name */
    public final List f418088e;

    public d(Context context, List customMenuItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(customMenuItem, "customMenuItem");
        this.f418087d = context;
        this.f418088e = customMenuItem;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        if (g4Var == null || !g4Var.z()) {
            return;
        }
        for (o oVar : this.f418088e) {
            int i16 = oVar.f418106a.f418086d;
            Context context = this.f418087d;
            c cVar = new c(context, i16, oVar);
            boolean z16 = oVar.f418108c;
            cVar.f367662r = z16;
            int iOrdinal = oVar.f418106a.ordinal();
            if (iOrdinal == 1) {
                cVar.f367656i = a3.f181960a.getString(z16 ? R.string.nc7 : R.string.hr_);
                cVar.d(R.raw.icons_filled_share, a3.f181960a.getResources().getColor(R.color.f35342m));
                g4Var.v(cVar);
            } else if (iOrdinal == 2) {
                cVar.f367656i = a3.f181960a.getString(z16 ? R.string.nc8 : R.string.hra);
                cVar.d(R.raw.bottomsheet_icon_moment, 0);
                g4Var.v(cVar);
            } else if (iOrdinal == 5) {
                b bVar = b.f418079e;
                c cVar2 = new c(context, 2, oVar);
                cVar2.f367656i = a3.f181960a.getString(R.string.f47173cg4);
                cVar2.d(R.raw.icons_filled_search_logo, -65536);
                g4Var.v(cVar2);
            }
        }
    }
}
