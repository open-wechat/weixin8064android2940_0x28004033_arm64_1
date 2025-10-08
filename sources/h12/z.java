package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context) {
        super(1);
        this.f258045d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object tag = it.getTag();
        String string = this.f258045d.getString(kotlin.jvm.internal.o.b(tag instanceof Boolean ? (Boolean) tag : null, Boolean.TRUE) ? R.string.gyu : R.string.gyy);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
