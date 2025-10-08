package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class j1 implements q2 {

    /* renamed from: a */
    public final /* synthetic */ i13.e f136713a;

    /* renamed from: b */
    public final /* synthetic */ int f136714b;

    /* renamed from: c */
    public final /* synthetic */ int f136715c;

    /* renamed from: d */
    public final /* synthetic */ int f136716d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f136717e;

    /* renamed from: f */
    public final /* synthetic */ long f136718f;

    /* renamed from: g */
    public final /* synthetic */ r2 f136719g;

    public j1(r2 r2Var, i13.e eVar, int i16, int i17, int i18, ImageView imageView, long j16) {
        this.f136719g = r2Var;
        this.f136713a = eVar;
        this.f136714b = i16;
        this.f136715c = i17;
        this.f136716d = i18;
        this.f136717e = imageView;
        this.f136718f = j16;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.q2
    public void a(Bitmap bitmap, int i16, String str) {
        if (bitmap != null && !bitmap.isRecycled()) {
            ((rd5.t0) rd5.t0.f344539d).g(new i1(this, bitmap, i16, str));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "load error: %s, %s", Integer.valueOf(i16), str);
            i13.e eVar = this.f136713a;
            if (eVar != null) {
                eVar.onComplete(false);
            }
        }
    }
}
