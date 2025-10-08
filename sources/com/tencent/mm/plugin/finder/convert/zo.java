package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class zo extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f45101b40;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.y3 item = (sf2.y3) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        int i18 = bVarV2 != null ? bVarV2.field_systemMsgCount : 0;
        TextView textView = (TextView) holder.n(R.id.jue);
        if (i18 > 0) {
            textView.setVisibility(0);
            textView.setText(i18 > 999 ? "999+" : String.valueOf(i18));
        } else {
            textView.setVisibility(8);
        }
        holder.itemView.setOnTouchListener(new yo(textView));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
