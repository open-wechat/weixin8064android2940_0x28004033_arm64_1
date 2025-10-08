package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class rd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f108087d;

    public rd(vf vfVar) {
        this.f108087d = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f108087d.F.notifyDataSetChanged();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "e:" + e16.getMessage(), null);
        }
    }
}
