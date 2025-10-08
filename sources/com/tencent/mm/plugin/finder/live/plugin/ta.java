package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;

/* loaded from: classes3.dex */
public final class ta extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ua f108399d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(ua uaVar) {
        super(1);
        this.f108399d = uaVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObjectDesc it = (FinderObjectDesc) obj;
        kotlin.jvm.internal.o.g(it, "it");
        aj0.c cVar = this.f108399d.f108510p;
        aj0.b bVar = aj0.b.D1;
        Bundle bundle = new Bundle();
        bundle.putByteArray("PARAM_KEY_POST_OBJECT_DESC", it.toByteArray());
        cVar.statusChange(bVar, bundle);
        return oh5.f0.f319900a;
    }
}
