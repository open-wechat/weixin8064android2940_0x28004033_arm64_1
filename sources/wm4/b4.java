package wm4;

import com.tencent.mm.xeffect.WeEffectRender;

/* loaded from: classes13.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f393709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(k4 k4Var) {
        super(2);
        this.f393709d = k4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        WeEffectRender.nSetMakeUpAlpha(this.f393709d.f393821f, ((Number) obj).longValue(), ((Number) obj2).floatValue());
        return oh5.f0.f319900a;
    }
}
