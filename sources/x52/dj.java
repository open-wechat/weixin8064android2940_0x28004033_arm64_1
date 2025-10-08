package x52;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class dj extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final dj f420169d = new dj();

    public dj() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bundle bundle = new Bundle();
        zp2.v0 v0Var = zp2.v0.f446720a;
        bundle.putString("realname_verify_process_jump_activity", ((Class) ((oh5.n) zp2.v0.f446725f).getValue()).getClass().getName());
        bundle.putString("realname_verify_process_jump_plugin", "remittance");
        bundle.putInt("real_name_verify_mode", 0);
        bundle.putInt("entry_scene", 0);
        ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).fa((Activity) com.tencent.mm.app.x.INSTANCE.j().get(), bundle);
        return oh5.f0.f319900a;
    }
}
