package pl3;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes10.dex */
public final class d3 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public MvvmList f328179d;

    /* renamed from: e, reason: collision with root package name */
    public final b3 f328180e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328180e = new b3(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        MvvmList mvvmList;
        super.onActivityResult(i16, i17, intent);
        if (i16 != 1 || (mvvmList = this.f328179d) == null) {
            return;
        }
        MvvmList.q(mvvmList, null, 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new c3(this));
    }
}
