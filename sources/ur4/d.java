package ur4;

import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class d extends g {
    public String g() {
        return "Int";
    }

    public Object h() {
        if (o.b(g(), "Int")) {
            return 0;
        }
        if (o.b(g(), "Float")) {
            return Float.valueOf(0.0f);
        }
        if (!o.b(g(), "String")) {
            if (o.b(g(), "Long")) {
                return 0L;
            }
            String str = z.f182616a;
        }
        return "";
    }

    public String i() {
        return "";
    }

    public String j() {
        return "";
    }

    public String k() {
        return b() + '_' + g();
    }

    public int l() {
        return 0;
    }
}
