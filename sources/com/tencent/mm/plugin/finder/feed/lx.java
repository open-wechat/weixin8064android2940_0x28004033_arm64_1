package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class lx implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f101469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f101470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f101471f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f101472g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f101473h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f101474i;

    public lx(yx yxVar, int i16, int i17, int i18, int i19, String str) {
        this.f101469d = yxVar;
        this.f101470e = i16;
        this.f101471f = i17;
        this.f101472g = i18;
        this.f101473h = i19;
        this.f101474i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yx yxVar = this.f101469d;
        com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "notifyChanged,msgNotifyData", null);
        FinderHomeTabFragment finderHomeTabFragment = yxVar.f105315h;
        if (finderHomeTabFragment != null) {
            int i16 = this.f101470e;
            sf2.r rVar = yxVar.Z;
            rVar.f355549d = i16;
            rVar.f355551f = this.f101471f;
            rVar.f355552g = this.f101472g;
            rVar.f355550e = this.f101473h;
            String str = this.f101474i;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            rVar.f355553h = str;
            ((com.tencent.mm.plugin.finder.viewmodel.component.l1) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.l1.class)).D3();
        }
    }
}
