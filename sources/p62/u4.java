package p62;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.mm.ui.MMFragmentActivity;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f325162e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f325162e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u4(this.f325162e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325161d;
        l8 l8Var = this.f325162e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f325161d = 1;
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
        String strKa = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Ka();
        com.tencent.mm.sdk.platformtools.x.z0((Bitmap) obj, 80, Bitmap.CompressFormat.JPEG, strKa, true);
        Intent intent = new Intent();
        intent.putExtra("Retr_File_Name", strKa);
        intent.putExtra("Retr_Compress_Type", 0);
        intent.putExtra("Retr_Msg_Type", 0);
        ((v80.d2) ((w80.i2) bv4.n0.c(w80.i2.class))).ga(intent, l8Var.f324938t1, 1);
        Activity context = l8Var.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        oq4.l.x((MMFragmentActivity) context, ".ui.transmit.MsgRetransmitUI", intent, 1014, t4.f325141d);
        return oh5.f0.f319900a;
    }
}
