package r93;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public final class m0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ u0 f343600a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(u0 u0Var, Looper looper) {
        super(looper);
        this.f343600a = u0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        u0 u0Var = this.f343600a;
        if (i16 == u0Var.f343634g) {
            ((ProgressBar) u0Var.getRootView().findViewById(R.id.tht)).setVisibility(0);
            return;
        }
        u0Var.getClass();
        if (i16 == 0) {
            u0Var.L3();
            u0Var.K3();
            Context context = u0Var.getRootView().getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((MultiTaskUIC) zVar.a((AppCompatActivity) context).a(MultiTaskUIC.class)).G3(true);
        }
    }
}
