package urgen.ur_0025;

import b94.a5;
import b94.b3;
import b94.c3;
import b94.d3;
import b94.e3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.g1;
import gf5.h1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import s.e;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0007J%\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007\u00a2\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0007J \u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000bH\u0007\u00a8\u0006\u001b"}, d2 = {"Lurgen/ur_0025/UR_CA63;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", b.INDEX, "Loh5/f0;", "URB_73EF", "status", "URB_DCCE", "", "", "sectionArray", "URB_020C", "(Lcom/tencent/unit_rc/BaseObjectDef;[[B)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "URB_4B65", "(Lcom/tencent/unit_rc/BaseObjectDef;[[BI)V", "item", "", "categoryId", "operation", "URB_0B66", "section", "URB_90BE", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class UR_CA63 {
    public static final UR_CA63 INSTANCE = new UR_CA63();

    private UR_CA63() {
    }

    public static final void URB_020C(BaseObjectDef obj, byte[][] sectionArray) {
        o.g(obj, "obj");
        o.g(sectionArray, "sectionArray");
        int length = sectionArray.length;
        g1[] g1VarArr = new g1[length];
        for (int i16 = 0; i16 < length; i16++) {
            g1VarArr[i16] = new g1();
        }
        a5.c(sectionArray, g1VarArr);
        e.a(obj);
        throw null;
    }

    public static final void URB_0B66(BaseObjectDef obj, byte[] bArr, String categoryId, int i16, int i17) {
        o.g(obj, "obj");
        o.g(categoryId, "categoryId");
        if (bArr != null) {
        }
        e3.f13457d.getClass();
        if (i17 == 1 || i17 == 2 || i17 == 3 || i17 == 4) {
            d3 d3Var = e3.f13457d;
            e.a(obj);
            throw null;
        }
        throw new IllegalArgumentException("Invalid RadioSquareEditOperation value: " + i17);
    }

    public static final void URB_4B65(BaseObjectDef obj, byte[][] sectionArray, int scene) {
        o.g(obj, "obj");
        o.g(sectionArray, "sectionArray");
        int length = sectionArray.length;
        g1[] g1VarArr = new g1[length];
        for (int i16 = 0; i16 < length; i16++) {
            g1VarArr[i16] = new g1();
        }
        a5.c(sectionArray, g1VarArr);
        h1 h1Var = scene != 0 ? scene != 1 ? scene != 2 ? scene != 3 ? null : h1.NormalInitLoad : h1.ReLoad : h1.RedDotLoad : h1.UnKnown;
        e.a(obj);
        o.d(h1Var);
        throw null;
    }

    public static final void URB_73EF(BaseObjectDef obj, int i16) {
        o.g(obj, "obj");
        e.a(obj);
        throw null;
    }

    public static final void URB_90BE(BaseObjectDef obj, int i16, byte[] section) {
        o.g(obj, "obj");
        o.g(section, "section");
        e.a(obj);
        throw null;
    }

    public static final void URB_DCCE(BaseObjectDef obj, int i16) {
        o.g(obj, "obj");
        c3.f13453d.getClass();
        switch (i16) {
            case 1:
                b3 b3Var = c3.f13453d;
                break;
            case 2:
                b3 b3Var2 = c3.f13453d;
                break;
            case 3:
                b3 b3Var3 = c3.f13453d;
                break;
            case 4:
                b3 b3Var4 = c3.f13453d;
                break;
            case 5:
                b3 b3Var5 = c3.f13453d;
                break;
            case 6:
                b3 b3Var6 = c3.f13453d;
                break;
            default:
                throw new IllegalArgumentException("Invalid RadioLoadingStatus value: " + i16);
        }
        e.a(obj);
        throw null;
    }
}
