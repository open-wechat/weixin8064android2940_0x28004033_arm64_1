package com.tencent.mm.plugin.backup.roambackup;

import java.util.List;

/* loaded from: classes7.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f87153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(List list) {
        super(1);
        this.f87153d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jh1.j0 it = (jh1.j0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.b()) {
            this.f87153d.add((jh1.f0) it);
        }
        return Boolean.valueOf((it instanceof jh1.f0) && it.d().f319907d != com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_INITED);
    }
}
