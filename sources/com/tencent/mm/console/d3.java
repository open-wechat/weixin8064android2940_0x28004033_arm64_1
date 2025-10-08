package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.autogen.events.ShellExecEvent;
import dl.lu;

/* loaded from: classes8.dex */
public class d3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        ShellExecEvent shellExecEvent = new ShellExecEvent();
        lu luVar = shellExecEvent.f52119g;
        luVar.f213543b = "wechat.shell.FINDER_SHELL";
        luVar.f213542a = intent;
        shellExecEvent.e();
    }
}
