package p43;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.graphics.MMBitmapFactory$Options;
import com.tencent.mm.plugin.media.image.SwitchableImageContainer;

/* loaded from: classes3.dex */
public final class q extends q43.m {

    /* renamed from: a */
    public final /* synthetic */ SwitchableImageContainer f324384a;

    public q(SwitchableImageContainer switchableImageContainer) {
        this.f324384a = switchableImageContainer;
    }

    @Override // q43.i
    public void a(q43.f param, q43.h result) {
        kotlin.jvm.internal.o.g(param, "param");
        kotlin.jvm.internal.o.g(result, "result");
        SwitchableImageContainer switchableImageContainer = this.f324384a;
        Bitmap bitmap = result.f333069a;
        if (bitmap == null) {
            int i16 = SwitchableImageContainer.f139785i;
            switchableImageContainer.h("onLoadFinish but bmp null", new Object[0]);
        } else {
            int i17 = SwitchableImageContainer.f139785i;
            switchableImageContainer.f(bitmap);
        }
    }

    @Override // q43.i
    public void b(q43.f param, MMBitmapFactory$Options options) {
        kotlin.jvm.internal.o.g(param, "param");
        kotlin.jvm.internal.o.g(options, "options");
        o oVar = this.f324384a.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
        if (oVar != null) {
            oVar.q(((BitmapFactory.Options) options).outWidth, ((BitmapFactory.Options) options).outHeight);
        }
    }
}
