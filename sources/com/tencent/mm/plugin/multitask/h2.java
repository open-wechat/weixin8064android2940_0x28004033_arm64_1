package com.tencent.mm.plugin.multitask;

import com.tencent.mm.ipcinvoker.type.IPCFloat;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes9.dex */
public final class h2 implements m0 {

    /* renamed from: d, reason: collision with root package name */
    public static final t1 f141629d = new t1(null);

    /* renamed from: e, reason: collision with root package name */
    public static volatile h2 f141630e;

    @Override // com.tencent.mm.plugin.multitask.m0
    public void a() {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, y1.class, null);
    }

    @Override // com.tencent.mm.plugin.multitask.m0
    public float c() {
        return ((IPCFloat) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, a2.class)).f64403d;
    }

    @Override // com.tencent.mm.plugin.multitask.m0
    public void e(int i16) {
        com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCInteger(i16), b2.class);
    }

    @Override // b93.f
    public void g(boolean z16, boolean z17) {
    }

    @Override // c93.c
    public void h(MultiTaskInfo multiTaskInfo, k75.a aVar) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, multiTaskInfo, c2.class, f2.f141624d);
    }

    @Override // com.tencent.mm.plugin.multitask.m0
    public void i(Boolean bool, Boolean bool2) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new PluginMultiTaskUIServiceProxy$IPCAnimationConfig(bool != null ? bool.booleanValue() : false, bool2 != null ? bool2.booleanValue() : false), d2.class, g2.f141627d);
    }

    @Override // com.tencent.mm.plugin.multitask.m0
    public void j(Boolean bool, Boolean bool2) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new PluginMultiTaskUIServiceProxy$IPCAnimationConfig(bool != null ? bool.booleanValue() : false, bool2 != null ? bool2.booleanValue() : false), v1.class, e2.f141622d);
    }
}
