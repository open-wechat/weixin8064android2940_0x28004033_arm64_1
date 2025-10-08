package tg;

import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import oh5.f0;

/* loaded from: classes11.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlattParcelable f364307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FlattParcelable flattParcelable) {
        super(0);
        this.f364307d = flattParcelable;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            com.tencent.matrix.battery.accumulate.persist.a.f33966a.b(this.f364307d);
        } catch (Throwable th6) {
            m2.s("MicroMsg.proc.FlattParcelable", new IOException("clear err: " + th6.getMessage()).getMessage(), null);
        }
        return f0.f319900a;
    }
}
