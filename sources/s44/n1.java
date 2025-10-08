package s44;

import android.graphics.BitmapFactory;
import android.os.ResultReceiver;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f351843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f351844e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(d1 d1Var, ResultReceiver resultReceiver) {
        super(1);
        this.f351843d = d1Var;
        this.f351844e = resultReceiver;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IOException {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(it);
        o1.c(this.f351843d, this.f351844e, it, optionsJ0.outWidth, optionsJ0.outHeight);
        return oh5.f0.f319900a;
    }
}
