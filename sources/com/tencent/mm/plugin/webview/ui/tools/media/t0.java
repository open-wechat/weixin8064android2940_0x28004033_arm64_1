package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.MMActivity;
import tw4.t4;

/* loaded from: classes3.dex */
public final class t0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ Context f175761d;

    /* renamed from: e */
    public final /* synthetic */ rn0.g1 f175762e;

    /* renamed from: f */
    public final /* synthetic */ int f175763f;

    public t0(Context context, rn0.g1 g1Var, int i16) {
        this.f175761d = context;
        this.f175762e = g1Var;
        this.f175763f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        int i17 = this.f175763f;
        a aVar = a.f175681a;
        rn0.g1 msgInfo = this.f175762e;
        if (itemId == 1) {
            Context context = this.f175761d;
            ((WebViewUI) context).S2.f175745a = msgInfo;
            j0.f175731a.b(context, msgInfo.f399818h, "", msgInfo.f399817g, msgInfo.f399814d, 2);
            aVar.a(1, i17, 3);
            return;
        }
        Context context2 = this.f175761d;
        if (itemId == 0) {
            kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
            MpVideoDataParcelable mpVideoDataParcelable = new MpVideoDataParcelable();
            mpVideoDataParcelable.f175674h = msgInfo;
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, mpVideoDataParcelable, o0.class, p0.f175748d);
            tw4.e1.S(context2, context2.getString(R.string.cbq));
            aVar.a(2, i17, 3);
            return;
        }
        if (itemId == 2) {
            g0 g0Var = g0.f175720a;
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            g0Var.a(msgInfo, (MMActivity) context2, msgInfo.f347282y);
            aVar.a(4, i17, 3);
        }
    }
}
