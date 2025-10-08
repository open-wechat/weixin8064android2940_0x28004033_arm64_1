package com.tencent.mm.plugin.textstatus.convert.topic;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.List;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f163399d;

    /* renamed from: e */
    public final /* synthetic */ MvvmList f163400e;

    /* renamed from: f */
    public final /* synthetic */ c64.c f163401f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f163402g;

    /* renamed from: h */
    public final /* synthetic */ List f163403h;

    public l(q qVar, MvvmList mvvmList, c64.c cVar, kotlin.jvm.internal.h0 h0Var, List list) {
        this.f163399d = qVar;
        this.f163400e = mvvmList;
        this.f163401f = cVar;
        this.f163402g = h0Var;
        this.f163403h = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f163399d.f163443w = false;
        MvvmList mvvmList = this.f163400e;
        if (mvvmList != null) {
            MvvmList.p(mvvmList, new d(this.f163401f, "arrow@name", ((d) ((List) this.f163402g.f292782d).get(r0.f163349e - 1)).f163362f - 1000, null, this.f163403h, 8, null), false, 2, null);
        }
    }
}
