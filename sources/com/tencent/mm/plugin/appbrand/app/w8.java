package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes4.dex */
public final class w8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f70976a;

    public w8(String str) {
        this.f70976a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String str = this.f70976a;
        if (str == null || str.length() == 0) {
            e65.u.b().a("invalid appId");
        } else {
            df0.a.b(new IPCString(str), new n8(), new v8(e65.u.c()));
        }
        return 0;
    }
}
