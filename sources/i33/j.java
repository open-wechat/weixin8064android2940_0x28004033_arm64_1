package i33;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.f0;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.Objects;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import zc1.z;

/* loaded from: classes6.dex */
public final class j extends b0 {
    @Override // l23.c0
    public String f() {
        return "showModal";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) throws Resources.NotFoundException {
        Context contextB;
        o.g(data, "data");
        String strOptString = data.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = data.optString("content");
        String strOptString3 = data.optString("confirmText");
        String strOptString4 = data.optString("cancelText");
        boolean zOptBoolean = data.optBoolean("showCancel", true);
        String strOptString5 = data.optString("confirmColor", "");
        int color = a3.f181960a.getResources().getColor(R.color.f35572fp);
        try {
            color = z.l(strOptString5);
        } catch (Exception unused) {
        }
        String strOptString6 = data.optString("cancelColor", "");
        int color2 = a3.f181960a.getResources().getColor(R.color.f35552f5);
        try {
            color2 = z.l(strOptString6);
        } catch (Exception unused2) {
        }
        o.d(strOptString);
        if (strOptString.length() == 0) {
            o.d(strOptString2);
            if (strOptString2.length() == 0) {
                r().invoke(h(1, "modal title and content null"));
            }
        }
        l23.e eVar = this.f295323a;
        if (eVar == null || (contextB = eVar.B()) == null) {
            contextB = a3.f181960a;
        }
        Objects.toString(contextB);
        r1 r1Var = new r1(contextB);
        r1Var.t(strOptString);
        r1Var.g(strOptString2);
        f0 f0Var = r1Var.f198587a;
        f0Var.f198396b.V = color2;
        r1Var.k(color);
        r1Var.n(strOptString3);
        r1Var.j(strOptString4);
        r1Var.a(zOptBoolean);
        r1Var.l(new f(this));
        r1Var.i(new g(this));
        f0Var.f198396b.G = new h(this);
        r1Var.e(i.f266608d);
        r1Var.o();
    }
}
