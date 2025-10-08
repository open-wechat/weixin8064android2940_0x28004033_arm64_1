package us0;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.tools.i3;

/* loaded from: classes3.dex */
public final class h implements i3 {

    /* renamed from: a */
    public final /* synthetic */ k f375291a;

    /* renamed from: b */
    public final /* synthetic */ boolean f375292b;

    public h(k kVar, boolean z16) {
        this.f375291a = kVar;
        this.f375292b = z16;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        new q3().post(new g(this.f375291a, this.f375292b));
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
    }
}
