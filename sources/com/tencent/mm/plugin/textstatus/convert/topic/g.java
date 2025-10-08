package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import c75.s0;
import com.tencent.mm.plugin.textstatus.ui.TextStatusCardFeedsActivity;
import com.tencent.mm.plugin.textstatus.ui.l3;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s0 f163375d;

    /* renamed from: e */
    public final /* synthetic */ d f163376e;

    /* renamed from: f */
    public final /* synthetic */ ImageView f163377f;

    public g(s0 s0Var, d dVar, ImageView imageView) {
        this.f163375d = s0Var;
        this.f163376e = dVar;
        this.f163377f = imageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/topic/SameTopicFriendItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l3 l3Var = TextStatusCardFeedsActivity.f163539p;
        Context context = this.f163375d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d dVar = this.f163376e;
        l3.b(l3Var, context, dVar.f163361e, 1002, null, null, this.f163377f, null, null, 216, null);
        f64.o oVar = f64.o.f226133a;
        b64.f fVar = dVar.f163363g;
        String str = fVar != null ? fVar.field_IconID : null;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = dVar.f163361e;
        int size = dVar.f163360d.f19818d.f341982b.size();
        b64.f fVar2 = dVar.f163363g;
        String str4 = fVar2 != null ? ja0.i0.x(fVar2, false, 1, null).f219268i : null;
        b64.f fVar3 = dVar.f163363g;
        f64.o.h(oVar, 7L, str2, size, str3, null, null, 0, 0L, 0L, str4, fVar3 != null ? Integer.valueOf(ja0.i0.x(fVar3, false, 1, null).f219275s) : null, null, null, null, 14832, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/topic/SameTopicFriendItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
