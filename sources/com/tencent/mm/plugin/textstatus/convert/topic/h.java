package com.tencent.mm.plugin.textstatus.convert.topic;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.v3;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class h implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f163383d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163384e;

    public h(d dVar, s0 s0Var) {
        this.f163383d = dVar;
        this.f163384e = s0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException, IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/topic/SameTopicFriendItemConvert$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        StringBuilder sb6 = new StringBuilder("\n                        userName: ");
        d dVar = this.f163383d;
        b64.f fVar = dVar.f163363g;
        sb6.append(fVar != null ? fVar.field_UserName : null);
        sb6.append(",\n                        statusId: ");
        b64.f fVar2 = dVar.f163363g;
        sb6.append(fVar2 != null ? fVar2.field_StatusID : null);
        sb6.append(",\n                        iconId: ");
        b64.f fVar3 = dVar.f163363g;
        sb6.append(fVar3 != null ? fVar3.field_IconID : null);
        sb6.append(",    iconDesc: ");
        p64.f0 f0Var = p64.f0.f325331a;
        b64.f fVar4 = dVar.f163363g;
        sb6.append(f0Var.l(fVar4 != null ? fVar4.field_IconID : null));
        sb6.append(",  \n                        clusterId: ");
        b64.f fVar5 = dVar.f163363g;
        sb6.append(fVar5 != null ? fVar5.field_TopicId : null);
        sb6.append(",\n                        topicId: ");
        b64.f fVar6 = dVar.f163363g;
        sb6.append(fVar6 != null ? fVar6.field_TopicId : null);
        sb6.append(",\n                    ");
        String strB = wk5.b0.b(sb6.toString());
        Context context = this.f163384e.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        v3.a((Activity) context, 0, 0, 0, strB, R.drawable.b76, null, null, null);
        ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/convert/topic/SameTopicFriendItemConvert$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
