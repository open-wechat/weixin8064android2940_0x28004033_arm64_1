package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import tw4.t4;

/* loaded from: classes7.dex */
public final class r1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f143115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvCommentView f143116e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f143117f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f143118g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f143119h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f143120i;

    public r1(String str, MusicMvCommentView musicMvCommentView, Long l16, String str2, long j16, String str3) {
        this.f143115d = str;
        this.f143116e = musicMvCommentView;
        this.f143117f = l16;
        this.f143118g = str2;
        this.f143119h = j16;
        this.f143120i = str3;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        String str = this.f143118g;
        Long l16 = this.f143117f;
        long j16 = this.f143119h;
        MusicMvCommentView musicMvCommentView = this.f143116e;
        if (itemId == 1) {
            com.tencent.mm.sdk.platformtools.b0.e(this.f143115d);
            co.a.makeText(musicMvCommentView.getContext(), R.string.f46332st, 0).show();
            jb3.a aVar = musicMvCommentView.f142849g;
            if (aVar != null) {
                aVar.a(l16, str, j16);
                return;
            }
            return;
        }
        if (itemId != 2) {
            return;
        }
        y50.r0 r0Var = (y50.r0) bv4.n0.c(y50.r0.class);
        Context context = musicMvCommentView.getContext();
        String strT = ah0.v.t(j16);
        ((x50.o0) r0Var).getClass();
        int i17 = da3.j2.f209474a;
        String str2 = String.format("https://" + w9.a(R.string.fys) + "/security/readtemplate?t=weixin_report/w_type&scene=%d&content_ID=%s&comment_ID=%s", 71, this.f143120i, strT);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        jb3.a aVar2 = musicMvCommentView.f142849g;
        if (aVar2 != null) {
            aVar2.b(l16, str, j16);
        }
    }
}
