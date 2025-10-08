package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class xu implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ dv f99276d;

    /* renamed from: e */
    public final /* synthetic */ y32.t f99277e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.kr f99278f;

    /* renamed from: g */
    public final /* synthetic */ int f99279g;

    public xu(dv dvVar, y32.t tVar, com.tencent.mm.plugin.finder.feed.kr krVar, int i16) {
        this.f99276d = dvVar;
        this.f99277e = tVar;
        this.f99278f = krVar;
        this.f99279g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderStreamJumpHotCardConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dv dvVar = this.f99276d;
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context;
        Object tag = this.f99277e.f429327b.f429254a.getTag();
        dv.n(dvVar, mMActivity, tag instanceof FinderObject ? (FinderObject) tag : null, this.f99278f, 1, this.f99279g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderStreamJumpHotCardConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
