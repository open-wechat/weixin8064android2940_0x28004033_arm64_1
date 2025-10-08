package ss0;

import com.tencent.mm.sdk.platformtools.a3;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.b0;

/* loaded from: classes.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f358558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f358559e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(long j16, int i16) {
        super(0);
        this.f358558d = j16;
        this.f358559e = i16;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(this.f358558d / 1000.0f)}, 1));
        o.f(str, "format(...)");
        co.a.makeText(a3.f181960a, b0.b("\n                template video make done!\n                totalCost = [" + str + "s]\n                workType = [" + this.f358559e + "]\n                "), 1).show();
        return f0.f319900a;
    }
}
