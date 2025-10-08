package com.tencent.mm.plugin.finder.profile.uic;

import android.view.ViewGroup;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lj extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f117103d;

    /* renamed from: e */
    public Object f117104e;

    /* renamed from: f */
    public int f117105f;

    /* renamed from: g */
    public final /* synthetic */ FinderProfileTingMusicFlutterUIC f117106g;

    /* renamed from: h */
    public final /* synthetic */ ViewGroup f117107h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(FinderProfileTingMusicFlutterUIC finderProfileTingMusicFlutterUIC, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.f117106g = finderProfileTingMusicFlutterUIC;
        this.f117107h = viewGroup;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lj(this.f117106g, this.f117107h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((lj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0215  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.lj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
