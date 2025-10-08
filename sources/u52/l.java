package u52;

import java.util.HashMap;
import oh5.f0;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f370112d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar) {
        super(2);
        this.f370112d = oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        HashMap map = new HashMap();
        map.put("width", Integer.valueOf(iIntValue));
        map.put("height", Integer.valueOf(iIntValue2));
        HashMap map2 = new HashMap();
        map2.put("size", map);
        this.f370112d.e("playChangeSize", map2);
        return f0.f319900a;
    }
}
