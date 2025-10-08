package com.tencent.mm.plugin.finder.feed;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class y7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f105263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e8 f105264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f105265f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f105266g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f105267h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f105268i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f105269m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(Bitmap bitmap, e8 e8Var, String str, TextView textView, int i16, int i17, String str2) {
        super(0);
        this.f105263d = bitmap;
        this.f105264e = e8Var;
        this.f105265f = str;
        this.f105266g = textView;
        this.f105267h = i16;
        this.f105268i = i17;
        this.f105269m = str2;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = this.f105266g;
        e8 e8Var = this.f105264e;
        Bitmap bitmap = this.f105263d;
        if (bitmap == null) {
            e8Var.d(this.f105265f, textView, this.f105267h, this.f105268i);
        } else {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
            String str = this.f105265f;
            int i16 = this.f105268i;
            if (textView == null) {
                e8Var.getClass();
            } else {
                textView.setText(j42.q0.j(str, e8Var.f100769d, '#', bitmapDrawable, i16, e8Var.f100770e));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", "getImage resource :" + bitmap + " iconUrl:" + this.f105269m, null);
        return oh5.f0.f319900a;
    }
}
