package rc2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f344328e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f0 f0Var, Context context) {
        super(1);
        this.f344327d = f0Var;
        this.f344328e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Context context = this.f344328e;
        String string = (iIntValue == 2 && f0.Q(this.f344327d)) ? context.getString(R.string.f47676e93) : context.getString(R.string.f47675e92);
        kotlin.jvm.internal.o.d(string);
        return string;
    }
}
