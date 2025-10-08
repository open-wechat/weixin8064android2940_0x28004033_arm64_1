package ip1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f271841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f271842e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f271843f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, Bitmap bitmap, View view) {
        super(0);
        this.f271841d = context;
        this.f271842e = bitmap;
        this.f271843f = view;
    }

    @Override // di5.a
    public Object invoke() {
        this.f271843f.setBackground(new BitmapDrawable(this.f271841d.getResources(), this.f271842e));
        return oh5.f0.f319900a;
    }
}
