package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;

/* loaded from: classes8.dex */
public class j2 implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuggageLocalFileObjectManager f71841a;

    public j2(LuggageLocalFileObjectManager luggageLocalFileObjectManager) {
        this.f71841a = luggageLocalFileObjectManager;
    }

    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        return this.f71841a.h(r6Var, true);
    }
}
