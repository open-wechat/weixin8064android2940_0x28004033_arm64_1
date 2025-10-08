package pl3;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes10.dex */
public final class i3 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public MvvmList f328233d;

    /* renamed from: e, reason: collision with root package name */
    public o55.r f328234e;

    /* renamed from: f, reason: collision with root package name */
    public int f328235f;

    /* renamed from: g, reason: collision with root package name */
    public int f328236g;

    /* renamed from: h, reason: collision with root package name */
    public ll3.d f328237h;

    /* renamed from: i, reason: collision with root package name */
    public final g3 f328238i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328238i = new g3(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 || i16 == 2) {
            ll3.d dVar = this.f328237h;
            if (dVar == null) {
                MvvmList mvvmList = this.f328233d;
                if (mvvmList != null) {
                    MvvmList.q(mvvmList, null, 1, null);
                    return;
                }
                return;
            }
            ll3.d dVar2 = (ll3.d) dVar.F0();
            String strA = el3.b.f221989g.a(dVar.f298702f);
            kotlin.jvm.internal.o.g(strA, "<set-?>");
            dVar2.f298703g = strA;
            MvvmList mvvmList2 = this.f328233d;
            if (mvvmList2 != null) {
                MvvmList.z(mvvmList2, dVar2, false, 2, null);
            }
            this.f328237h = null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new h3(this));
    }
}
