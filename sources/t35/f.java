package t35;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class f extends c {

    /* renamed from: e, reason: collision with root package name */
    public final nx4.c f360670e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.ui.tipsbar.d f360671f;

    public f(nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext, v35.b processor) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f360670e = ui6;
        this.f360671f = tipsBarContext;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44694xr;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        u35.b item = (u35.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o(holder, item, i16, i17, z16, list);
        ((TextView) holder.n(R.id.f39438ll)).setText(this.f360670e.g().getString(R.string.b29, Integer.valueOf(item.f369715u)));
        View viewN = holder.n(R.id.m38);
        com.tencent.mm.ui.tipsbar.d dVar = this.f360671f;
        int i18 = dVar.a() ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/ui/tipsbar/convert/ChatRoomInviteTipsBarConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/tipsbar/data/ChatRoomInviteTipsBarData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/ui/tipsbar/convert/ChatRoomInviteTipsBarConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/tipsbar/data/ChatRoomInviteTipsBarData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        holder.itemView.setOnClickListener(new d(this, item));
        ((WeImageView) holder.n(R.id.f39440ln)).s(R.raw.icons_filled_invite_group, R.color.aaq);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        n(itemView, i16, dVar, new e(this));
    }

    @Override // t35.c, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
