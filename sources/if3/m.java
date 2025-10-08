package if3;

import android.content.Context;
import com.tencent.mm.vfs.q7;
import ug0.o;

/* loaded from: classes6.dex */
public final class m extends ug0.g {

    /* renamed from: f */
    public final String f269778f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f269778f = q7.b("c2c_preload");
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // ug0.g
    public void G3() {
    }

    public final String I3(int i16) {
        String str = this.f269778f;
        if (i16 == 1) {
            return str + "/image/";
        }
        if (i16 == 2) {
            return str + "/imageOrigin/";
        }
        if (i16 == 3) {
            return str + "/video/";
        }
        if (i16 != 4) {
            return "";
        }
        return str + "/file/";
    }
}
