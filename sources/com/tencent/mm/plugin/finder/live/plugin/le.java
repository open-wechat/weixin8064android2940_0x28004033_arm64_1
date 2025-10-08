package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.os.Message;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class le implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f107314d;

    public le(vf vfVar) {
        this.f107314d = vfVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.what;
        int i17 = vf.f108679t1;
        vf vfVar = this.f107314d;
        if (i16 == i17) {
            Object obj = it.obj;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.plugin.finder.live.model.IFinderLiveMsg>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tencent.mm.plugin.finder.live.model.IFinderLiveMsg> }");
            vfVar.O1((ArrayList) obj, true, it.arg1 == 1, Boolean.valueOf(it.arg2 == 1));
        } else if (i16 == vf.f108680u1) {
            Object obj2 = it.obj;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.plugin.finder.live.model.IFinderLiveMsg>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tencent.mm.plugin.finder.live.model.IFinderLiveMsg> }");
            vfVar.O1((ArrayList) obj2, false, it.arg1 == 1, Boolean.TRUE);
        } else if (i16 == vf.f108681v1) {
            Object obj3 = it.obj;
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.plugin.finder.live.model.IFinderLiveMsg>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tencent.mm.plugin.finder.live.model.IFinderLiveMsg> }");
            vfVar.M1((ArrayList) obj3, Boolean.TRUE, true);
        }
        return true;
    }
}
