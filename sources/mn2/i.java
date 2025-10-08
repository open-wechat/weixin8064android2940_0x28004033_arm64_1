package mn2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.g0;

/* loaded from: classes5.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f305962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f305963e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f305964f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f305965g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(long j16, g0 g0Var, Bitmap bitmap, j jVar) {
        super(1);
        this.f305962d = j16;
        this.f305963e = g0Var;
        this.f305964f = bitmap;
        this.f305965g = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        g it = (g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        long j16 = it.f305958a;
        if (j16 == this.f305962d) {
            this.f305963e.f292780d = j16;
            Long lValueOf = Long.valueOf(j16);
            di5.p pVar = it.f305959b;
            Bitmap bitmap = this.f305964f;
            pVar.invoke(lValueOf, bitmap);
            m2.j(this.f305965g.f305969c, "callback " + j16 + ", " + bitmap, null);
            z16 = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
