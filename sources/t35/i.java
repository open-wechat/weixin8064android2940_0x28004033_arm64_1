package t35;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ViewRoomDescTipsStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import nt0.w1;
import wk5.n0;

/* loaded from: classes7.dex */
public final class i extends c {

    /* renamed from: e */
    public final nx4.c f360678e;

    /* renamed from: f */
    public final com.tencent.mm.ui.tipsbar.d f360679f;

    /* renamed from: g */
    public final v35.d f360680g;

    public i(nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext, v35.d processor) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f360678e = ui6;
        this.f360679f = tipsBarContext;
        this.f360680g = processor;
    }

    @Override // c75.r
    public int e() {
        return R.layout.xr;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        long j16;
        u35.c item = (u35.c) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.n(R.id.ll);
        View viewN = holder.n(R.id.m38);
        e2 e2Var = item.f369716u;
        String str = e2Var.field_chatroomname;
        String str2 = e2Var.field_chatroomnotice;
        kotlin.jvm.internal.o.d(str2);
        String input = n0.q0(str2).toString();
        Pattern patternCompile = Pattern.compile("\n");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        kotlin.jvm.internal.o.g(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        textView.setText(strReplaceAll);
        com.tencent.mm.ui.tipsbar.d dVar = this.f360679f;
        int i18 = dVar.a() ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/ui/tipsbar/convert/ChatRoomNotifyTipsBarConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/tipsbar/data/ChatRoomNotifyTipsBarData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/ui/tipsbar/convert/ChatRoomNotifyTipsBarConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/tipsbar/data/ChatRoomNotifyTipsBarData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean zB = x8.K0(e2Var.field_roomowner) ? false : kotlin.jvm.internal.o.b(e2Var.field_roomowner, w1.s());
        boolean zO0 = e2Var.O0(w1.s());
        holder.itemView.setOnClickListener(new g(str, zB, zO0, holder, item));
        ViewRoomDescTipsStruct viewRoomDescTipsStruct = new ViewRoomDescTipsStruct();
        viewRoomDescTipsStruct.p(str);
        viewRoomDescTipsStruct.f58715f = e2Var.field_memberCount;
        if (zB) {
            j16 = 1;
        } else {
            j16 = zO0 ? 2 : 0;
        }
        viewRoomDescTipsStruct.f58714e = j16;
        viewRoomDescTipsStruct.q("" + e2Var.field_chatroomnoticePublishTime);
        viewRoomDescTipsStruct.f58716g = 22L;
        v35.d dVar2 = this.f360680g;
        dVar2.f378079f = viewRoomDescTipsStruct;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        n(itemView, i16, dVar, new h(this));
        dVar2.f378081h = true;
    }

    @Override // t35.c, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
