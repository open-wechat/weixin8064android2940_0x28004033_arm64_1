package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;

/* loaded from: classes3.dex */
public final /* synthetic */ class m0 extends kotlin.jvm.internal.m implements di5.l {
    public m0(Object obj) {
        super(1, obj, b2.class, "launchSwitchMovieOptionJob", "launchSwitchMovieOptionJob(Lcom/tencent/mm/mj_template/maas/uic/IMaasSdkUIC$MusicPickerSwitchOption;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        os0.i p06 = (os0.i) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        b2 b2Var = (b2) this.receiver;
        b2Var.getClass();
        Activity context = b2Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        b2Var.B = ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).O3(p06.f321898a, p06.f321899b);
        return oh5.f0.f319900a;
    }
}
