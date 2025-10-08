package ck0;

import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.rfx.RfxPagFont;
import com.tencent.mm.rfx.RfxPagText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.MMPAGView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import org.json.JSONArray;
import org.json.JSONObject;
import org.libpag.PAGComposition;
import org.libpag.PAGFile;
import org.libpag.PAGFont;
import org.libpag.PAGText;
import zc1.e0;

/* loaded from: classes9.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(t1 fileSystem, JSONObject data, MMPAGView pagView) {
        o.g(fileSystem, "fileSystem");
        o.g(data, "data");
        o.g(pagView, "pagView");
        pagView.n();
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("pagPara");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("pagFilePath") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        boolean zK0 = x8.K0(strOptString);
        i1 i1Var = i1.OK;
        int i16 = 0;
        if (!zK0) {
            e0 e0Var = new e0();
            i1 file = fileSystem.readFile(strOptString, e0Var);
            o.f(file, "readFile(...)");
            if (file != i1Var) {
                m2.e("MicroMsg.MBBootsPlayPagManager", "fileSystem readPAGFile function fail", null);
                return false;
            }
            if (pagView.getUseRfx()) {
                RfxPagFile rfxPagFileLoad = RfxPagFile.Load(zc1.h.a((ByteBuffer) e0Var.f443487a));
                if (rfxPagFileLoad == null) {
                    m2.e("MicroMsg.MBBootsPlayPagManager", "pagFile null", null);
                    return false;
                }
                pagView.setComposition(rfxPagFileLoad);
            } else {
                PAGFile pAGFileLoad = PAGFile.Load(zc1.h.a((ByteBuffer) e0Var.f443487a));
                if (pAGFileLoad == null) {
                    m2.e("MicroMsg.MBBootsPlayPagManager", "pagFile null", null);
                    return false;
                }
                pagView.setComposition(pAGFileLoad);
            }
        }
        Integer numValueOf = jSONObjectOptJSONObject != null ? Integer.valueOf(jSONObjectOptJSONObject.optInt("count", 1)) : null;
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("textArray") : null;
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("imageArray") : null;
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("fontArray") : null;
        pagView.setRepeatCount(numValueOf != null ? numValueOf.intValue() : 1);
        pagView.a(new f(pagView));
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            int i17 = 0;
            while (i17 < length) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i17);
                if (pagView.getUseRfx()) {
                    RfxPagFile rfxComposition = pagView.getRfxComposition();
                    if (rfxComposition != null) {
                        RfxPagText textData = rfxComposition.getTextData(jSONObjectOptJSONObject2.optInt(oa.b.INDEX, 0));
                        textData.text = jSONObjectOptJSONObject2.optString(MimeTypes.BASE_TYPE_TEXT, "");
                        rfxComposition.replaceText(jSONObjectOptJSONObject2.optInt(oa.b.INDEX, 0), textData);
                    }
                } else {
                    int i18 = i16;
                    PAGComposition composition = pagView.getComposition();
                    PAGFile pAGFile = composition instanceof PAGFile ? (PAGFile) composition : null;
                    if (pAGFile != null) {
                        PAGText textData2 = pAGFile.getTextData(jSONObjectOptJSONObject2.optInt(oa.b.INDEX, i18));
                        textData2.text = jSONObjectOptJSONObject2.optString(MimeTypes.BASE_TYPE_TEXT, "");
                        pAGFile.replaceText(jSONObjectOptJSONObject2.optInt(oa.b.INDEX, i18), textData2);
                    }
                }
                i17++;
                i16 = 0;
            }
        }
        if (jSONArrayOptJSONArray3 != null) {
            boolean useRfx = pagView.getUseRfx();
            if (jSONArrayOptJSONArray3.length() > 0) {
                String strOptString2 = jSONArrayOptJSONArray3.optString(0);
                o.d(strOptString2);
                if (strOptString2.length() > 0) {
                    e0 e0Var2 = new e0();
                    i1 file2 = fileSystem.readFile(strOptString2, e0Var2);
                    o.f(file2, "readFile(...)");
                    if (file2 != i1Var) {
                        m2.e("MicroMsg.MBBootsPlayPagManager", "fileSystem readFontFile function fail", null);
                    } else {
                        byte[] bArrA = zc1.h.a((ByteBuffer) e0Var2.f443487a);
                        o.f(bArrA, "arrayOfByteBuffer(...)");
                        if (useRfx) {
                            if (!(bArrA.length == 0)) {
                                RfxPagFont.RegisterFontBytes(bArrA, bArrA.length, 0);
                            }
                        } else {
                            if (!(bArrA.length == 0)) {
                                PAGFont.RegisterFontBytes(bArrA, bArrA.length, 0);
                            }
                        }
                    }
                }
            }
        }
        c0 c0Var = new c0();
        c0Var.f292771d = true;
        o0 o0Var = p1.f293214a;
        l.d(y0.a(b0.f293133a), null, null, new i(pagView, data, jSONArrayOptJSONArray2, fileSystem, c0Var, null), 3, null);
        return c0Var.f292771d;
    }
}
