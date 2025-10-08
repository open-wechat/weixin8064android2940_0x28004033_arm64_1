package com.tencent.mm.feature.lite;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class w0 implements com.tencent.liteapp.ui.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.c0 f63349a;

    public w0(i iVar, i40.c0 c0Var) {
        this.f63349a = c0Var;
    }

    public void a(Bitmap bitmap) {
        xh4.a aVar = (xh4.a) this.f63349a;
        aVar.getClass();
        m2.j("LiteAppJsApiAddMinimizeTask", "dl: onScreenshotCaptured, bitmap %s", bitmap);
        si4.c cVar = si4.d.f356659a;
        Context context = aVar.f423906a;
        kotlin.jvm.internal.o.f(context, "$context");
        cVar.a((Activity) context, aVar.f423907b, aVar.f423908c, bitmap);
    }
}
