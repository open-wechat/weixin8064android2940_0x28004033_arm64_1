package urgen.ur_0025;

import b94.n2;
import com.tencent.mapsdk.internal.cm;
import com.tencent.unit_rc.BaseObjectDef;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s.e;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0007\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0007\u00a8\u0006\u0011"}, d2 = {"Lurgen/ur_0025/UR_5507;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", cm.a_, "Loh5/f0;", "URB_9C1C", "(Lcom/tencent/unit_rc/BaseObjectDef;[Lcom/tencent/unit_rc/BaseObjectDef;)V", "", "feed", "URB_BF5C", "", "code", "URB_3EB3", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class UR_5507 {
    public static final UR_5507 INSTANCE = new UR_5507();

    private UR_5507() {
    }

    public static final void URB_3EB3(BaseObjectDef obj, int i16) {
        o.g(obj, "obj");
        e.a(obj);
        throw null;
    }

    public static final void URB_9C1C(BaseObjectDef obj, BaseObjectDef[] services) {
        o.g(obj, "obj");
        o.g(services, "services");
        e.a(obj);
        ArrayList arrayList = new ArrayList(services.length);
        for (BaseObjectDef baseObjectDef : services) {
            o.e(baseObjectDef, "null cannot be cast to non-null type com.tencent.mm.plugin.ting.ur.PlayTaskService");
            arrayList.add((n2) baseObjectDef);
        }
        throw null;
    }

    public static final void URB_BF5C(BaseObjectDef obj, byte[] feed) {
        o.g(obj, "obj");
        o.g(feed, "feed");
        e.a(obj);
        throw null;
    }
}
