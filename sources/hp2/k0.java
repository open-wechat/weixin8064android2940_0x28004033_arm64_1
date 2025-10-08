package hp2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f264190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f264191e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(p0 p0Var, Bitmap bitmap) {
        super(0);
        this.f264190d = p0Var;
        this.f264191e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("Finder.PostVideoWidget", "postToShowThumb", null);
        p0 p0Var = this.f264190d;
        p0Var.v(this.f264191e);
        ImageView imageView = p0Var.f264231r;
        if (imageView != null) {
            imageView.setOnClickListener(new j0(p0Var));
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("thumbIv");
        throw null;
    }
}
