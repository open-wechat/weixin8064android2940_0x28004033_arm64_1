package ru1;

import android.app.Activity;
import android.view.MenuItem;
import b45.d0;
import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.report.service.g0;
import ds2.r;
import ds2.v;
import tw4.t4;

/* loaded from: classes7.dex */
public final class d implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f349651d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f349652e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f349653f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f349654g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f349655h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f349656i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Activity f349657m;

    public d(int i16, String str, String str2, int i17, String str3, String str4, int i18, Activity activity, int i19) {
        this.f349651d = str;
        this.f349652e = str2;
        this.f349653f = i17;
        this.f349654g = str3;
        this.f349655h = str4;
        this.f349656i = i18;
        this.f349657m = activity;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        if (itemId != 1001) {
            if (itemId == 1000) {
                cu1.k.a(this.f349657m, this.f349651d, this.f349652e, this.f349654g, ((b0) n0.c(b0.class)).ma().S(), EmojiLogic.c(this.f349653f, this.f349651d, this.f349652e, this.f349654g, this.f349655h, this.f349656i, null), 12);
                g0.INSTANCE.c(13224, 2, 1, "", Integer.valueOf(this.f349653f));
                return;
            }
            return;
        }
        oz4.a aVar = new oz4.a();
        aVar.o(v.f215831a.a(this.f349651d, this.f349652e, this.f349653f, this.f349654g, this.f349655h, this.f349656i, null));
        ds2.b0 b0Var = (ds2.b0) n0.c(ds2.b0.class);
        r rVar = new r();
        rVar.f215816a = true;
        rVar.f215819d.f215830a = 5;
        ((d0) b0Var).da(this.f349657m, aVar, rVar);
    }
}
