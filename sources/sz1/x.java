package sz1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.facedetectaction.ui.FaceAgreementUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class x implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f359825a;

    public x(FaceAgreementUI faceAgreementUI, Context context) {
        this.f359825a = context;
    }

    @Override // sz1.b0
    public void a(String str) {
        m2.j("MicroMsg.FaceAgreementUI", "click %s", str);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(this.f359825a, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
