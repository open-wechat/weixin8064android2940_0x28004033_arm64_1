package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f176073d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(LinkedList linkedList) {
        super(1);
        this.f176073d = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        if (d3.S3(username)) {
            z16 = true;
        } else {
            m2.j("GameLife.PluginGameLife", "check username failed", null);
            z16 = false;
        }
        if (z16) {
            this.f176073d.add(username);
        }
        return oh5.f0.f319900a;
    }
}
