package kb4;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f288264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f288265e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f288266f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i1 i1Var, h0 h0Var, Object obj) {
        super(2);
        this.f288264d = i1Var;
        this.f288265e = h0Var;
        this.f288266f = obj;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        StringBuilder sb6 = new StringBuilder("requestFrames finish, timeMs:");
        sb6.append(jLongValue);
        sb6.append(", bitmap:");
        sb6.append(bitmap);
        sb6.append(", size:[");
        sb6.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb6.append(", ");
        sb6.append(bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null);
        sb6.append("], source size:[");
        sb6.append(this.f288264d.f165556l.f296196k);
        sb6.append(", ");
        sb6.append(this.f288264d.f165556l.f296197l);
        sb6.append(']');
        m2.j("MicroMsg.LocalEffectManager", sb6.toString(), null);
        this.f288265e.f292782d = bitmap;
        Object obj3 = this.f288266f;
        synchronized (obj3) {
            try {
                obj3.notifyAll();
            } catch (Exception e16) {
                m2.n("MicroMsg.LocalEffectManager", e16, "", new Object[0]);
            }
        }
        return f0.f319900a;
    }
}
