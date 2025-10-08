package v32;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f378002d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar) {
        super(0);
        this.f378002d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f378002d;
        try {
            iVar.N3(true);
            iVar.M3();
        } catch (Exception e16) {
            m2.e("FinderLiveSlideEnterLiveTipController", "hideTip fail " + e16, null);
        }
        return f0.f319900a;
    }
}
