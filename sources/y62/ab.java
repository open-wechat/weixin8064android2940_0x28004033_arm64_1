package y62;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import wq4.f14;
import wq4.v61;

/* loaded from: classes3.dex */
public final class ab extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f430217m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430217m = "LiveAutoOpenProductDetailController";
    }

    public final void N3(ViewGroup viewGroup) {
        Intent intent;
        byte[] byteArrayExtra;
        Intent intent2;
        FinderJumpInfo finderJumpInfo = null;
        if (!((zd2.v0) business(zd2.v0.class)).W4()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f430217m, "tryDoProductAction but live is not started", null);
            return;
        }
        MMActivity mMActivityA3 = A3();
        Integer numValueOf = (mMActivityA3 == null || (intent2 = mMActivityA3.getIntent()) == null) ? null : Integer.valueOf(intent2.getIntExtra("KEY_PARAMS_DO_ACTION", 0));
        if (numValueOf != null && numValueOf.intValue() == 19) {
            MMActivity mMActivityA32 = A3();
            if (mMActivityA32 != null && (intent = mMActivityA32.getIntent()) != null && (byteArrayExtra = intent.getByteArrayExtra("KEY_PARAMS_AUTO_OPEN_JUMP_INFO")) != null) {
                FinderJumpInfo finderJumpInfo2 = new FinderJumpInfo();
                try {
                    finderJumpInfo2.parseFrom(byteArrayExtra);
                    finderJumpInfo = finderJumpInfo2;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            if (finderJumpInfo == null) {
                return;
            }
            Context context = viewGroup.getContext();
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            kotlin.jvm.internal.o.d(context);
            f14 f14Var = new f14();
            f14Var.set(1, finderJumpInfo);
            dz0.pa.Mf((dz0.pa) mVarC, context, f14Var, null, null, 8, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        Object obj = this.f208501e;
        ViewGroup viewGroup = obj instanceof ViewGroup ? (ViewGroup) obj : null;
        if (viewGroup != null) {
            N3(viewGroup);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        N3(pluginLayout);
    }
}
