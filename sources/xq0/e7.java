package xq0;

import android.widget.Toast;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class e7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJError f426331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426332e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(MJError mJError, ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426331d = mJError;
        this.f426332e = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        String aigcWordingTimeout;
        MJError mJError = this.f426331d;
        int errorCode = mJError.getErrorCode();
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426332e;
        if (errorCode == 1) {
            String message = mJError.message;
            kotlin.jvm.internal.o.f(message, "message");
            if (wk5.n0.y(message, "AigcResultCodeReject", false)) {
                aigcWordingTimeout = shootComposingPluginLayout.getAigcWordingReject();
            } else {
                String message2 = mJError.message;
                kotlin.jvm.internal.o.f(message2, "message");
                if (wk5.n0.y(message2, "AigcResultCodeTimeout", false)) {
                    aigcWordingTimeout = shootComposingPluginLayout.getAigcWordingTimeout();
                } else {
                    String message3 = mJError.message;
                    kotlin.jvm.internal.o.f(message3, "message");
                    aigcWordingTimeout = wk5.n0.y(message3, "AigcResultCodeInsecurity", false) ? shootComposingPluginLayout.getAigcWordingInsecurity() : shootComposingPluginLayout.getAigcWordingFailed();
                }
            }
        } else {
            aigcWordingTimeout = mJError.getErrorCode() == 87 ? shootComposingPluginLayout.getAigcWordingTimeout() : shootComposingPluginLayout.getAigcWordingFailed();
        }
        Toast toastMakeText = tw4.u7.makeText(shootComposingPluginLayout.getContext(), aigcWordingTimeout, 0);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.show();
        if (shootComposingPluginLayout.B1) {
            ShootComposingPluginLayout.h0(shootComposingPluginLayout);
            shootComposingPluginLayout.u0();
        }
        return oh5.f0.f319900a;
    }
}
