package fu0;

import android.app.Activity;
import android.graphics.Bitmap;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.lang.ref.WeakReference;
import xu0.d;

/* loaded from: classes4.dex */
public class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f233622a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeakReference f233623b;

    public a(String str, WeakReference weakReference) {
        this.f233622a = str;
        this.f233623b = weakReference;
    }

    @Override // xu0.d
    public void a(boolean z16, Object... objArr) throws Throwable {
        Boolean boolValueOf = Boolean.valueOf(z16);
        String str = this.f233622a;
        m2.s("MicroMsg.OpenSdkBridge", "doSendImage onImageDownload success? %s=%b", str, boolValueOf);
        if (z16) {
            Bitmap bitmapF = x.F(str, null);
            Activity activity = (Activity) this.f233623b.get();
            if (bitmapF == null) {
                m2.s("MicroMsg.OpenSdkBridge", "doSendImage null bitmap", null);
            }
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                m2.s("MicroMsg.OpenSdkBridge", "doSendImage null or finished context", null);
                return;
            }
            WXImageObject wXImageObject = new WXImageObject(bitmapF);
            WXMediaMessage wXMediaMessage = new WXMediaMessage();
            wXMediaMessage.mediaObject = wXImageObject;
            SendMessageToWX.Req req = new SendMessageToWX.Req();
            req.transaction = "com.tencent.wework.img";
            req.message = wXMediaMessage;
            req.scene = 0;
            b.b(activity, req);
        }
    }
}
