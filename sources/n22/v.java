package n22;

import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.pigeon.finder.POIFlutterAPI;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f308328d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(WeakReference weakReference) {
        super(0);
        this.f308328d = weakReference;
    }

    @Override // di5.a
    public Object invoke() {
        l0 l0Var;
        POIFlutterAPI pOIFlutterAPI;
        FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) this.f308328d.get();
        if (finderFlutterPOIActivity != null) {
            int i16 = FinderFlutterPOIActivity.f96068v1;
            byte[] bArrC7 = finderFlutterPOIActivity.c7();
            if (bArrC7 != null && (l0Var = finderFlutterPOIActivity.f96077s) != null && (pOIFlutterAPI = l0Var.f308304f) != null) {
                pOIFlutterAPI.reloadHeadWithInfo(bArrC7, o0.a("reloadHeadWithInfo"));
            }
        }
        return oh5.f0.f319900a;
    }
}
