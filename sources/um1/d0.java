package um1;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class d0 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f374291a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f374292b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f374293c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f374294d;

    public d0(ImageView imageView, int i16, Context context, int i17) {
        this.f374291a = imageView;
        this.f374292b = i16;
        this.f374293c = context;
        this.f374294d = i17;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmap = bVar.f439715d;
        if (bitmap != null) {
            x3.h(new c0(this, bitmap));
            return;
        }
        g0.d(this.f374293c, this.f374291a, this.f374294d, this.f374292b);
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
