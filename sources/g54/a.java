package g54;

import android.view.KeyEvent;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a extends r {
    @Override // c75.r
    public int e() {
        return R.layout.f45549dx4;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        c64.a item = (c64.a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        KeyEvent.Callback callback = holder.itemView;
        if (callback instanceof s44.s0) {
            o.e(callback, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.api.IStatusUpdate");
            ((s44.s0) callback).o2(tf1.a.a());
        }
    }

    @Override // c75.r
    public void l(s0 holder) {
        o.g(holder, "holder");
        holder.toString();
    }
}
