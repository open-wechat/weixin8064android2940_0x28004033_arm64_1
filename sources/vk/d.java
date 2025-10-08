package vk;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import ho4.j0;
import ho4.k0;

/* loaded from: classes13.dex */
public class d implements wk.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f383653a;

    public d(j jVar) {
        this.f383653a = jVar;
    }

    @Override // wk.f
    public void a() {
        j jVar = this.f383653a;
        ik.a aVar = jVar.f383672m;
        aVar.u();
        if (aVar.f270552o) {
            j0 j0Var = aVar.f270549l;
            if (j0Var != null) {
                ((k0) n0.c(k0.class)).nh(j0Var);
            }
            aVar.f270549l = null;
            aVar.f270552o = false;
        }
        Boolean boolValueOf = Boolean.valueOf(jVar.f383668i);
        jVar.getClass();
        m2.j("MicroMsg.SceneVoicePlayer", "setError abandon focus, needFocusOnPlay: %s, hasAudioFocus: %s", boolValueOf, Boolean.FALSE);
        if (jVar.f383674o != null) {
            x3.h(new c(this));
        }
    }
}
