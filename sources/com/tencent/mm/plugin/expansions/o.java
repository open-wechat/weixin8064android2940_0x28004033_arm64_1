package com.tencent.mm.plugin.expansions;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import java.util.concurrent.Callable;

/* loaded from: classes13.dex */
public class o implements Callable {

    /* renamed from: d */
    public final /* synthetic */ Boolean f94224d;

    /* renamed from: e */
    public final /* synthetic */ p f94225e;

    public o(p pVar, Boolean bool) {
        this.f94225e = pVar;
        this.f94224d = bool;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        this.f94225e.f94226a.a(new IPCBoolean(this.f94224d.booleanValue()));
        return null;
    }
}
