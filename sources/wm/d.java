package wm;

import com.tencent.mm.chatting.BasePrivateMsgConvListFragment;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BasePrivateMsgConvListFragment f393484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BasePrivateMsgConvListFragment basePrivateMsgConvListFragment) {
        super(0);
        this.f393484d = basePrivateMsgConvListFragment;
    }

    @Override // di5.a
    public Object invoke() {
        BasePrivateMsgConvListFragment basePrivateMsgConvListFragment = this.f393484d;
        a aVarY = basePrivateMsgConvListFragment.Y();
        aVarY.f393482d = new c(basePrivateMsgConvListFragment);
        return aVarY;
    }
}
