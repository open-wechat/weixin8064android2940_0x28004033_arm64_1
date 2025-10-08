package uz4;

import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.g4;
import tw4.o4;
import y00.w0;
import yc2.p0;

/* loaded from: classes3.dex */
public final class j implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f377238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f377239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f377240f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f377241g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f377242h;

    public j(boolean z16, boolean z17, f0 f0Var, String str, String str2) {
        this.f377238d = z16;
        this.f377239e = z17;
        this.f377240f = f0Var;
        this.f377241g = str;
        this.f377242h = str2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) throws Resources.NotFoundException {
        g4Var.clear();
        if (this.f377238d) {
            boolean z16 = this.f377239e;
            f0 f0Var = this.f377240f;
            if (z16) {
                f0Var.getClass();
                String string = this.f377241g;
                if (string.length() == 0) {
                    string = a3.f181960a.getResources().getString(R.string.axd);
                }
                g4Var.add(0, 3, 0, string);
                ((p0) ((w0) n0.c(w0.class))).Ie(false, false);
                return;
            }
            f0Var.getClass();
            int color = a3.f181960a.getResources().getColor(R.color.f35373ac);
            String string2 = this.f377242h;
            if (string2.length() == 0) {
                string2 = a3.f181960a.getResources().getString(R.string.axb);
            }
            g4Var.d(2, color, string2);
            ((p0) ((w0) n0.c(w0.class))).Ie(false, true);
        }
    }
}
