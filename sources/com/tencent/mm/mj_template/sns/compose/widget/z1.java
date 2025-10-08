package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s2 f66240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(s2 s2Var) {
        super(2);
        this.f66240d = s2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        androidx.lifecycle.y lifecycleOwner = (androidx.lifecycle.y) obj;
        androidx.lifecycle.m event = (androidx.lifecycle.m) obj2;
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(event, "event");
        androidx.lifecycle.m mVar = androidx.lifecycle.m.ON_PAUSE;
        s2 s2Var = this.f66240d;
        if (event == mVar) {
            s2Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicSearchPanel", "pausePlay: ", null);
            rs0.h hVar = s2Var.f66127r;
            if (hVar != null) {
                hVar.a();
            }
        } else if (event == androidx.lifecycle.m.ON_RESUME) {
            s2Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicSearchPanel", "startPlay: ", null);
            rs0.h hVar2 = s2Var.f66127r;
            if (hVar2 != null) {
                hVar2.b();
            }
        }
        return oh5.f0.f319900a;
    }
}
