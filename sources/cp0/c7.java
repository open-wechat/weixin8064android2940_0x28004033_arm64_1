package cp0;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class c7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f7 f204759d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(f7 f7Var) {
        super(1);
        this.f204759d = f7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        Resources resourcesA = js4.m.a(this.f204759d.getContext());
        if (fFloatValue > 0.0f) {
            ThreadLocal threadLocal = w3.q.f388726a;
            return w3.l.a(resourcesA, R.drawable.cn1, null);
        }
        ThreadLocal threadLocal2 = w3.q.f388726a;
        return w3.l.a(resourcesA, R.drawable.cni, null);
    }
}
