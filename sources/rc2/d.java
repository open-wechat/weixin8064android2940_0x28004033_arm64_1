package rc2;

import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f344166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f344167e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, f0 f0Var) {
        super(1);
        this.f344166d = context;
        this.f344167e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Context context = this.f344166d;
            u7.h(context, context.getString(R.string.e8e));
            yk2.a aVar = this.f344167e.I;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            aVar.l2();
        }
        return oh5.f0.f319900a;
    }
}
