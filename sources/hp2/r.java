package hp2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f264258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f264259e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f264260f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f264261g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(int i16, boolean z16, t tVar, Bitmap bitmap) {
        super(0);
        this.f264258d = i16;
        this.f264259e = z16;
        this.f264260f = tVar;
        this.f264261g = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("Finder.PostImageWidget", "add thumb file, index:" + this.f264258d, null);
        if (this.f264259e) {
            t tVar = this.f264260f;
            tVar.getClass();
            ah0.v.V(new c(this.f264261g, tVar));
            ImageView imageView = tVar.f264265q;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("thumbIv");
                throw null;
            }
            imageView.setOnClickListener(new q(tVar));
        }
        return oh5.f0.f319900a;
    }
}
