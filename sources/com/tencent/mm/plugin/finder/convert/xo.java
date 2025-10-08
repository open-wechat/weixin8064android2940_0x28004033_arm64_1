package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import wq4.oc2;

/* loaded from: classes2.dex */
public final class xo extends Cdo {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo(xn data) {
        super(R.layout.b3u, data);
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void q(c75.s0 holder, sf2.g gVar, int i16, List list) throws JSONException {
        boolean z16;
        boolean z17;
        int i17;
        FinderJumpInfo finderJumpInfo;
        sf2.x3 item = (sf2.x3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        gl.dd ddVar = item.f355358d;
        oc2 oc2Var = ddVar.field_notify;
        if (oc2Var != null) {
            ((TextView) holder.n(R.id.jud)).setText(oc2Var.getString(0));
            ((TextView) holder.n(R.id.f42362jt2)).setText(oc2Var.getString(1));
            View viewN = holder.n(R.id.cvz);
            View viewN2 = holder.n(R.id.f41769h94);
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderMsgNotifyConvert", "title=" + oc2Var.getString(0) + ",content=" + oc2Var.getString(1) + ",subType=" + oc2Var.getInteger(2) + ",link=" + oc2Var.getString(3) + '!', null);
            }
            if (oc2Var.getInteger(2) == 1 || ((oc2Var.getInteger(2) == 2 && !com.tencent.mm.sdk.platformtools.x8.K0(oc2Var.getString(3))) || oc2Var.getInteger(2) == 6)) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgNotifyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgNotify;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgNotifyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgNotify;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                i17 = 2;
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgNotifyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgNotify;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderMsgNotifyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgNotify;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgNotifyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgNotify;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgNotifyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgNotify;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                i17 = 2;
                ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgNotifyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgNotify;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderMsgNotifyConvert", "convertMsg", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderMsgNotify;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long j16 = ddVar.field_id;
            if (oc2Var.getInteger(i17) != 6 || (finderJumpInfo = (FinderJumpInfo) oc2Var.getCustom(7)) == null) {
                return;
            }
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((fk2.f3) mVarC).yg(context, l0Var, j16, false);
        }
    }
}
