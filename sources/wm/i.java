package wm;

import com.tencent.mm.chatting.BasePrivateMsgConvListFragment;
import java.util.List;
import s65.o3;
import s65.q3;

/* loaded from: classes9.dex */
public final class i extends o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePrivateMsgConvListFragment f393489a;

    public i(BasePrivateMsgConvListFragment basePrivateMsgConvListFragment) {
        this.f393489a = basePrivateMsgConvListFragment;
    }

    @Override // s65.o3
    public void b(int i16) {
        BasePrivateMsgConvListFragment basePrivateMsgConvListFragment = this.f393489a;
        List listA = basePrivateMsgConvListFragment.e0().a(basePrivateMsgConvListFragment.b0().getItemCount());
        q3 q3Var = new q3(1);
        q3Var.f352594g = false;
        q3Var.f352593f = true ^ listA.isEmpty();
        q3Var.f352595h = listA.size();
        basePrivateMsgConvListFragment.b0().w(false, listA);
        basePrivateMsgConvListFragment.c0().onPreFinishLoadMoreSmooth(q3Var);
        basePrivateMsgConvListFragment.X();
    }
}
