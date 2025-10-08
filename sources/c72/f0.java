package c72;

import android.graphics.Bitmap;
import wq4.qe0;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f20049d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(h0 h0Var) {
        super(3);
        this.f20049d = h0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        Bitmap bitmap = (Bitmap) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        qe0 restoreData = (qe0) obj3;
        kotlin.jvm.internal.o.g(restoreData, "restoreData");
        h0 h0Var = this.f20049d;
        h0Var.f20063a.e4("launchStickerOperationContainer", bitmap, zBooleanValue, restoreData, false);
        h0Var.f20063a.b4("operation success");
        h0Var.a();
        return oh5.f0.f319900a;
    }
}
