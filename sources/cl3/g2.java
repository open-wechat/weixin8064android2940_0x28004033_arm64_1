package cl3;

import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.repairer.ui.RepairerMagicBootsUI;

/* loaded from: classes.dex */
public final class g2 implements j23.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RepairerMagicBootsUI f24824a;

    public g2(RepairerMagicBootsUI repairerMagicBootsUI) {
        this.f24824a = repairerMagicBootsUI;
    }

    @Override // j23.g0
    public void K(String str) {
        com.tencent.mm.sdk.platformtools.x3.h(new e2(this.f24824a, str));
    }

    @Override // j23.g0
    public void L(WxaMagicPkgInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.x3.h(new f2(this.f24824a, info));
    }
}
