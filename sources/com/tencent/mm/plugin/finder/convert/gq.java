package com.tencent.mm.plugin.finder.convert;

import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import java.util.List;
import wq4.fx4;
import wq4.yb5;
import wq4.yw4;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class gq extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b5a;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        fx4 fx4Var;
        yw4 yw4Var;
        sf2.j4 item = (sf2.j4) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("[onBindViewHolder], ");
        yb5 yb5Var = item.f355427d;
        sb6.append(yb5Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderPoiRelateConvert", sb6.toString(), null);
        TextView textView = (TextView) holder.n(R.id.ooy);
        TextView textView2 = (TextView) holder.n(R.id.oox);
        CheckBox checkBox = (CheckBox) holder.n(R.id.bdj);
        if (checkBox != null) {
            checkBox.setChecked(item.f355428e);
        }
        zw5 zw5Var = (zw5) yb5Var.getCustom(0);
        if (zw5Var == null || (fx4Var = zw5Var.f416444d) == null || (yw4Var = fx4Var.f399475d) == null) {
            return;
        }
        if (textView != null) {
            textView.setText(yw4Var.f415576e);
        }
        String str = yw4Var.f415590v + APLogFileUtil.SEPARATOR_LOG + yw4Var.f415579h;
        if (textView2 == null) {
            return;
        }
        textView2.setText(str);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
