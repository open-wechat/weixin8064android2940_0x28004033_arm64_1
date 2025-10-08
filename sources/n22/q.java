package n22;

import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFlutterPOIActivity f308321d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FinderFlutterPOIActivity finderFlutterPOIActivity) {
        super(3);
        this.f308321d = finderFlutterPOIActivity;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).booleanValue();
        ((Number) obj3).floatValue();
        kotlin.jvm.internal.o.g((bo2.q) obj, "<anonymous parameter 0>");
        FinderFlutterPOIActivity finderFlutterPOIActivity = this.f308321d;
        l0 l0Var = finderFlutterPOIActivity.f96077s;
        boolean z16 = true;
        if (!(l0Var != null && l0Var.f308306h) && !finderFlutterPOIActivity.H) {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
