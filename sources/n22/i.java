package n22;

import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f308286d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(WeakReference weakReference) {
        super(0);
        this.f308286d = weakReference;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) this.f308286d.get();
        if (finderFlutterPOIActivity != null) {
            finderFlutterPOIActivity.T = true;
        }
        return oh5.f0.f319900a;
    }
}
