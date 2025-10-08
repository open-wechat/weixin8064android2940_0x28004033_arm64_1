package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k1 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ Context f124466a;

    /* renamed from: b */
    public final /* synthetic */ int f124467b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.c0 f124468c;

    /* renamed from: d */
    public final /* synthetic */ Continuation f124469d;

    public k1(Context context, int i16, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f124466a = context;
        this.f124467b = i16;
        this.f124468c = c0Var;
        this.f124469d = continuation;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        oh5.f0 f0Var;
        int width;
        Bitmap bitmap = (Bitmap) obj;
        Continuation continuation = this.f124469d;
        kotlin.jvm.internal.c0 c0Var = this.f124468c;
        if (bitmap != null) {
            m1 m1Var = m1.f124601a;
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f124466a.getResources(), bitmap);
            int i16 = this.f124467b;
            try {
                width = (int) ((i16 * bitmap.getWidth()) / bitmap.getHeight());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("EcShowBoxUtil", "buildImageSpan " + e16.getMessage(), null);
                width = i16 * 2;
            }
            bitmapDrawable.setBounds(0, 0, width, i16);
            y45.n nVar2 = new y45.n(bitmapDrawable, 1);
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                continuation.resumeWith(Result.m311constructorimpl(nVar2));
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var != null || c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        continuation.resumeWith(Result.m311constructorimpl(null));
    }
}
