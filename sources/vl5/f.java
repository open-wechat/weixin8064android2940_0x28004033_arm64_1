package vl5;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tencentmap.mapsdk.maps.TencentMapServiceProtocol;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final c[] f384468a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f384469b;

    static {
        c cVar = new c(c.f384433i, "");
        bm5.o oVar = c.f384430f;
        c cVar2 = new c(oVar, "GET");
        c cVar3 = new c(oVar, "POST");
        bm5.o oVar2 = c.f384431g;
        c cVar4 = new c(oVar2, "/");
        c cVar5 = new c(oVar2, "/index.html");
        bm5.o oVar3 = c.f384432h;
        c cVar6 = new c(oVar3, "http");
        c cVar7 = new c(oVar3, "https");
        bm5.o oVar4 = c.f384429e;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, new c(oVar4, "200"), new c(oVar4, "204"), new c(oVar4, "206"), new c(oVar4, "304"), new c(oVar4, "400"), new c(oVar4, "404"), new c(oVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c(TencentMapServiceProtocol.SERVICE_NAME_AUTHORIZATION, ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c(FFmpegMetadataRetriever.METADATA_KEY_DATE, ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c(oa.b.LOCATION, ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c(OpenSDKTool4Assistant.EXTRA_VIA, ""), new c("www-authenticate", "")};
        f384468a = cVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarArr.length);
        for (int i16 = 0; i16 < cVarArr.length; i16++) {
            if (!linkedHashMap.containsKey(cVarArr[i16].f384434a)) {
                linkedHashMap.put(cVarArr[i16].f384434a, Integer.valueOf(i16));
            }
        }
        f384469b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static bm5.o a(bm5.o oVar) throws IOException {
        int iL = oVar.l();
        for (int i16 = 0; i16 < iL; i16++) {
            byte bO = oVar.o(i16);
            if (bO >= 65 && bO <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(oVar.t()));
            }
        }
        return oVar;
    }
}
