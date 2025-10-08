package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes.dex */
public final class s5 implements pp2.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176385a;

    public s5(com.tencent.mm.ipcinvoker.r rVar) {
        this.f176385a = rVar;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        Integer num = (Integer) obj;
        com.tencent.mm.ipcinvoker.r rVar = this.f176385a;
        if (rVar != null) {
            rVar.a(new IPCInteger(num != null ? num.intValue() : 0));
        }
    }
}
