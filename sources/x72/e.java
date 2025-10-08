package x72;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f421196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f421197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f421198f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f421199g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Continuation f421200h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Bitmap bitmap, ImageView imageView, h hVar, String str, Continuation continuation) {
        super(0);
        this.f421196d = bitmap;
        this.f421197e = imageView;
        this.f421198f = hVar;
        this.f421199g = str;
        this.f421200h = continuation;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f421196d;
        if (bitmap != null) {
            this.f421197e.setImageBitmap(bitmap);
        } else {
            m2.j(this.f421198f.f421206m, this.f421199g + " resource is null", null);
        }
        Result.Companion companion = Result.INSTANCE;
        f0 f0Var = f0.f319900a;
        this.f421200h.resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
