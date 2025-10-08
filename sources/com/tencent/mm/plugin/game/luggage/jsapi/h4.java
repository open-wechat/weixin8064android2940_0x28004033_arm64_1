package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class h4 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j4 f131249a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f131250b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131251c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131252d;

    public h4(j4 j4Var, Context context, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, String str) {
        this.f131249a = j4Var;
        this.f131250b = context;
        this.f131251c = q5Var;
        this.f131252d = str;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        this.f131249a.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("saveMiniGameVideoToAlbum", "gamelog.jsapi, web , saveMiniGameVideoToAlbum, success, destPath = ".concat(destPath), null);
        Object[] objArr = {mt4.c.c(destPath)};
        Context context = this.f131250b;
        co.a.makeText(context, context.getString(R.string.k7b, objArr), 1).show();
        mt4.c.f(destPath, context);
        this.f131251c.a(null, null);
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        this.f131249a.getClass();
        com.tencent.mm.sdk.platformtools.m2.e("saveMiniGameVideoToAlbum", "gamelog.jsapi, web , saveMiniGameVideoToAlbum, error videoId = " + this.f131252d + ", srcPath = " + srcPath, null);
        this.f131251c.a("onExportFail", null);
    }
}
