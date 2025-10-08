package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;

/* loaded from: classes3.dex */
public final /* synthetic */ class w extends kotlin.jvm.internal.m implements di5.p {
    public w(Object obj) {
        super(2, obj, b2.class, "switchMovieOption", "switchMovieOption(ZZ)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        b2 b2Var = (b2) this.receiver;
        Activity context = b2Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        b2Var.B = ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).O3(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2));
        return oh5.f0.f319900a;
    }
}
