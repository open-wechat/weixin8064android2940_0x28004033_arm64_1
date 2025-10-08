package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class q3 implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ Context f95669a;

    /* renamed from: b */
    public final /* synthetic */ String f95670b;

    /* renamed from: c */
    public final /* synthetic */ String f95671c;

    public q3(Context context, String str, String str2) {
        this.f95669a = context;
        this.f95670b = str;
        this.f95671c = str2;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        Context context = this.f95669a;
        co.a.makeText(context, context.getString(R.string.bm2, mt4.c.c(str2)), 1).show();
        ((rd5.t0) rd5.t0.f344539d).g(new p3(this, str2));
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        co.a.makeText(this.f95669a, this.f95671c, 1).show();
    }
}
