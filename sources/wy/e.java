package wy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import gl.d4;
import java.util.List;
import org.json.JSONObject;
import tw4.g4;
import tw4.o4;
import zx.v;

/* loaded from: classes.dex */
public final class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f418089d;

    /* renamed from: e, reason: collision with root package name */
    public final List f418090e;

    /* renamed from: f, reason: collision with root package name */
    public final a f418091f;

    public e(Context context, List customMenuItem, a callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(customMenuItem, "customMenuItem");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f418089d = context;
        this.f418090e = customMenuItem;
        this.f418091f = callback;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        if (g4Var == null || !g4Var.z()) {
            return;
        }
        for (o oVar : this.f418090e) {
            int iOrdinal = oVar.f418106a.ordinal();
            Context context = this.f418089d;
            boolean z16 = oVar.f418108c;
            if (iOrdinal == 0) {
                JSONObject jSONObject = oVar.f418107b;
                int iOptInt = jSONObject != null ? jSONObject.optInt(d4.COL_ID) : 0;
                String strOptString = jSONObject != null ? jSONObject.optString("icon") : null;
                if (strOptString == null) {
                    strOptString = "";
                }
                v vVar = (v) this.f418091f;
                vVar.getClass();
                JSONObject jSONObject2 = vVar.f447868c;
                String strOptString2 = jSONObject2 != null ? jSONObject2.optString(strOptString) : null;
                if (strOptString2 != null) {
                    strOptString = strOptString2;
                }
                String strOptString3 = jSONObject != null ? jSONObject.optString("darkIcon") : null;
                String str = strOptString3 != null ? strOptString3 : "";
                vVar.getClass();
                JSONObject jSONObject3 = vVar.f447868c;
                String strOptString4 = jSONObject3 != null ? jSONObject3.optString(str) : null;
                if (strOptString4 != null) {
                    str = strOptString4;
                }
                if (oj.C()) {
                    strOptString = str;
                }
                Drawable drawableCreateFromPath = Drawable.createFromPath(strOptString);
                if (drawableCreateFromPath != null) {
                    c cVar = new c(context, iOptInt + 10000, oVar);
                    cVar.f367656i = jSONObject != null ? jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE) : null;
                    cVar.setIcon(drawableCreateFromPath);
                    cVar.f367662r = z16;
                    cVar.f367667w = false;
                    g4Var.v(cVar);
                }
            } else if (iOrdinal == 3) {
                b bVar = b.f418079e;
                c cVar2 = new c(context, 3, oVar);
                cVar2.f367656i = a3.f181960a.getString(R.string.la_);
                cVar2.setIcon(R.raw.icons_outlined_link);
                cVar2.f367662r = z16;
                g4Var.v(cVar2);
            } else if (iOrdinal == 4) {
                b bVar2 = b.f418079e;
                c cVar3 = new c(context, 4, oVar);
                cVar3.f367656i = a3.f181960a.getString(R.string.f46365tr);
                cVar3.setIcon(R.raw.icons_outlined_report_problem);
                cVar3.f367662r = z16;
                g4Var.v(cVar3);
            }
        }
    }
}
