package ld2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;

/* loaded from: classes.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f297770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f297771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f297772f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(Bitmap bitmap, View view, String str) {
        super(0);
        this.f297770d = bitmap;
        this.f297771e = view;
        this.f297772f = str;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f297770d;
        if (bitmap != null) {
            View view = this.f297771e;
            view.setBackgroundDrawable(new BitmapDrawable(view.getContext().getResources(), bitmap));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("SquareConvertUtil", "bindHighTagView background resource is null, url = " + this.f297772f, null);
        }
        return oh5.f0.f319900a;
    }
}
