package bd4;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f14573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14574e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ImageView imageView, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f14573d = imageView;
        this.f14574e = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f14573d, this.f14574e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(a3.f181960a.getResources(), this.f14574e);
        bitmapDrawable.setAlpha(x61.a1.CTRL_INDEX);
        bitmapDrawable.setFilterBitmap(true);
        this.f14573d.setBackground(bitmapDrawable);
        return oh5.f0.f319900a;
    }
}
