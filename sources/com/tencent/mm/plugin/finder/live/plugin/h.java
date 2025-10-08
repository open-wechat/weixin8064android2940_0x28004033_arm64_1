package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f106797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f106798e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f106799f;

    public h(String str, boolean z16, i iVar) {
        this.f106797d = str;
        this.f106798e = z16;
        this.f106799f = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("notify2ChangeCommentHeight", "[notify2CHangeCommentHeight] tag = " + this.f106797d + ", post null", null);
        boolean z16 = this.f106798e;
        i iVar = this.f106799f;
        if (z16) {
            ((zd2.t4) iVar.P0(zd2.t4.class)).A.setValue(null);
        } else {
            ((zd2.t4) iVar.P0(zd2.t4.class)).A.postValue(null);
        }
    }
}
