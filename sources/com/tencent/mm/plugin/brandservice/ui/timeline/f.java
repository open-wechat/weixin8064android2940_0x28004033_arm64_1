package com.tencent.mm.plugin.brandservice.ui.timeline;

import java.util.LinkedList;
import wq4.v86;

/* loaded from: classes8.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(BizTestUI bizTestUI) {
        super(0);
        this.f88707d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList;
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        zVar.b();
        v86 v86VarA = nk1.a.a();
        if (v86VarA != null && (linkedList = v86VarA.f412341d) != null) {
            zVar.q(linkedList);
        }
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Success!", 1).show();
        int i16 = BizTestUI.i;
        this.f88707d.N6();
        return oh5.f0.f319900a;
    }
}
