package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes.dex */
public final class k1 implements pp2.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176165a;

    public k1(com.tencent.mm.ipcinvoker.r rVar) {
        this.f176165a = rVar;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        String str = (String) obj;
        com.tencent.mm.ipcinvoker.r rVar = this.f176165a;
        if (rVar != null) {
            if (str == null) {
                str = "";
            }
            rVar.a(new IPCString(str));
        }
    }
}
