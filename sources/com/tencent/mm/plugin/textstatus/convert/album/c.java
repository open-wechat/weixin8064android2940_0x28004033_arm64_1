package com.tencent.mm.plugin.textstatus.convert.album;

import android.content.Context;
import android.view.View;
import c75.s0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f163310d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163311e;

    /* renamed from: f */
    public final /* synthetic */ u54.c f163312f;

    public c(d dVar, s0 s0Var, u54.c cVar) {
        this.f163310d = dVar;
        this.f163311e = s0Var;
        this.f163312f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/album/HistoryCalendarItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f163310d.f163313e;
        Context context = this.f163311e.f20431e;
        o.f(context, "getContext(...)");
        long j16 = this.f163312f.f370165i;
        ((e) bVar).getClass();
        f64.o.j(f64.o.f226133a, 2L, 0L, null, 6, null);
        p64.d.f325305j.b(j16, context);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/album/HistoryCalendarItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
