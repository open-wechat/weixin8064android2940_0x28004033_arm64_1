package d35;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class v4 extends ob3.a {

    /* renamed from: d */
    public final oh5.g f207988d;

    /* renamed from: e */
    public final oh5.g f207989e;

    /* renamed from: f */
    public final oh5.g f207990f;

    /* renamed from: g */
    public final oh5.g f207991g;

    /* renamed from: h */
    public final LinkedList f207992h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207988d = oh5.h.a(new u4(this));
        this.f207989e = oh5.h.a(new t4(activity));
        this.f207990f = oh5.h.a(new p4(activity));
        this.f207991g = oh5.h.a(new q4(activity));
        this.f207992h = new LinkedList();
    }

    public final hl.i1 I3() {
        return (hl.i1) ((oh5.n) this.f207988d).getValue();
    }

    public final void J3(x25.l0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        oh5.g gVar = this.f207991g;
        int size = ((List) ((oh5.n) gVar).getValue()).size();
        LinkedList list = state.f419610o;
        if (size <= 0 || list.size() != ((List) ((oh5.n) gVar).getValue()).size()) {
            I3().i().setChecked(false);
        } else {
            I3().i().setChecked(true);
        }
        kotlin.jvm.internal.o.g(list, "list");
        LinkedList linkedList = this.f207992h;
        linkedList.clear();
        linkedList.addAll(list);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        StringBuilder sb6 = new StringBuilder("onClickDialogSpaceOnHalfScreenMode !! ");
        LinkedList linkedList = this.f207992h;
        sb6.append(linkedList);
        com.tencent.mm.sdk.platformtools.m2.j("SelectCustomContactUIC", sb6.toString(), null);
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_User", x8.c1(linkedList, ","));
        getActivity().setResult(-1, intent);
        getActivity().finish();
        return super.onClickDialogSpaceOnHalfScreenMode();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        List list = (List) ((oh5.n) this.f207991g).getValue();
        kotlin.jvm.internal.o.f(list, "<get-memberList>(...)");
        LinkedList linkedList = this.f207992h;
        linkedList.clear();
        linkedList.addAll(list);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new s4(this));
    }
}
