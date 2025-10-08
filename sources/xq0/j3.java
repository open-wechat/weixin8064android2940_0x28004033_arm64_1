package xq0;

import android.widget.TextView;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class j3 extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f426448g;

    /* renamed from: h, reason: collision with root package name */
    public de5.c f426449h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(TextView recordTimeTv) {
        super(recordTimeTv);
        kotlin.jvm.internal.o.g(recordTimeTv, "recordTimeTv");
    }

    public final void b() {
        try {
            Result.Companion companion = Result.INSTANCE;
            setVisibility(8);
            de5.c cVar = this.f426449h;
            if (cVar != null) {
                cVar.cancel(true);
            }
            this.f426449h = null;
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }

    public final void c(int i16) {
        int i17 = i16 / 1000;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i17 / 60), Integer.valueOf(i17 % 60)}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        this.f426200d.post(new i3(this, str));
    }

    @Override // ki3.r2
    public void onDetach() {
        b();
    }
}
