package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;

/* loaded from: classes6.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ di5.l f427463d;

    /* renamed from: e */
    public final /* synthetic */ b2 f427464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(di5.l lVar, b2 b2Var) {
        super(1);
        this.f427463d = lVar;
        this.f427464e = b2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f427463d.invoke(Boolean.valueOf(zBooleanValue));
        if (!zBooleanValue) {
            Activity context = this.f427464e.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).f65683m.f322081g = "";
        }
        return oh5.f0.f319900a;
    }
}
