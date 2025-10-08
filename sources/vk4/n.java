package vk4;

import android.graphics.Bitmap;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes6.dex */
public class n implements n3 {

    /* renamed from: d */
    public final /* synthetic */ s f384073d;

    public n(s sVar) {
        this.f384073d = sVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        r rVar;
        int i16 = message.what;
        s sVar = this.f384073d;
        if (i16 != 1) {
            if (i16 != 2 || (rVar = sVar.f384090d) == null) {
                return false;
            }
            rVar.a(sVar.f384089c);
            return false;
        }
        Bitmap bitmap = sVar.f384088b.getBitmap();
        if (bitmap == null) {
            return false;
        }
        ot4.d.b(new q(sVar, bitmap), "ViewCaptureHelper_SaveBitmap");
        sVar.f384088b = null;
        return false;
    }
}
