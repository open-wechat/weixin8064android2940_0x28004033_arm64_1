package sf2;

import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.kc;
import wq4.f72;
import wq4.i72;

/* loaded from: classes2.dex */
public final class k0 implements j5 {

    /* renamed from: d */
    public final e30 f355439d;

    public k0(e30 draftItem) {
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f355439d = draftItem;
    }

    public final long a() {
        Long l16;
        e30 e30Var = this.f355439d;
        if (e30Var.D0()) {
            ad0.g gVar = e30Var.M;
            return ((gVar == null || (l16 = gVar.f2491b) == null) ? kc.a() : l16.longValue()) / 1000;
        }
        long createTime = e30Var.y0().getCreateTime();
        return createTime <= 0 ? e30Var.field_createTime : createTime;
    }

    public final String b() {
        f72 mvInfo;
        boolean zC = c();
        i72 i72Var = null;
        e30 e30Var = this.f355439d;
        if (!zC) {
            if (e30Var.D0()) {
                ad0.g gVar = e30Var.M;
                if (gVar != null) {
                    return gVar.f2492c;
                }
                return null;
            }
            FinderObjectDesc objectDesc = e30Var.y0().getFeedObject().getObjectDesc();
            if (objectDesc != null) {
                return objectDesc.getDescription();
            }
            return null;
        }
        FinderObjectDesc objectDesc2 = e30Var.y0().getFeedObject().getObjectDesc();
        if (objectDesc2 != null && (mvInfo = objectDesc2.getMvInfo()) != null) {
            i72Var = (i72) mvInfo.getCustom(1);
        }
        if (i72Var == null) {
            return "";
        }
        if (x8.K0(i72Var.getString(1))) {
            String string = i72Var.getString(0);
            return string == null ? "" : string;
        }
        if (x8.K0(i72Var.getString(0))) {
            return String.valueOf(i72Var.getString(1));
        }
        StringBuilder sb6 = new StringBuilder();
        String string2 = i72Var.getString(0);
        sb6.append(string2 != null ? string2 : "");
        sb6.append('-');
        sb6.append(i72Var.getString(1));
        return sb6.toString();
    }

    public final boolean c() {
        return this.f355439d.field_objectType == 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        k0 k0Var = obj instanceof k0 ? (k0) obj : null;
        if (k0Var == null) {
            return -1;
        }
        e30 e30Var = k0Var.f355439d;
        long j16 = e30Var.field_localId;
        e30 e30Var2 = this.f355439d;
        if (j16 > 0) {
            long j17 = e30Var2.field_localId;
            if (j17 > 0 && j16 == j17) {
                return 0;
            }
        }
        long j18 = e30Var2.field_objectId;
        if (j18 == 0) {
            return -1;
        }
        long j19 = e30Var.field_objectId;
        return (j19 == 0 || j18 != j19) ? -1 : 0;
    }

    @Override // c75.c
    public long getItemId() {
        e30 e30Var = this.f355439d;
        long j16 = e30Var.field_localId;
        return j16 != 0 ? j16 : e30Var.field_objectId;
    }

    @Override // c75.c
    public int h() {
        return this.f355439d.field_objectType;
    }
}
