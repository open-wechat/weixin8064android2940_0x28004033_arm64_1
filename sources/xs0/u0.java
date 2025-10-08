package xs0;

import com.tencent.mm.mj_template.album_template.widget.MusicV2State;

/* loaded from: classes6.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f427478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicV2State f427479e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(b2 b2Var, MusicV2State musicV2State) {
        super(2);
        this.f427478d = b2Var;
        this.f427479e = musicV2State;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        di5.l visibleCallback = (di5.l) obj2;
        kotlin.jvm.internal.o.g(visibleCallback, "visibleCallback");
        kotlinx.coroutines.l.d(this.f427478d.getMainScope(), null, null, new t0(zBooleanValue, this.f427478d, this.f427479e, visibleCallback, null), 3, null);
        return oh5.f0.f319900a;
    }
}
