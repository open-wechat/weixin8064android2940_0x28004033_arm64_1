package n22;

import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.pigeon.finder.POIFlutterAPI;
import java.lang.ref.WeakReference;
import wq4.kr4;

/* loaded from: classes2.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f308327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(WeakReference weakReference) {
        super(1);
        this.f308327d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 l0Var;
        POIFlutterAPI pOIFlutterAPI;
        kr4 basicInfo = (kr4) obj;
        kotlin.jvm.internal.o.g(basicInfo, "basicInfo");
        WeakReference weakReference = this.f308327d;
        FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) weakReference.get();
        if (finderFlutterPOIActivity != null) {
            finderFlutterPOIActivity.f96083v = basicInfo;
        }
        FinderFlutterPOIActivity finderFlutterPOIActivity2 = (FinderFlutterPOIActivity) weakReference.get();
        if (finderFlutterPOIActivity2 != null) {
            int i16 = FinderFlutterPOIActivity.f96068v1;
            byte[] bArrC7 = finderFlutterPOIActivity2.c7();
            if (bArrC7 != null && (l0Var = finderFlutterPOIActivity2.f96077s) != null && (pOIFlutterAPI = l0Var.f308304f) != null) {
                pOIFlutterAPI.reloadHeadWithInfo(bArrC7, o0.a("reloadHeadWithInfo"));
            }
        }
        return oh5.f0.f319900a;
    }
}
