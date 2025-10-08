package o33;

import a43.v;
import android.os.Parcelable;
import android.view.Surface;
import bv4.n0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalCallbackData;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalInputData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.f0;
import org.json.JSONObject;
import xh0.t;
import xh0.w;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lo33/b;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/plugin/magicbrush/texture/IPCMBExternalInputData;", "Lcom/tencent/mm/plugin/magicbrush/texture/IPCMBExternalCallbackData;", "<init>", "()V", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class b implements com.tencent.mm.ipcinvoker.i<IPCMBExternalInputData, IPCMBExternalCallbackData> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        IPCMBExternalInputData data = (IPCMBExternalInputData) obj;
        o.g(data, "data");
        int iOrdinal = data.f139403d.ordinal();
        int i16 = data.f139404e;
        if (iOrdinal == 0) {
            if (!((a43.o) ((a43.j) n0.c(a43.j.class))).f959d.containsKey(Integer.valueOf(i16))) {
                if (rVar != null) {
                    rVar.a(new IPCMBExternalCallbackData(0, ""));
                    return;
                }
                return;
            } else {
                if (rVar != null) {
                    rVar.a(new IPCMBExternalCallbackData(1, "id duplicated"));
                    return;
                }
                return;
            }
        }
        f0 f0Var = null;
        Parcelable parcelable = data.f139406g;
        if (iOrdinal == 1) {
            String str = data.f139405f;
            if (str == null) {
                if (rVar != null) {
                    rVar.a(new IPCMBExternalCallbackData(1, "no extraData"));
                    return;
                }
                return;
            }
            a43.j jVar = (a43.j) n0.c(a43.j.class);
            int i17 = data.f139404e;
            JSONObject jSONObject = new JSONObject(str);
            o.e(parcelable, "null cannot be cast to non-null type android.view.Surface");
            Surface surface = (Surface) parcelable;
            a aVar = new a(rVar);
            a43.o oVar = (a43.o) jVar;
            oVar.getClass();
            HashMap map = oVar.f959d;
            if (map.containsKey(Integer.valueOf(i17))) {
                m2.j("MicroMsg.MBExternalFinderLive", "id duplicated, registerFinderLiveTexture failed, id: " + i17, null);
                aVar.a(1, "id duplicated, registerFinderLiveTexture failed, id: " + i17);
                return;
            }
            String strOptString = jSONObject.optString("finder_export_id");
            String strOptString2 = jSONObject.optString("finder_object_id");
            int iOptInt = jSONObject.optInt("containerWidth");
            int iOptInt2 = jSONObject.optInt("containerHeight");
            o.d(strOptString);
            o.d(strOptString2);
            v vVar = new v(strOptString, strOptString2, i17, iOptInt, iOptInt2);
            map.put(Integer.valueOf(i17), vVar);
            StringBuilder sb6 = new StringBuilder("setOutsideSurface, width:");
            int i18 = vVar.f969c;
            sb6.append(i18);
            sb6.append(", height: ");
            int i19 = vVar.f970d;
            sb6.append(i19);
            sb6.append(", playId: ");
            sb6.append(vVar.f968b);
            m2.j("MicroMsg.MBFinderLivePlayerItem", sb6.toString(), null);
            ((yh0.c) vVar.f971e).n(surface, i18, i19);
            if (jSONObject.optBoolean("autoPlay", true)) {
                m2.j("MicroMsg.MBExternalFinderLive", "autoPlay trigger startPlay", null);
                vVar.c(aVar);
                return;
            } else {
                if (rVar != null) {
                    rVar.a(new IPCMBExternalCallbackData(0, ""));
                    return;
                }
                return;
            }
        }
        if (iOrdinal == 2) {
            a43.o oVar2 = (a43.o) ((a43.j) n0.c(a43.j.class));
            oVar2.getClass();
            HashMap map2 = oVar2.f959d;
            v vVar2 = (v) map2.get(Integer.valueOf(i16));
            if (vVar2 != null) {
                vVar2.b();
                f0Var = f0.f319900a;
            }
            if (f0Var != null) {
                if (rVar != null) {
                    rVar.a(new IPCMBExternalCallbackData(0, ""));
                }
                map2.remove(Integer.valueOf(i16));
                return;
            }
            String errorMsg = "id: " + i16 + " not contain in current playIdList";
            o.g(errorMsg, "errorMsg");
            if (rVar != null) {
                rVar.a(new IPCMBExternalCallbackData(1, errorMsg));
                return;
            }
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        o.e(parcelable, "null cannot be cast to non-null type com.tencent.mm.ipcinvoker.type.IPCString");
        String str2 = ((IPCString) parcelable).f64406d;
        if (o.b(str2, "startPlay")) {
            a43.j jVar2 = (a43.j) n0.c(a43.j.class);
            a aVar2 = new a(rVar);
            a43.o oVar3 = (a43.o) jVar2;
            oVar3.getClass();
            v vVar3 = (v) oVar3.f959d.get(Integer.valueOf(i16));
            if (vVar3 != 0) {
                m2.j("MicroMsg.MBExternalFinderLive", "startPlay, playId: " + vVar3.f968b, null);
                vVar3.c(aVar2);
                f0Var = vVar3;
            }
            if (f0Var == null) {
                aVar2.a(1, "no item, start play failed, please register again, id: " + i16);
                return;
            }
            return;
        }
        if (!o.b(str2, "stopPlay")) {
            if (rVar != null) {
                rVar.a(new IPCMBExternalCallbackData(1, "action invalid"));
                return;
            }
            return;
        }
        a43.o oVar4 = (a43.o) ((a43.j) n0.c(a43.j.class));
        oVar4.getClass();
        v vVar4 = (v) oVar4.f959d.get(Integer.valueOf(i16));
        if (vVar4 != 0) {
            StringBuilder sb7 = new StringBuilder("stopPlay, playId: ");
            int i26 = vVar4.f968b;
            sb7.append(i26);
            m2.j("MicroMsg.MBExternalFinderLive", sb7.toString(), null);
            w wVar = vVar4.f971e;
            if (((t) wVar).u()) {
                vVar4.f972f = false;
                m2.j("MicroMsg.MBFinderLivePlayerItem", "stopPlay, playId: " + i26, null);
                w.s(wVar, false, false, false, 6, null);
                if (rVar != null) {
                    rVar.a(new IPCMBExternalCallbackData(0, ""));
                }
            } else if (rVar != null) {
                rVar.a(new IPCMBExternalCallbackData(1, "not playing"));
            }
            f0Var = vVar4;
        }
        if (f0Var == null) {
            String errorMsg2 = "no item, stop play failed id: " + i16;
            o.g(errorMsg2, "errorMsg");
            if (rVar != null) {
                rVar.a(new IPCMBExternalCallbackData(1, errorMsg2));
            }
        }
    }
}
