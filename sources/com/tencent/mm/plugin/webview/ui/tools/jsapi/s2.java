package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class s2 implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f175265a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f175266b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f175267c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175269e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175270f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f175271g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f175272h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f175273i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y0 f175274j;

    public s2(y0 y0Var, long j16, com.tencent.mm.pluginsdk.model.app.m mVar, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f175274j = y0Var;
        this.f175265a = j16;
        this.f175266b = mVar;
        this.f175267c = str;
        this.f175268d = str2;
        this.f175269e = str3;
        this.f175270f = str4;
        this.f175271g = str5;
        this.f175272h = str6;
        this.f175273i = str7;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) {
        this.f175274j.getClass();
        if (this.f175265a >= 0) {
            cu0.h hVarG0 = bu0.x2.ya().G0(this.f175265a);
            Object obj = cu0.r.f206090d;
            synchronized (obj) {
                String strI = cu0.r.i();
                cu0.r.j(hVarG0);
                this.f175274j.R5(this.f175266b, this.f175267c, this.f175268d, this.f175269e, this.f175270f, this.f175271g, this.f175272h, this.f175273i);
                synchronized (obj) {
                    cu0.r.f206087a = strI;
                }
            }
        } else {
            this.f175274j.R5(this.f175266b, this.f175267c, this.f175268d, this.f175269e, this.f175270f, this.f175271g, this.f175272h, this.f175273i);
        }
        Context context = this.f175274j.f175432d;
        if (context != null) {
            tw4.e1.S(context, js4.m.a(context).getString(R.string.f46913bb2));
        }
        y0 y0Var = this.f175274j;
        y0Var.j5(y0Var.f175433e, "send_app_msg:ok", null);
    }
}
