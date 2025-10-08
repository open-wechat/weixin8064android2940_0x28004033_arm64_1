package oh0;

import com.tencent.mm.live.ap.karaoke.LiveDAFX;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f319499a = oh5.h.a(c.f319498d);

    /* renamed from: b, reason: collision with root package name */
    public Long f319500b;

    public final boolean a(a type) {
        o.g(type, "type");
        Long l16 = this.f319500b;
        if (l16 == null) {
            m2.e("MMSingReverb", "setReverb type: " + type, null);
            return false;
        }
        int iSetType = ((LiveDAFX) ((n) this.f319499a).getValue()).SetType(l16.longValue(), type.ordinal(), new float[0], 0);
        m2.j("MMSingReverb", "setReverb res: " + iSetType + " type: " + type, null);
        return iSetType == 0;
    }
}
