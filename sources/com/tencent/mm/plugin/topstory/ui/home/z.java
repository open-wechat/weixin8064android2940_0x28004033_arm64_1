package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import pp2.ka;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public class z implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165138d;

    public z(j jVar) {
        this.f165138d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra raVar;
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "invoke() called with: result = [" + aVar + "]", null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (aVar != null && (raVar = aVar.f99559c) != null && raVar.l1()) {
            BaseMvvmActivity activity = this.f165138d.f165004d;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((d1) d05.z.f207384a.a(activity).a(d1.class)).getClass();
            xe2.f fVar = (xe2.f) ((ka) bv4.n0.c(ka.class));
            fVar.getClass();
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.i0 i0Var = fVar.f422872f;
            if (i0Var != null) {
                StringBuilder sb6 = new StringBuilder("notify reddot tipId=");
                sb6.append(raVar.field_tipsId);
                sb6.append(" type=");
                lk2 lk2Var = raVar.field_ctrInfo;
                sb6.append(lk2Var != null ? Integer.valueOf(lk2Var.f404135e) : null);
                sb6.append(" isShow=");
                sb6.append(aVar.f99557a);
                sb6.append(" path=");
                kr2 kr2Var = aVar.f99558b;
                sb6.append(kr2Var != null ? kr2Var.f403377i : null);
                sb6.append(" showType=");
                sb6.append(kr2Var != null ? Integer.valueOf(kr2Var.f403372d) : null);
                sb6.append(" title=");
                sb6.append(kr2Var != null ? kr2Var.f403374f : null);
                sb6.append(" path:");
                sb6.append(aVar.f99561e);
                sb6.append(" count:");
                sb6.append(kr2Var != null ? Integer.valueOf(kr2Var.f403373e) : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.MegaVideo.TopStoryMegaVideoUICProxy", sb6.toString(), null);
                com.tencent.mm.plugin.finder.megavideo.topstory.flow.j jVar = i0Var.f114014h;
                if (jVar != null) {
                    jVar.c(aVar);
                }
            }
        }
        return f0Var;
    }
}
