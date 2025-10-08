package b32;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f11553d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context) {
        super(1);
        this.f11553d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object tag = it.getTag(R.id.f40975e61);
        String str = tag instanceof String ? (String) tag : null;
        String string = "";
        if (str == null) {
            str = "";
        }
        Object tag2 = it.getTag(R.id.e5o);
        String str2 = tag2 instanceof String ? (String) tag2 : null;
        if (str2 == null) {
            str2 = "";
        }
        Object tag3 = it.getTag(R.id.f40974e60);
        Boolean bool = tag3 instanceof Boolean ? (Boolean) tag3 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object tag4 = it.getTag(R.id.e5z);
        Boolean bool2 = tag4 instanceof Boolean ? (Boolean) tag4 : null;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Object tag5 = it.getTag(R.id.f40983e73);
        Integer num = tag5 instanceof Integer ? (Integer) tag5 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        Context context = this.f11553d;
        if (iIntValue == 2) {
            string = context.getString(R.string.elb);
        } else if (iIntValue == 4) {
            string = context.getString(R.string.ele);
        } else if (iIntValue == 9) {
            string = context.getString(R.string.eld);
        }
        kotlin.jvm.internal.o.d(string);
        if (zBooleanValue) {
            string = context.getString(R.string.f8k) + string;
        }
        String string2 = context.getString(zBooleanValue2 ? R.string.ci7 : R.string.ci6);
        kotlin.jvm.internal.o.d(string2);
        String string3 = context.getString(R.string.ez8, string, string2, str, str2);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        return string3;
    }
}
