package jq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.r4;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.r53;
import wq4.xf0;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class o {

    /* renamed from: e, reason: collision with root package name */
    public static o f281970e;

    /* renamed from: a, reason: collision with root package name */
    public final pj0.o f281971a;

    /* renamed from: b, reason: collision with root package name */
    public int f281972b;

    /* renamed from: c, reason: collision with root package name */
    public int f281973c;

    /* renamed from: d, reason: collision with root package name */
    public final m f281974d;

    public o() {
        pj0.o oVar = new pj0.o(new qj0.g(new qj0.b(Integer.MAX_VALUE, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "EmojiDesigner"));
        this.f281971a = oVar;
        m mVar = new m(this);
        this.f281974d = mVar;
        oVar.g(mVar);
    }

    public final void a() {
        zv4 zv4Var;
        ArrayList arrayListD = bq.t.g().d();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListD.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EmojiGroupInfo emojiGroupInfo = (EmojiGroupInfo) it.next();
            uu4.s sVarX0 = r4.f().d().x0(emojiGroupInfo.field_productID);
            r53 r53Var = new r53();
            if ((sVarX0 != null ? sVarX0.field_content : null) != null) {
                try {
                    r53Var.parseFrom(sVarX0.field_content);
                } catch (Exception e16) {
                    m2.n("MicroMsg.EmojiPackSyncManager", e16, "", new Object[0]);
                }
            }
            xf0 xf0Var = r53Var.f408766d;
            if (xf0Var == null || (zv4Var = xf0Var.E) == null) {
                m2.j("MicroMsg.EmojiPackSyncManager", "start: GetEmotionDetail " + emojiGroupInfo.field_productID, null);
                if (kotlin.jvm.internal.o.b(emojiGroupInfo.field_productID, "17")) {
                    continue;
                } else {
                    String str = emojiGroupInfo.field_productID;
                    kotlin.jvm.internal.o.f(str, "getProductID(...)");
                    new bq.e(str).j().K(new n(emojiGroupInfo));
                }
            } else {
                int i16 = zv4Var.f416409d;
                if (!arrayList.contains(Integer.valueOf(i16))) {
                    arrayList.add(Integer.valueOf(i16));
                }
            }
            if (arrayList.size() >= 50) {
                m2.j("MicroMsg.EmojiPackSyncManager", "start: too many groups " + arrayListD.size(), null);
                break;
            }
        }
        this.f281972b = arrayList.size();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Number) it5.next()).intValue();
            m2.j("MicroMsg.EmojiPackSyncManager", "checkStart: add task " + iIntValue, null);
            this.f281971a.a(new f(iIntValue));
        }
    }
}
