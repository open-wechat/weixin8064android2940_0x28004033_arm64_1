package sr2;

import androidx.lifecycle.k0;
import com.tencent.pigeon.flutter_voip.FLRoomInfo;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;

/* loaded from: classes12.dex */
public final class z implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final z f358376d = new z();

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        oh5.l lVar = (oh5.l) obj;
        if (lVar != null) {
            FLRoomInfo fLRoomInfo = new FLRoomInfo(((Number) lVar.f319907d).intValue(), ((Number) lVar.f319908e).longValue());
            VoIPFlutterApi voIPFlutterApi = b0.f358302e;
            if (voIPFlutterApi != null) {
                voIPFlutterApi.onRoomReady(fLRoomInfo, y.f358375d);
            }
        }
    }
}
