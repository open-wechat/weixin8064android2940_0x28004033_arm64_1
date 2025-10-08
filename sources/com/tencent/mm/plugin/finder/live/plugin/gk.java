package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class gk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ si f106766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rk f106767e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f106768f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f106769g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk(si siVar, rk rkVar, String str, String str2) {
        super(0);
        this.f106766d = siVar;
        this.f106767e = rkVar;
        this.f106768f = str;
        this.f106769g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        rk rkVar = this.f106767e;
        si siVar = this.f106766d;
        if (siVar != null) {
            if (com.tencent.mm.sdk.platformtools.x8.D0(siVar.f108280a, ((zd2.v0) rkVar.P0(zd2.v0.class)).f444185n)) {
                b32.s1 s1VarV1 = rkVar.v1();
                String strG0 = s1VarV1 != null ? s1VarV1.G0() : null;
                b32.s1 s1VarV12 = rkVar.v1();
                rk.t1(rkVar, new si("", strG0, s1VarV12 != null ? s1VarV12.getAvatarUrl() : null));
            } else {
                rk.t1(rkVar, siVar);
            }
        }
        rkVar.getClass();
        StringBuilder sb6 = new StringBuilder("refreshSingSongName: songName = ");
        String str = this.f106768f;
        sb6.append(str);
        String string = sb6.toString();
        String str2 = rkVar.f108129r;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        rkVar.R = str;
        String str3 = this.f106769g;
        rkVar.S = str3;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "showGiftListContent: " + str3, null);
        rkVar.K0(0);
        rkVar.f108141x.setVisibility(8);
        View view = rkVar.f108147z;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin$showGiftListContent$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin$showGiftListContent$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rkVar.f108139w.f();
        rk.s1(rkVar);
        ux1.o.f376775r = true;
        return oh5.f0.f319900a;
    }
}
