package p62;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f325100e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f325101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(l8 l8Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f325100e = l8Var;
        this.f325101f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r4(this.f325100e, this.f325101f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapS0;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325099d;
        l8 l8Var = this.f325100e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f325099d = 1;
            obj = l8.C3(l8Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = this.f325101f;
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
        ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).ma(l8Var.getActivity(), str, bitmapS0, l8Var.getActivity().getString(R.string.f46523ya), 3, new q4(str, l8Var, strKa)).show();
        return oh5.f0.f319900a;
    }
}
