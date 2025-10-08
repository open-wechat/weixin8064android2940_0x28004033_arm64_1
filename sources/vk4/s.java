package vk4;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class s {

    /* renamed from: f */
    public static String f384086f;

    /* renamed from: a */
    public final q3 f384087a;

    /* renamed from: b */
    public MMWebView f384088b;

    /* renamed from: c */
    public String f384089c;

    /* renamed from: d */
    public r f384090d;

    /* renamed from: e */
    public final n3 f384091e;

    public s() {
        n nVar = new n(this);
        this.f384091e = nVar;
        this.f384087a = new q3(Looper.getMainLooper(), nVar);
    }

    public void a(MMWebView mMWebView, r rVar) {
        this.f384088b = mMWebView;
        this.f384090d = rVar;
        this.f384087a.sendEmptyMessage(1);
    }

    public void b() {
        ot4.d.b(new p(this, null), "ViewCaptureHelper_DeleteBitmap");
    }
}
