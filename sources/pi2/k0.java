package pi2;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k0 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.awn;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01a1  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r24, c75.c r25, int r26, int r27, boolean r28, java.util.List r29) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pi2.k0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.f43183n02);
        kotlin.jvm.internal.o.d(textView);
        j42.n.c(textView);
        holder.itemView.setOnClickListener(null);
        holder.itemView.setClickable(false);
    }
}
