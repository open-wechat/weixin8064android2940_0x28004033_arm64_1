package j72;

import android.view.View;
import androidx.recyclerview.widget.h3;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class p1 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f278304d;

    public p1(c2 c2Var) {
        this.f278304d = c2Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        di5.r rVar = this.f278304d.f278138h;
        if (rVar != null) {
            ((x1) rVar).E(adapter, view, Integer.valueOf(i16), holder);
        }
    }
}
