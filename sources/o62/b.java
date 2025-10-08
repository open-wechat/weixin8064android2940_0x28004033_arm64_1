package o62;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.nb;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import kotlinx.coroutines.x0;
import nt0.s1;
import tw4.t4;
import tw4.u7;
import wq4.kg1;
import wq4.th1;
import yc2.p0;

/* loaded from: classes3.dex */
public final class b implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f316804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f316805e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yd2.c f316806f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f316807g;

    public b(s0 s0Var, d dVar, yd2.c cVar, View view) {
        this.f316804d = s0Var;
        this.f316805e = dVar;
        this.f316806f = cVar;
        this.f316807g = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        String string;
        int itemId = menuItem.getItemId();
        View view = this.f316807g;
        d dVar = this.f316805e;
        yd2.c cVar = this.f316806f;
        switch (itemId) {
            case 154:
                dVar.getClass();
                kg1 kg1Var = (kg1) ((zd2.e0) dVar.f316816b.S0().a(zd2.e0.class)).f443734m.getValue();
                if (kg1Var == null || (string = kg1Var.getString(1)) == null) {
                    string = "";
                }
                ((hw.a) ((iw.i) n0.c(iw.i.class))).getClass();
                boolean z16 = (x8.K0(string) || !d3.E4(string) || s1.x(string, false)) ? false : true;
                m2.j("Finder.FinderLiveBoxUtil", "isNotInChatRoom " + string + ", " + z16, null);
                if (!z16) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
                    th1 th1Var = (th1) cVar.f434884e.getCustom(13);
                    bundle.putByteArray("PARAM_ENTER_COMMENT_AT_NAME", th1Var != null ? th1Var.toByteArray() : null);
                    bundle.putLong("PARAM_ENTER_COMMENT_REPLY_MSG_SEQ", cVar.e());
                    bundle.putBoolean("PARAM_ENTER_COMMENT_HIDE_AT_ENTRANCE", true);
                    dVar.f316816b.f108970p.statusChange(aj0.b.X, bundle);
                    ((p0) n0.c(p0.class)).Mb(4, 1, cVar.a(), cVar.j());
                    break;
                } else {
                    u7.makeText(view.getContext(), a3.f181960a.getResources().getString(R.string.cyc), 0).show();
                    break;
                }
                break;
            case 155:
                Object systemService = a3.f181960a.getSystemService("clipboard");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setText(cVar.j());
                ((p0) n0.c(p0.class)).Mb(5, 1, cVar.a(), cVar.j());
                break;
            case 156:
                u uVar = u.f316865a;
                Context context = view.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                uVar.b(context, dVar.f316816b.S0(), cVar);
                ((p0) n0.c(p0.class)).Mb(6, 1, cVar.a(), cVar.j());
                break;
            default:
                switch (itemId) {
                    case 165:
                        u uVar2 = u.f316865a;
                        s0 s0Var = this.f316804d;
                        x0 x0Var = s0Var.f20430d;
                        View viewN = s0Var.n(R.id.c7g);
                        kotlin.jvm.internal.o.f(viewN, "getView(...)");
                        uVar2.t(x0Var, viewN, new a(dVar, cVar));
                        break;
                    case 166:
                        u.f316865a.d(dVar.f316817c, dVar.f316816b.S0(), cVar);
                        ((p0) n0.c(p0.class)).Mb(17, 1, cVar.a(), cVar.j());
                        break;
                    case TPPixelFormat.TP_PIX_FMT_MEDIACODEC /* 167 */:
                        u.f316865a.g(dVar.f316815a, cVar.c());
                        break;
                }
        }
        view.setBackground(dVar.f316818d);
        nb.f124668a.a();
    }
}
