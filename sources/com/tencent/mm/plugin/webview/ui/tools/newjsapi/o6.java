package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes.dex */
public final class o6 implements pp2.p8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176288a;

    public o6(com.tencent.mm.ipcinvoker.r rVar) {
        this.f176288a = rVar;
    }

    @Override // pp2.p8
    public final void a(int i16, String str) {
        com.tencent.mm.ipcinvoker.r rVar = this.f176288a;
        if (i16 == 1) {
            if (rVar != null) {
                rVar.a(new IPCBoolean(true));
            }
        } else if (rVar != null) {
            rVar.a(new IPCBoolean(false));
        }
    }
}
