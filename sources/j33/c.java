package j33;

import android.app.Dialog;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.d0;
import l23.e;

/* loaded from: classes8.dex */
public final class c extends d0 {
    @Override // l23.c0
    public String f() {
        return "showLoading";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.d0
    public a0 q(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        m2.j("MBJsApiShowLoading", "title:" + strOptString, null);
        e eVar = this.f295323a;
        r3 r3VarD = r3.d(eVar != null ? eVar.B() : null, strOptString, false, 3, null);
        r3VarD.show();
        Dialog dialog = a.f276521a;
        if (dialog != null) {
            dialog.dismiss();
        }
        a.f276521a = r3VarD;
        return k();
    }
}
