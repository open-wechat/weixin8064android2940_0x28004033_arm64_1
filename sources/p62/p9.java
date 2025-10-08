package p62;

import android.content.Intent;
import android.graphics.Bitmap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gb f325057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(gb gbVar, Continuation continuation) {
        super(2, continuation);
        this.f325057e = gbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p9(this.f325057e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325056d;
        gb gbVar = this.f325057e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f325056d = 1;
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
        String strKa = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Ka();
        com.tencent.mm.sdk.platformtools.x.z0((Bitmap) obj, 80, Bitmap.CompressFormat.JPEG, strKa, true);
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_type", 0);
        intent.putExtra("sns_kemdia_path", strKa);
        ((v80.d2) ((w80.i2) bv4.n0.c(w80.i2.class))).ga(intent, gbVar.E, 1);
        oq4.l.j(gbVar.getContext(), "sns", ".ui.SnsUploadUI", intent, null);
        return oh5.f0.f319900a;
    }
}
