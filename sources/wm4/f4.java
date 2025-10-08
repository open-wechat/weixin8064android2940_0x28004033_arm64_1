package wm4;

import com.tencent.mm.xeffect.WeEffectRender;

/* loaded from: classes13.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f393760d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(k4 k4Var) {
        super(1);
        this.f393760d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Long.valueOf(WeEffectRender.nCreateFilterWithConfig(this.f393760d.f393821f, it));
    }
}
