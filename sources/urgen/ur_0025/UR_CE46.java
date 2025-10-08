package urgen.ur_0025;

import b94.a5;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.kb0;
import gf5.lb0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s.e;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b!\u0010\"J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J%\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007\u00a2\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007\u00a2\u0006\u0004\b\u000b\u0010\nJ\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0007J%\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007\u00a2\u0006\u0004\b\u000e\u0010\nJ-\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0007J \u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0007J\u001a\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0007J \u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0007H\u0007\u00a8\u0006#"}, d2 = {"Lurgen/ur_0025/UR_CE46;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "Loh5/f0;", "URB_D5E4", "", "", "items", "URB_D391", "(Lcom/tencent/unit_rc/BaseObjectDef;[[B)V", "URB_A932", "tapeItem", "URB_4E26", "URB_3725", "", TencentLocation.EXTRA_DIRECTION, "URB_212F", "(Lcom/tencent/unit_rc/BaseObjectDef;[[BI)V", "playList", "recommendListSource", "URB_54D0", "URB_11B7", "oldItem", "newItem", "URB_0A37", "list", "URB_9C5B", "", "loading", "URB_DCCE", "context", "URB_8E49", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_CE46 {
    public static final UR_CE46 INSTANCE = new UR_CE46();

    private UR_CE46() {
    }

    public static final void URB_0A37(BaseObjectDef obj, byte[] oldItem, byte[] newItem) {
        o.g(obj, "obj");
        o.g(oldItem, "oldItem");
        o.g(newItem, "newItem");
        e.a(obj);
        throw null;
    }

    public static final void URB_11B7(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        e.a(obj);
        throw null;
    }

    public static final void URB_212F(BaseObjectDef obj, byte[][] items, int direction) {
        o.g(obj, "obj");
        o.g(items, "items");
        int length = items.length;
        kb0[] kb0VarArr = new kb0[length];
        for (int i16 = 0; i16 < length; i16++) {
            kb0VarArr[i16] = new kb0();
        }
        a5.c(items, kb0VarArr);
        lb0 lb0VarA = lb0.a(direction);
        e.a(obj);
        o.d(lb0VarA);
        throw null;
    }

    public static final void URB_3725(BaseObjectDef obj, byte[][] items) {
        o.g(obj, "obj");
        o.g(items, "items");
        int length = items.length;
        kb0[] kb0VarArr = new kb0[length];
        for (int i16 = 0; i16 < length; i16++) {
            kb0VarArr[i16] = new kb0();
        }
        a5.c(items, kb0VarArr);
        e.a(obj);
        throw null;
    }

    public static final void URB_4E26(BaseObjectDef obj, byte[] tapeItem) {
        o.g(obj, "obj");
        o.g(tapeItem, "tapeItem");
        e.a(obj);
        throw null;
    }

    public static final void URB_54D0(BaseObjectDef obj, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2) {
        o.g(obj, "obj");
        e.a(obj);
        throw null;
    }

    public static final void URB_8E49(BaseObjectDef obj, byte[] context) {
        o.g(obj, "obj");
        o.g(context, "context");
        e.a(obj);
        throw null;
    }

    public static final void URB_9C5B(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        e.a(obj);
        throw null;
    }

    public static final void URB_A932(BaseObjectDef obj, byte[][] items) {
        o.g(obj, "obj");
        o.g(items, "items");
        int length = items.length;
        kb0[] kb0VarArr = new kb0[length];
        for (int i16 = 0; i16 < length; i16++) {
            kb0VarArr[i16] = new kb0();
        }
        a5.c(items, kb0VarArr);
        e.a(obj);
        throw null;
    }

    public static final void URB_D391(BaseObjectDef obj, byte[][] items) {
        o.g(obj, "obj");
        o.g(items, "items");
        int length = items.length;
        kb0[] kb0VarArr = new kb0[length];
        for (int i16 = 0; i16 < length; i16++) {
            kb0VarArr[i16] = new kb0();
        }
        a5.c(items, kb0VarArr);
        e.a(obj);
        throw null;
    }

    public static final void URB_D5E4(BaseObjectDef obj) {
        o.g(obj, "obj");
        e.a(obj);
        throw null;
    }

    public static final void URB_DCCE(BaseObjectDef obj, int i16, boolean z16) {
        o.g(obj, "obj");
        lb0 lb0VarA = lb0.a(i16);
        e.a(obj);
        o.d(lb0VarA);
        throw null;
    }
}
