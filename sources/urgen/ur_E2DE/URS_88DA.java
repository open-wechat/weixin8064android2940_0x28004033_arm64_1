package urgen.ur_E2DE;

import bv4.n0;
import com.tencent.unit_rc.BaseObjectDef;
import dy.b;
import et1.l0;
import hy.c;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import np.l;
import ny.a;
import ph5.b1;
import ph5.c0;
import ph5.d0;
import qy.e;
import qy.f;
import qy.g;
import qy.h;
import qy.i;
import sy.d;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007\u00a8\u0006\u0006"}, d2 = {"Lurgen/ur_E2DE/URS_88DA;", "", "()V", "UR_001E", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_AB8A", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class URS_88DA {
    public static final URS_88DA INSTANCE = new URS_88DA();

    private URS_88DA() {
    }

    public static final BaseObjectDef UR_001E() {
        ((c) ((l) n0.c(l.class))).getClass();
        List<a> listI = c0.i(new py.a("weixin://ecs/common/profile"), new e("weixin://ecs/gift/chattingEntranceShowSheet"), new h("weixin://ecs/gift/giveGift"), new f("weixin://ecs/gift/detail"), new b("weixin://ecs/gift/sendThanks"), new g("weixin://ecs/gift/mpactivity"), new my.a("weixin://ecs/gift/finderLotteryCompleteRecord"), new my.b("weixin://ecs/gift/givePreviewCover"), new my.c("weixin://ecs/gift/givePreviewCoverV2"), new ry.a("weixin://ecs/live/openLiveRoom"), new py.b("weixin://ecs/gift/finderJump"), new oy.a("weixin://ecs/brs/openArticle"), new i("weixin://ecs/gift/mpActivityGiftPack"));
        int iC = b1.c(d0.q(listI, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (a aVar : listI) {
            linkedHashMap.put(aVar.f284618a, aVar.f284619b);
        }
        return l0.f223823f.a(linkedHashMap);
    }

    public static final BaseObjectDef UR_AB8A() {
        ((c) ((l) n0.c(l.class))).getClass();
        List<jy.b> listI = c0.i(new d("wxa"), new ky.a("h5"), new ly.b("liteapp"));
        int iC = b1.c(d0.q(listI, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (jy.b bVar : listI) {
            linkedHashMap.put(bVar.f284618a, bVar.f284619b);
        }
        return l0.f223823f.a(linkedHashMap);
    }
}
