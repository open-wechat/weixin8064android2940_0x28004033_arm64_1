package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import java.util.Map;

/* loaded from: classes.dex */
public class l2 implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f175121a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f175122b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f175123c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175125e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175126f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f175127g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f175128h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Map f175129i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y0 f175130j;

    public l2(y0 y0Var, ProgressDialog progressDialog, com.tencent.mm.pluginsdk.model.app.m mVar, String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        this.f175130j = y0Var;
        this.f175121a = progressDialog;
        this.f175122b = mVar;
        this.f175123c = str;
        this.f175124d = str2;
        this.f175125e = str3;
        this.f175126f = str4;
        this.f175127g = str5;
        this.f175128h = str6;
        this.f175129i = map;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) {
        ProgressDialog progressDialog = this.f175121a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        this.f175130j.R5(this.f175122b, this.f175123c, this.f175124d, this.f175125e, this.f175126f, this.f175127g, null, this.f175128h);
        y0 y0Var = this.f175130j;
        Context context = y0Var.f175432d;
        if (context != null) {
            tw4.e1.S(context, js4.m.a(context).getString(R.string.f46520y7));
        }
        StringBuilder sb6 = new StringBuilder("send_app_msg sendChatType=");
        Map map = this.f175129i;
        sb6.append(map.get("sendChatType") == null ? "NULL" : map.get("sendChatType"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", sb6.toString(), null);
        y0Var.j5(y0Var.f175433e, "send_app_msg:ok", map);
    }
}
