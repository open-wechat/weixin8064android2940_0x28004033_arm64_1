package y42;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import dz0.a8;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.i9;
import pp2.l8;
import wq4.al2;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class y2 extends o {

    /* renamed from: h, reason: collision with root package name */
    public final p22.b f429734h = new p22.b();

    @Override // y42.k
    public void m() {
        FinderJumpInfo finderJumpInfo;
        NativeInfo native_info;
        String necessary_params;
        BaseFinderFeed baseFinderFeed;
        l0 l0Var = this.f429587b;
        if (l0Var == null || (finderJumpInfo = l0Var.f429607a) == null || (native_info = finderJumpInfo.getNative_info()) == null || (necessary_params = native_info.getNecessary_params()) == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(necessary_params);
            kw5 kw5Var = new kw5();
            boolean z16 = true;
            try {
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
            String string = jSONObject.has("poi_name") ? jSONObject.getString("poi_name") : null;
            kw5Var.set(3, string);
            try {
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
            }
            String string2 = jSONObject.has("country") ? jSONObject.getString("country") : null;
            kw5Var.set(15, string2);
            try {
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e18);
            }
            String string3 = jSONObject.has("address") ? jSONObject.getString("address") : null;
            if (string3 == null) {
                string3 = "";
            }
            kw5Var.set(4, string3);
            try {
            } catch (Exception e19) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e19);
            }
            String string4 = jSONObject.has("poi") ? jSONObject.getString("poi") : null;
            if (string4 == null) {
                string4 = "";
            }
            kw5Var.set(5, string4);
            try {
                if (!jSONObject.has("from_scene")) {
                    z16 = false;
                }
            } catch (Exception e26) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e26);
            }
            int i16 = z16 ? jSONObject.getInt("from_scene") : 0;
            l0 l0Var2 = this.f429587b;
            long itemId = (l0Var2 == null || (baseFinderFeed = l0Var2.f429616f) == null) ? 0L : baseFinderFeed.getItemId();
            com.tencent.mm.sdk.platformtools.m2.j("PoiPreloadAndJumpHandler", "Start preloading POI basic info, id:" + kw5Var.getString(5) + " name:" + kw5Var.getString(3), null);
            this.f429734h.a(kw5Var, 303, i16, Long.valueOf(itemId), true, null, new w2(kw5Var), new x2(kw5Var));
            c75.s0 s0Var = this.f429586a;
            if ((s0Var != null ? s0Var.f20431e : null) != null) {
                kotlin.jvm.internal.o.d(s0Var);
                al2 al2Var = new al2();
                i9 i9Var = (i9) bv4.n0.c(i9.class);
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.d(context);
                al2 al2VarAa = ((a8) i9Var).aa(context);
                al2Var.set(7, Integer.valueOf(al2VarAa != null ? al2VarAa.getInteger(5) : 0));
                al2Var.set(5, 303);
                FinderPoiFeedLoader finderPoiFeedLoaderA = FinderPoiFeedLoader.A.a(kw5Var, (144 & 2) != 0 ? 0L : itemId, (144 & 4) != 0 ? null : l8.f329502f, (144 & 8) != 0 ? null : Integer.valueOf(i16), (144 & 16) != 0 ? null : null, (144 & 32) == 0 ? al2Var : null, (144 & 64) != 0 ? false : true, (144 & 128) != 0 ? "" : null);
                if (finderPoiFeedLoaderA == null || finderPoiFeedLoaderA.f101688w != null) {
                    return;
                }
                finderPoiFeedLoaderA.requestRefresh();
            }
        } catch (JSONException e27) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", e27.getMessage(), null);
        }
    }

    @Override // y42.k
    public boolean u() {
        a20 a20Var = a20.f118939a;
        return ((Boolean) ((q32.a) ((oh5.n) a20.Ib).getValue()).p()).booleanValue() || super.u();
    }
}
