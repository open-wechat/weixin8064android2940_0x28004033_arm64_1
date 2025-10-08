package p62;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gb f324894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f324895f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(gb gbVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f324894e = gbVar;
        this.f324895f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k9(this.f324894e, this.f324895f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapS0;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324893d;
        gb gbVar = this.f324894e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324893d = 1;
            obj = gb.B3(gbVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = this.f324895f;
        String strKa = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Ka();
        com.tencent.mm.sdk.platformtools.x.z0((Bitmap) obj, 80, Bitmap.CompressFormat.JPEG, strKa, true);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strKa)) {
            bitmapS0 = null;
        } else {
            Bitmap bitmapE0 = com.tencent.mm.sdk.platformtools.x.e0(strKa, 140, 140, is4.a.g(com.tencent.mm.sdk.platformtools.a3.f181960a));
            int orientationInDegree = Exif.fromFile(strKa).getOrientationInDegree();
            if (orientationInDegree < 0) {
                orientationInDegree = 0;
            }
            bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapE0, orientationInDegree);
        }
        ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).ma(gbVar.getActivity(), str, bitmapS0, gbVar.getActivity().getString(R.string.f46523ya), 3, new j9(str, gbVar, strKa)).show();
        return oh5.f0.f319900a;
    }
}
