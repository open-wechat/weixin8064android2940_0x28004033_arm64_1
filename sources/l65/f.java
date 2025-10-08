package l65;

import android.graphics.Bitmap;
import com.tencent.tav.coremedia.CMTime;
import kotlin.jvm.internal.g0;

/* loaded from: classes5.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CMTime f296172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f296173e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f296174f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(CMTime cMTime, g0 g0Var, Bitmap bitmap) {
        super(1);
        this.f296172d = cMTime;
        this.f296173e = g0Var;
        this.f296174f = bitmap;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        d it = (d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (kotlin.jvm.internal.o.b(it.f296170c, this.f296172d)) {
            g0 g0Var = this.f296173e;
            long j16 = it.f296168a;
            g0Var.f292780d = j16;
            it.f296169b.invoke(Long.valueOf(j16), this.f296174f);
            z16 = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
