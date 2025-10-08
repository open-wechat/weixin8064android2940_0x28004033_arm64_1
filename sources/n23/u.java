package n23;

import com.tencent.mm.plugin.magicbrush.core.MagicBrushServiceContextBase;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class u extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MagicBrushServiceContextBase f308376a;

    public u(MagicBrushServiceContextBase magicBrushServiceContextBase) {
        this.f308376a = magicBrushServiceContextBase;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m2.j("MagicBrushServiceContext", "onEnterForeground", null);
        int i16 = MagicBrushServiceContextBase.f139172f;
        this.f308376a.a().e(true);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        m2.j("MagicBrushServiceContext", "onExitForeground", null);
        int i16 = MagicBrushServiceContextBase.f139172f;
        this.f308376a.a().e(false);
    }
}
