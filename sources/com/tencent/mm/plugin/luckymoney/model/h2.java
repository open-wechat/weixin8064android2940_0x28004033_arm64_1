package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class h2 implements q2 {

    /* renamed from: a */
    public final /* synthetic */ i13.e f136677a;

    /* renamed from: b */
    public final /* synthetic */ ImageView f136678b;

    /* renamed from: c */
    public final /* synthetic */ long f136679c;

    /* renamed from: d */
    public final /* synthetic */ r2 f136680d;

    public h2(r2 r2Var, i13.e eVar, ImageView imageView, long j16) {
        this.f136680d = r2Var;
        this.f136677a = eVar;
        this.f136678b = imageView;
        this.f136679c = j16;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        r2.sb(new g2(this, bitmap, i16, str));
    }
}
