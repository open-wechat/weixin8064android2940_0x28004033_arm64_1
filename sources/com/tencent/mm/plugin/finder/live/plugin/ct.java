package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ct implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f106275d;

    public ct(bu buVar) {
        this.f106275d = buVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin$initListener$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bu buVar = this.f106275d;
        FinderObject finderObject = ((zd2.v0) buVar.P0(zd2.v0.class)).f444180m;
        if (finderObject != null) {
            ((zd2.v0) buVar.P0(zd2.v0.class)).E1 = false;
            bv4.m mVarC = bv4.n0.c(dz0.na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = buVar.R0().getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            dz0.na.E2((dz0.na) mVarC, (MMActivity) context, FinderItem.Companion.a(finderObject, 16384), null, 0, null, 28, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin$initListener$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
