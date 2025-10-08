package pl3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.LinkedList;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class r3 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.q2 f328299d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f328300e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328300e = new LinkedList();
    }

    public final void I3(ad5 repairerItem) {
        kotlin.jvm.internal.o.g(repairerItem, "repairerItem");
        LinkedList<ad5> subItemList = repairerItem.f394674i;
        kotlin.jvm.internal.o.f(subItemList, "subItemList");
        for (ad5 ad5Var : subItemList) {
            int i16 = ad5Var.f394671f;
            LinkedList linkedList = this.f328300e;
            if (i16 == 1) {
                linkedList.add(ad5Var);
                I3(ad5Var);
            } else {
                linkedList.add(ad5Var);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        LifecycleScope lifecycleScopeB3 = B3();
        if (lifecycleScopeB3 != null) {
            us4.i.d(lifecycleScopeB3, null, new n3(this, null), 1, null);
        }
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.l3(getActivity(), o3.f328273d);
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new q3(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.v(new ol3.a(new ad5()));
    }
}
