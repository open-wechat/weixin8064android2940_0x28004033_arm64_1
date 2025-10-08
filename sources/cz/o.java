package cz;

import java.util.List;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f206966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f206967e;

    public o(s sVar, List list) {
        this.f206966d = sVar;
        this.f206967e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f206966d.c(j.f206951f, this.f206967e);
    }
}
