package qe2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import wq4.ur1;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f336135d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f336136e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f336137f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1 f336138g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ur1 f336139h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(Bitmap bitmap, z0 z0Var, String str, j1 j1Var, ur1 ur1Var) {
        super(0);
        this.f336135d = bitmap;
        this.f336136e = z0Var;
        this.f336137f = str;
        this.f336138g = j1Var;
        this.f336139h = ur1Var;
    }

    @Override // di5.a
    public Object invoke() {
        z0 z0Var = this.f336136e;
        Bitmap bitmap = this.f336135d;
        if (bitmap != null) {
            z0Var.f336332m.setImageBitmap(bitmap);
            ImageView imageView = z0Var.f336332m;
            imageView.setVisibility(0);
            imageView.setOnClickListener(new d1(this.f336138g, z0Var, this.f336139h));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryPanelListAdapter", this.f336137f + " resource is null", null);
            z0Var.f336332m.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
