package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class xa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f99231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99232e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99233f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f99234g;

    public xa(od odVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, View view) {
        this.f99231d = odVar;
        this.f99232e = s0Var;
        this.f99233f = baseFinderFeed;
        this.f99234g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshCommentLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        od odVar = this.f99231d;
        c75.s0 s0Var = this.f99232e;
        BaseFinderFeed baseFinderFeed = this.f99233f;
        boolean zC0 = odVar.c0();
        od odVar2 = this.f99231d;
        c75.s0 s0Var2 = this.f99232e;
        od.x0(odVar, s0Var, baseFinderFeed, false, 0L, null, 0, 0, zC0, 0L, odVar2.L(s0Var2), 2, 376, null);
        if (s0Var2.getAdapterPosition() == 0) {
            Context context = s0Var2.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            wl2.q qVar = ((wl2.w) zVar.a((AppCompatActivity) context).a(wl2.w.class)).f393450f;
            if (qVar != null) {
                qVar.a();
                qVar.b(FFmpegMetadataRetriever.METADATA_KEY_COMMENT);
            }
        }
        h12.u uVar = h12.j0.f258004e;
        kotlin.jvm.internal.o.d(view);
        this.f99234g.announceForAccessibility(uVar.b(view));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshCommentLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
