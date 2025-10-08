package u52;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import v52.f1;
import wq4.jp1;
import wq4.zg0;
import wq4.zx3;
import zb5.e0;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f370096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o oVar) {
        super(0);
        this.f370096d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        String description;
        o oVar = this.f370096d;
        a aVar = oVar.f370118b;
        Context context = aVar.f370058d;
        FinderItem finderItem = oVar.f370120d;
        FinderObject finderObject = finderItem != null ? finderItem.getFinderObject() : null;
        String str = oVar.f370119c;
        if (finderObject == null) {
            m2.e(str, "try enter live when finder object is null", null);
        } else {
            long id6 = finderObject.getId();
            String objectNonceId = finderObject.getObjectNonceId();
            jp1 liveInfo = finderObject.getLiveInfo();
            long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
            m2.j(str, "enter live with feedId:" + ah0.v.t(id6) + ", nonceId:" + objectNonceId + ", contextId:" + context, null);
            Intent intent = new Intent();
            intent.putExtra("key_enter_live_param_visitor_enter_scene", 1);
            intent.putExtra("LAUNCH_WITH_ANIM", true);
            zx3 zx3Var = new zx3();
            zx3Var.set(0, Long.valueOf(id6));
            zx3Var.set(1, Long.valueOf(j16));
            zx3Var.set(2, objectNonceId);
            zx3Var.set(3, aVar.f370060f);
            zx3Var.set(4, finderObject.getSessionBuffer());
            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
            if (objectDesc == null || (description = objectDesc.getDescription()) == null) {
                description = "";
            }
            zx3Var.set(5, description);
            zx3Var.set(6, null);
            zg0 zg0Var = new zg0();
            zg0Var.set(0, "");
            zg0Var.set(1, "");
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, 1);
            e0 e0Var = (e0) n0.c(e0.class);
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            ((f1) e0Var).sa(context2, intent, zx3Var, true, zg0Var, null);
        }
        return f0.f319900a;
    }
}
