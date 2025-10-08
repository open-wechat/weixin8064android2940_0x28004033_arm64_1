package qe2;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f336161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f336162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f336163f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(Bitmap bitmap, z0 z0Var, String str) {
        super(0);
        this.f336161d = bitmap;
        this.f336162e = z0Var;
        this.f336163f = str;
    }

    @Override // di5.a
    public Object invoke() {
        z0 z0Var = this.f336162e;
        Bitmap bitmap = this.f336161d;
        if (bitmap != null) {
            z0Var.f336332m.setImageBitmap(bitmap);
            ImageView imageView = z0Var.f336332m;
            imageView.setVisibility(0);
            imageView.setOnClickListener(null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryPanelListAdapter", this.f336163f + " resource is null", null);
            z0Var.f336332m.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
