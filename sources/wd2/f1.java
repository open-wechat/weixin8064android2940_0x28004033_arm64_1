package wd2;

import android.view.View;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class f1 implements k55.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x3 f390867a;

    public f1(x3 x3Var) {
        this.f390867a = x3Var;
    }

    @Override // k55.u
    public void a(View v16, k55.t item, String curSelect) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(curSelect, "curSelect");
        if (item.f286518b == 6) {
            this.f390867a.P3().append("\n");
        }
    }

    @Override // k55.u
    public void b(List items, int i16) {
        kotlin.jvm.internal.o.g(items, "items");
        if (i16 == 8 || i16 == 1) {
            return;
        }
        String string = this.f390867a.getContext().getString(R.string.f49424la5);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        items.add(new k55.t(string, 6));
    }
}
