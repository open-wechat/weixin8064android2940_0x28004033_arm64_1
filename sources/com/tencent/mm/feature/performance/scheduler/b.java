package com.tencent.mm.feature.performance.scheduler;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f63730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(z zVar) {
        super(0);
        this.f63730d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        z zVar = this.f63730d;
        LinkedList<n> linkedList = zVar.f63782b;
        if ((linkedList instanceof Collection) && linkedList.isEmpty()) {
            z16 = true;
        } else {
            for (n nVar : linkedList) {
                boolean zG0 = nVar.G0();
                m2.j("MicroMsg.BgScheduler", "check " + zVar.f63781a + ": " + nVar.getClass() + ' ' + zG0 + ' ', null);
                if (!zG0) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
