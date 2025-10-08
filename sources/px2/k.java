package px2;

import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: a */
    public final Map f331747a;

    /* renamed from: b */
    public final Map f331748b;

    /* renamed from: c */
    public final Map f331749c;

    /* renamed from: d */
    public final j f331750d;

    static {
        String str = z9.f182649a;
    }

    public k(Looper looper) {
        kotlin.jvm.internal.o.g(looper, "looper");
        this.f331747a = new LinkedHashMap();
        this.f331748b = new LinkedHashMap();
        this.f331749c = new LinkedHashMap();
        this.f331750d = new j(looper, this);
    }

    public final int a(HandOff handOff) {
        int dataType = handOff.getDataType();
        int i16 = 1;
        if (dataType == 1) {
            i16 = 4;
        } else if (dataType != 2) {
            if (dataType != 3) {
                i16 = dataType != 6 ? dataType != 7 ? 0 : 22 : 21;
            }
        } else if (handOff instanceof HandOffURL) {
            String url = ((HandOffURL) handOff).getUrl();
            kotlin.jvm.internal.o.g(url, "<this>");
            if (!wk5.i0.w(url, "https://" + w9.a(R.string.fy9) + "/s?", false)) {
                if (!wk5.i0.w(url, "http://" + w9.a(R.string.fy9) + "/s?", false)) {
                    if (!wk5.i0.w(url, "https://" + w9.a(R.string.fy9) + "/s/", false)) {
                        if (!wk5.i0.w(url, "http://" + w9.a(R.string.fy9) + "/s/", false)) {
                            i16 = 0;
                        }
                    }
                }
            }
            i16 = i16 != 0 ? 26 : 2;
        } else {
            i16 = -1;
        }
        m2.j("HandOff.RequestProcessor", "convert handoffType from " + handOff.getDataType() + " to " + i16, null);
        return i16;
    }
}
