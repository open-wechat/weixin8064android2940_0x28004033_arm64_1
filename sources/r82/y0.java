package r82;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343340d;

    public y0(o2 o2Var) {
        this.f343340d = o2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        List list = (List) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "dispatchSongListState: " + list, null);
        if (list != null) {
            this.f343340d.j4(list, true);
        }
        return oh5.f0.f319900a;
    }
}
