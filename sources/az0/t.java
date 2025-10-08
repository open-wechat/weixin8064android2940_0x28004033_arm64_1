package az0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f10437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f10438e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, Continuation continuation) {
        super(2, continuation);
        this.f10438e = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f10438e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap bitmapH;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10437d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h0 h0Var = new h0();
            w wVar = this.f10438e;
            String str = wVar.f10443h;
            wVar.getClass();
            wVar.f("safeGetBitmap >> thumbPath: " + str);
            if (w6.k(str)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                com.tencent.mm.sdk.platformtools.x.F(str, options);
                float f16 = options.outWidth;
                float f17 = options.outHeight;
                wVar.f("safeGetBitmap >> bmWidth: " + f16 + " bmHeight: " + f17);
                while (f16 * f17 > 5242880.0f) {
                    wVar.g("thumbSize is to big, need to compress");
                    f17 *= 0.9f;
                    f16 *= 0.9f;
                }
                wVar.f("safeGetBitmap final >> bmWidth: " + f16 + " bmHeight: " + f17);
                bitmapH = com.tencent.mm.sdk.platformtools.x.H(str, (int) f16, (int) f17);
            } else {
                wVar.e(str + " is no exist");
                bitmapH = null;
            }
            h0Var.f292782d = bitmapH;
            if (bitmapH == null) {
                wVar.e("bitmap is null");
                return f0Var;
            }
            int orientationInDegree = Exif.fromFile(wVar.f10443h).getOrientationInDegree();
            wVar.f("degree : " + orientationInDegree);
            h0Var.f292782d = com.tencent.mm.sdk.platformtools.x.s0((Bitmap) h0Var.f292782d, (float) orientationInDegree);
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            s sVar = new s(wVar, h0Var, null);
            this.f10437d = 1;
            if (kotlinx.coroutines.l.g(f3Var, sVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
