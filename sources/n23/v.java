package n23;

import com.tencent.mm.plugin.magicbrush.core.MagicBrushServiceContextBase;
import oh5.f0;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicBrushServiceContextBase f308377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(MagicBrushServiceContextBase magicBrushServiceContextBase) {
        super(2);
        this.f308377d = magicBrushServiceContextBase;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String eventName = (String) obj;
        String data = (String) obj2;
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(data, "data");
        int i16 = MagicBrushServiceContextBase.f139172f;
        this.f308377d.a().h(eventName, data);
        return f0.f319900a;
    }
}
