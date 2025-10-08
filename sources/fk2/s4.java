package fk2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.BitSet;
import wq4.gh;
import wq4.mj;
import wq4.u06;
import wq4.xj6;
import wq4.yq4;

/* loaded from: classes2.dex */
public final class s4 {
    public s4(kotlin.jvm.internal.i iVar) {
    }

    public final u06 a(t4 record, boolean z16) {
        String objectNonceId;
        String str;
        kotlin.jvm.internal.o.g(record, "record");
        u06 u06Var = new u06();
        BitSet bitSet = new BitSet(64);
        u06Var.set(0, Long.valueOf(record.f230643a));
        String str2 = "";
        FinderItem finderItem = record.f230645c;
        if (finderItem == null || (objectNonceId = finderItem.getObjectNonceId()) == null) {
            objectNonceId = "";
        }
        u06Var.set(4, objectNonceId);
        u06Var.set(1, new gh());
        u06Var.set(2, new xj6());
        u06Var.set(3, new yq4());
        if (finderItem != null && (str = finderItem.field_username) != null) {
            str2 = str;
        }
        u06Var.set(5, str2);
        float f16 = (record.f230650h - record.f230644b) / 1000.0f;
        if (f16 < 0.5f) {
            bitSet.set(21, true);
        } else if (f16 < 1.0f) {
            bitSet.set(22, true);
        } else if (f16 < 2.0f) {
            bitSet.set(23, true);
        } else if (f16 < 3.0f) {
            bitSet.set(24, true);
        } else if (f16 < 5.0f) {
            bitSet.set(25, true);
        } else if (f16 < 10.0f) {
            bitSet.set(26, true);
        } else if (f16 < 20.0f) {
            bitSet.set(27, true);
        } else if (f16 < 30.0f) {
            bitSet.set(28, true);
        } else if (f16 < 40.0f) {
            bitSet.set(29, true);
        } else if (f16 < 50.0f) {
            bitSet.set(30, true);
        } else {
            bitSet.set(31, true);
        }
        long j16 = bitSet.toLongArray()[0];
        gh ghVar = (gh) u06Var.getCustom(1);
        if (ghVar != null) {
            ghVar.set(0, Long.valueOf(j16));
        }
        xj6 xj6Var = (xj6) u06Var.getCustom(2);
        if (xj6Var != null) {
            xj6Var.set(1, Integer.valueOf((int) f16));
        }
        yq4 yq4Var = (yq4) u06Var.getCustom(3);
        if (yq4Var != null) {
            yq4Var.set(2, Integer.valueOf((int) f16));
        }
        yq4 yq4Var2 = (yq4) u06Var.getCustom(3);
        if (yq4Var2 != null) {
            yq4Var2.set(13, Integer.valueOf(record.f230647e));
        }
        yq4 yq4Var3 = (yq4) u06Var.getCustom(3);
        if (yq4Var3 != null) {
            yq4Var3.set(12, Integer.valueOf(!z16 ? 1 : 0));
        }
        if (finderItem != null) {
            yq4 yq4Var4 = (yq4) u06Var.getCustom(3);
            if (yq4Var4 != null) {
                yq4Var4.set(9, Integer.valueOf(finderItem.getLikeFlag() != 0 ? 1 : 0));
            }
            yq4 yq4Var5 = (yq4) u06Var.getCustom(3);
            if (yq4Var5 != null) {
                b32.g gVar = b32.h.f11556a;
                String userName = finderItem.getUserName();
                mj bizInfo = finderItem.getBizInfo();
                yq4Var5.set(8, Integer.valueOf(b32.g.h(gVar, userName, bizInfo != null ? bizInfo.getString(0) : null, false, false, 12, null) ? 1 : 0));
            }
            yq4 yq4Var6 = (yq4) u06Var.getCustom(3);
            if (yq4Var6 != null) {
                yq4Var6.set(11, Integer.valueOf(finderItem.getFavFlag() == 1 ? 1 : 0));
            }
        }
        return u06Var;
    }
}
