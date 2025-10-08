package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public class n1 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f175163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f175164b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f175165c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175167e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175168f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f175169g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f175170h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f175171i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f175172j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y0 f175173k;

    public n1(y0 y0Var, com.tencent.mm.pluginsdk.model.app.m mVar, String str, String str2, String str3, String str4, String str5, String str6, boolean z16, String str7, String str8) {
        this.f175173k = y0Var;
        this.f175163a = mVar;
        this.f175164b = str;
        this.f175165c = str2;
        this.f175166d = str3;
        this.f175167e = str4;
        this.f175168f = str5;
        this.f175169g = str6;
        this.f175170h = z16;
        this.f175171i = str7;
        this.f175172j = str8;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) throws UnsupportedEncodingException {
        y0 y0Var = this.f175173k;
        if (!z16) {
            y0Var.i7(1, 3);
            y0Var.j5(y0Var.f175433e, this.f175172j, null);
            return;
        }
        this.f175173k.R5(this.f175163a, this.f175164b, this.f175165c, this.f175166d, this.f175167e, this.f175168f, str, this.f175169g);
        if (this.f175170h) {
            oq4.l.u(y0Var.f175432d, ".ui.chatting.ChattingUI", new Intent().putExtra("Chat_User", this.f175165c), null);
        } else {
            Context context = y0Var.f175432d;
            if (context != null) {
                tw4.e1.S(context, js4.m.a(context).getString(R.string.f46532yi));
            }
        }
        y0Var.i7(1, 1);
        y0Var.j5(y0Var.f175433e, this.f175171i, null);
    }
}
