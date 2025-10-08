package s62;

import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlinx.coroutines.flow.p2;
import md2.k4;
import qb2.nc;
import wq4.cp1;
import wq4.dp1;
import wq4.qx1;
import wq4.xa1;
import wq4.ya1;
import zd2.e5;
import zd2.p6;

/* loaded from: classes.dex */
public final class i0 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f352202c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352202c = new LinkedList();
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        LinkedList<dp1> list;
        y62.g gVar;
        androidx.lifecycle.j0 j0Var;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        ya1 ya1Var = new ya1();
        xa1 xa1Var = (xa1) ph5.n0.X(msgList);
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG != null) {
                    try {
                        ya1Var.parseFrom(bArrG);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
            }
        }
        m2.j("LiveGuideInfoAppMsgInterceptor", "pb = " + ah0.b0.g(ya1Var), null);
        cp1 cp1Var = (cp1) ya1Var.getCustom(0);
        if (cp1Var == null || (list = cp1Var.getList(0)) == null) {
            return;
        }
        for (dp1 dp1Var : list) {
            String string = dp1Var.getString(0);
            if (string == null) {
                string = "";
            }
            LinkedList linkedList = this.f352202c;
            if (linkedList.contains(string)) {
                m2.j("LiveGuideInfoAppMsgInterceptor", "msgId:" + string + " already received", null);
            } else {
                linkedList.add(string);
                m2.j("LiveGuideInfoAppMsgInterceptor", "receive guidetype: " + dp1Var.getInteger(1) + " text: " + dp1Var.getString(2), null);
                int integer = dp1Var.getInteger(1);
                tb2.e eVar = this.f342852a;
                if (integer == 2) {
                    ((p2) ((zd2.x) eVar.a(zd2.x.class)).f444305f).e(dp1Var);
                } else if (integer == 3) {
                    byte[] byteArray = dp1Var.toByteArray();
                    LiveMutableData liveMutableData = ((e5) eVar.a(e5.class)).f443750f;
                    qx1 qx1Var = new qx1();
                    qx1Var.set(0, Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR));
                    qx1Var.set(2, new com.tencent.mm.protobuf.g(byteArray));
                    liveMutableData.postValue(qx1Var.toByteArray());
                } else if (integer != 6) {
                    if (integer == 7) {
                        ((p6) eVar.a(p6.class)).f444002f.postValue(dp1Var);
                    } else if (integer == 8) {
                        ((p2) ((ae2.j) eVar.a(ae2.j.class)).f2643f).e(dp1Var);
                    }
                } else if (k4.f304092a.A1()) {
                    nc ncVar = nc.f334681a;
                    LiveRoomControllerStore liveRoomControllerStore = nc.F;
                    if (liveRoomControllerStore != null && (gVar = (y62.g) liveRoomControllerStore.controller(y62.g.class)) != null && (j0Var = gVar.f430690p) != null) {
                        j0Var.postValue(dp1Var);
                    }
                } else {
                    m2.e("LiveGuideInfoAppMsgInterceptor", "dealWithMsgList: error, cannot bubble create live notice when not in anchor mode, isAssistant=" + ((zd2.v0) eVar.a(zd2.v0.class)).Q, null);
                }
            }
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20107};
    }
}
