package n22;

import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFlutterPOIActivity f308290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderFlutterPOIActivity finderFlutterPOIActivity) {
        super(0);
        this.f308290d = finderFlutterPOIActivity;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFlutterPOIActivity finderFlutterPOIActivity = this.f308290d;
        WeakReference weakReference = finderFlutterPOIActivity.f96075r;
        FragmentActivity fragmentActivity = weakReference != null ? (FragmentActivity) weakReference.get() : null;
        if (fragmentActivity == null) {
            m2.e("MicroMsg.FinderFlutterPOIActivity", "onAddressEntranceTap: failed, parentActivity null", null);
        } else {
            kw5 kw5Var = finderFlutterPOIActivity.f96081u;
            if (kw5Var == null) {
                m2.e("MicroMsg.FinderFlutterPOIActivity", "onAddressEntranceTap: failed, location null", null);
            } else {
                q22.d dVar = q22.d.f332549a;
                kw5 kw5Var2 = finderFlutterPOIActivity.f96081u;
                kotlin.jvm.internal.o.d(kw5Var2);
                dVar.c(fragmentActivity, null, 11, kw5Var, true, kw5Var2.getInteger(8), false, true);
            }
        }
        return oh5.f0.f319900a;
    }
}
