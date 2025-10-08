package na2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f309538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f309539e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Bitmap bitmap, h hVar) {
        super(0);
        this.f309538d = bitmap;
        this.f309539e = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f309538d;
        if (bitmap != null) {
            h hVar = this.f309539e;
            hVar.f309548g.f379980d.setImageDrawable(new BitmapDrawable(hVar.getContext().getResources(), bitmap));
        }
        return f0.f319900a;
    }
}
