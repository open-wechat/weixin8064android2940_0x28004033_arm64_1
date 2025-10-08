package uz4;

import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import s00.o0;
import tw4.t4;

/* loaded from: classes9.dex */
public final class d implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f377190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f377191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f377192f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f377193g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f377194h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f377195i;

    public d(f fVar, String str, long j16, nx4.c cVar, long j17, i iVar) {
        this.f377190d = fVar;
        this.f377191e = str;
        this.f377192f = j16;
        this.f377193g = cVar;
        this.f377194h = j17;
        this.f377195i = iVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        f fVar = this.f377190d;
        fVar.getClass();
        i iVar = this.f377195i;
        String str = this.f377191e;
        if (itemId == 2) {
            if (str != null) {
                long j16 = this.f377192f;
                long j17 = this.f377194h;
                o0 o0Var = (o0) n0.c(o0.class);
                o0 o0Var2 = (o0) n0.c(o0.class);
                kotlin.jvm.internal.o.d(str);
                ma5.g gVarJ = ((com.tencent.mm.feature.finder.live.a) o0Var).aa(j16, j17, 3, ((com.tencent.mm.feature.finder.live.a) o0Var2).da(str, false)).j();
                kotlin.jvm.internal.o.f(gVarJ, "run(...)");
                ah0.v.S(gVarJ, new b(fVar, str, iVar));
                return;
            }
            return;
        }
        fVar.getClass();
        if (itemId == 3) {
            if (str != null) {
                long j18 = this.f377192f;
                long j19 = this.f377194h;
                o0 o0Var3 = (o0) n0.c(o0.class);
                o0 o0Var4 = (o0) n0.c(o0.class);
                kotlin.jvm.internal.o.d(str);
                ma5.g gVarJ2 = ((com.tencent.mm.feature.finder.live.a) o0Var3).aa(j18, j19, 3, ((com.tencent.mm.feature.finder.live.a) o0Var4).da(str, true)).j();
                kotlin.jvm.internal.o.f(gVarJ2, "run(...)");
                ah0.v.S(gVarJ2, new c(fVar, str, iVar));
                return;
            }
            return;
        }
        fVar.getClass();
        if (itemId == 1) {
            fVar.getClass();
            String str2 = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=62&liveid=%s&liveidentityid=%s&wechat_real_lang=%s", Arrays.copyOf(new Object[]{Long.valueOf(this.f377192f), str, k2.d()}, 3));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            m2.j(fVar.f377206h, "go to complain page", null);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str2);
            com.tencent.mm.ui.chatting.viewitems.a0.f(intent, this.f377193g.v());
            oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }
}
