package wm4;

import com.tencent.mm.xeffect.WeEffectRender;

/* loaded from: classes13.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f393804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(k4 k4Var) {
        super(1);
        this.f393804d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WeEffectRender.nRemoveResource(this.f393804d.f393821f, ((Number) obj).longValue());
        return oh5.f0.f319900a;
    }
}
