package jq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r4;
import wq4.r53;
import wq4.xf0;
import wq4.zv4;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f281939d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, di5.l lVar) {
        super(0);
        this.f281939d = str;
    }

    @Override // di5.a
    public Object invoke() {
        zv4 zv4Var;
        int i16;
        uu4.t tVarD = r4.f().d();
        String str = this.f281939d;
        uu4.s sVarX0 = tVarD.x0(str);
        r53 r53Var = new r53();
        if ((sVarX0 != null ? sVarX0.field_content : null) != null) {
            try {
                r53Var.parseFrom(sVarX0.field_content);
            } catch (Exception e16) {
                m2.n("MicroMsg.EmojiPackSyncManager", e16, "", new Object[0]);
            }
        }
        xf0 xf0Var = r53Var.f408766d;
        k kVar = k.f281942d;
        if (xf0Var == null || (zv4Var = xf0Var.E) == null || (i16 = zv4Var.f416409d) == 0) {
            m2.j("MicroMsg.EmojiPackSyncManager", "checkPack: getEmojiDetail", null);
            new bq.e(str).j().K(new i(str, kVar));
        } else {
            kVar.invoke(Integer.valueOf(i16));
        }
        return oh5.f0.f319900a;
    }
}
