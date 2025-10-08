package hr0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import jr0.z7;

/* loaded from: classes6.dex */
public final class b1 extends xq0.a {
    /* JADX WARN: Illegal instructions before constructor call */
    public b1(ViewGroup sideToolbar, z7 templateCorePlugin) {
        kotlin.jvm.internal.o.g(sideToolbar, "sideToolbar");
        kotlin.jvm.internal.o.g(templateCorePlugin, "templateCorePlugin");
        View viewFindViewById = sideToolbar.findViewById(R.id.r5b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        super(viewFindViewById);
        this.f426200d.setOnClickListener(new a1(this, templateCorePlugin));
    }
}
