package wm2;

import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class f0 extends tf2.m0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j0 f393598c;

    public f0(j0 j0Var) {
        this.f393598c = j0Var;
    }

    @Override // tf2.m0
    public void a(Object obj) {
        j0 j0Var = this.f393598c;
        j0Var.getClass();
        if (obj instanceof JSONObject) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                j0Var.f393609f = jSONObject.optString(d4.COL_ID);
                j0Var.f393610g = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                FinderJumperView chooseView = j0Var.f393608e;
                kotlin.jvm.internal.o.f(chooseView, "chooseView");
                String str = j0Var.f393610g;
                if (str == null) {
                    str = "";
                }
                FinderJumperView.c(chooseView, str, false, 2, null);
            } catch (JSONException e16) {
                m2.e("FinderPostMusicWidget", String.valueOf(e16.getMessage()), null);
            }
        }
    }

    @Override // tf2.m0
    public boolean b(long j16, int i16) {
        j0 j0Var = this.f393598c;
        String str = ((zl2.y) ((oh5.n) j0Var.f393613m).getValue()).f446151d;
        if (str != null) {
            if (str.length() > 0) {
                com.tencent.mm.plugin.lite.s sVar = j0Var.f393612i;
                int i17 = str.length() == 0 ? -1 : 0;
                if (sVar != null) {
                    sVar.c(j16, i16, "{\"errCode\": " + i17 + ",\"audioUrl\": \"" + str + "\"}");
                }
                return false;
            }
        }
        zl2.y yVar = (zl2.y) ((oh5.n) j0Var.f393613m).getValue();
        e0 e0Var = new e0(j0Var, j16, i16);
        yVar.getClass();
        yVar.f446154g = e0Var;
        d05.e.launch$default(yVar, null, null, new zl2.x(yVar, null), 3, null);
        return true;
    }
}
