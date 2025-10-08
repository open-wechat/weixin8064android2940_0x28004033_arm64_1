package n23;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes8.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f308343d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar) {
        super(0);
        this.f308343d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f308343d;
        if (kVar.f308346e.isEmpty()) {
            m2.j("MagicBrushClientMgr", "No biz -> unbind service", null);
            k.d(kVar, false);
        }
        return f0.f319900a;
    }
}
