package sx;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import gf5.y4;
import java.util.Arrays;
import ki5.v;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.u;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: b */
    public static final /* synthetic */ v[] f359437b = {i0.d(new u(a.class, "orderEntranceInfo", "getOrderEntranceInfo()Lcom/tencent/wechat/aff/proto/EcsCardHolderEntranceInfo;", 0))};

    /* renamed from: a */
    public static final a f359436a = new a();

    /* renamed from: c */
    public static final bz.c f359438c = new bz.c(new y4(), "key_ecs_card_holder_entrance_info");

    public final void a(int i16, long j16) {
        m2.j("MicroMsg.EcsConfigRepository", "setInitCmdNextRequestTime initCmd:" + i16 + ", nextRequestTime:" + j16, null);
        oh5.g gVar = bz.k.f18676a;
        Object value = ((oh5.n) bz.k.f18676a).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        String str = String.format("key_ecs_init_cmd_next_request_time_%s", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        ((r4) value).y(str, j16);
    }
}
