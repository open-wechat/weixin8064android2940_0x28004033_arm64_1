package i52;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import pp2.n7;
import wd2.p4;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f267123d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context) {
        super(0);
        this.f267123d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f267123d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((p4) ((n7) zVar.a((AppCompatActivity) context).c(n7.class))).D3(null);
        return oh5.f0.f319900a;
    }
}
