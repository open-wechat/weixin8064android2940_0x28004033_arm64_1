package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258039d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context) {
        super(1);
        this.f258039d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        i12.a aVar = i12.b.f266201d;
        Object tag = view.getTag(R.id.rl_);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        Context context = this.f258039d;
        if (num == null) {
            String string = context.getString(R.string.mqa);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        long jIntValue = num.intValue() / 60;
        long jIntValue2 = num.intValue() % 60;
        if (jIntValue == 0) {
            String string2 = context.getString(R.string.mqc, Long.valueOf(jIntValue2));
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        String string3 = context.getString(R.string.mqb, Long.valueOf(jIntValue), Long.valueOf(jIntValue2));
        kotlin.jvm.internal.o.d(string3);
        return string3;
    }
}
