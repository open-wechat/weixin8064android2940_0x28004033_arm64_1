package com.tencent.mm.plugin.game.model;

import java.util.HashSet;

/* loaded from: classes6.dex */
public class l3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131926d;

    public l3(NotifyGameWebviewOperationListener notifyGameWebviewOperationListener, String str) {
        this.f131926d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        ((HashSet) NotifyGameWebviewOperationListener.f131755m).remove(this.f131926d);
    }
}
