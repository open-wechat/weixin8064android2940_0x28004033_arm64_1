package u52;

import java.util.HashMap;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o f370110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar) {
        super(1);
        this.f370110d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        HashMap map = new HashMap();
        map.put("isAudioMode", Boolean.valueOf(zBooleanValue));
        this.f370110d.e("audioModeChange", map);
        return f0.f319900a;
    }
}
