package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class av implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ dv f97402d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.kr f97403e;

    /* renamed from: f */
    public final /* synthetic */ int f97404f;

    public av(dv dvVar, com.tencent.mm.plugin.finder.feed.kr krVar, int i16) {
        this.f97402d = dvVar;
        this.f97403e = krVar;
        this.f97404f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderStreamJumpHotCardConvert$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dv dvVar = this.f97402d;
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        dv.n(dvVar, (MMActivity) context, null, this.f97403e, 3, this.f97404f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderStreamJumpHotCardConvert$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
