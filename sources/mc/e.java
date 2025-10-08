package mc;

import com.tencent.kinda.gen.KCgi;
import com.tencent.kinda.gen.KindaNewDNSBusinessType;
import com.tencent.liteapp.framework.dynamic_module.model.WXPLiteAppNetworkResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class e extends KCgi {

    /* renamed from: a */
    public final int f303823a;

    /* renamed from: b */
    public final String f303824b;

    /* renamed from: c */
    public final int f303825c;

    /* renamed from: d */
    public final int f303826d;

    /* renamed from: e */
    public final int f303827e;

    /* renamed from: f */
    public final boolean f303828f;

    /* renamed from: g */
    public final String f303829g;

    /* renamed from: h */
    public final byte[] f303830h;

    /* renamed from: i */
    public b f303831i;

    public e(JSONObject config, ByteBuffer data) {
        o.g(config, "config");
        o.g(data, "data");
        this.f303824b = "";
        this.f303825c = 2;
        this.f303827e = 2;
        this.f303828f = true;
        int iOptInt = config.optInt("cgiId", 0);
        String strOptString = config.optString("cgiUrl", "");
        String strOptString2 = config.optString("routeInfo", "");
        int iOptInt2 = config.optInt("channelType", 2);
        int iOptInt3 = config.optInt("timeout", 0);
        int iOptInt4 = config.optInt("retryCount", 2);
        boolean zOptBoolean = config.optBoolean("needNotify", true);
        if (!(iOptInt > 0)) {
            throw new IllegalArgumentException("\u53c2\u6570\u975e\u6cd5: cgiId".toString());
        }
        o.d(strOptString);
        if (!(strOptString.length() > 0)) {
            throw new IllegalArgumentException("\u53c2\u6570\u975e\u6cd5: cgiUrl".toString());
        }
        if (!(data.capacity() != 0)) {
            throw new IllegalArgumentException("\u53c2\u6570\u975e\u6cd5: requestData".toString());
        }
        this.f303823a = iOptInt;
        this.f303824b = strOptString;
        this.f303829g = strOptString2;
        this.f303825c = iOptInt2;
        this.f303826d = iOptInt3;
        this.f303827e = iOptInt4;
        this.f303828f = zOptBoolean;
        this.f303830h = data.array();
    }

    @Override // com.tencent.kinda.gen.KCgi
    public int getCgiId() {
        return this.f303823a;
    }

    @Override // com.tencent.kinda.gen.KCgi
    public String getCgiUrl() {
        return this.f303824b;
    }

    @Override // com.tencent.kinda.gen.KCgi
    public int getChannelType() {
        return this.f303825c;
    }

    @Override // com.tencent.kinda.gen.KCgi
    public boolean getNeedNotify() {
        return this.f303828f;
    }

    @Override // com.tencent.kinda.gen.KCgi
    public KindaNewDNSBusinessType getNewDNSBusinessType() {
        return this.f303823a != 665 ? KindaNewDNSBusinessType.PAY : KindaNewDNSBusinessType.BASE;
    }

    @Override // com.tencent.kinda.gen.KCgi
    public byte[] getRequestData() {
        return this.f303830h;
    }

    @Override // com.tencent.kinda.gen.KCgi
    public int getRetryCount() {
        return this.f303827e;
    }

    @Override // com.tencent.kinda.gen.KCgi
    public String getRouteInfo() {
        return this.f303829g;
    }

    @Override // com.tencent.kinda.gen.KCgi
    public int getTimeout() {
        return this.f303826d;
    }

    @Override // com.tencent.kinda.gen.KCgi
    public void onResp(int i16, byte[] bArr, HashMap map) {
        b bVar = this.f303831i;
        if (bVar != null) {
            o.d(bVar);
            c cVar = (c) bVar;
            Object[] objArr = new Object[4];
            e eVar = cVar.f303819a;
            objArr[0] = Integer.valueOf(eVar.f303823a);
            objArr[1] = eVar.f303824b;
            objArr[2] = Integer.valueOf(i16);
            objArr[3] = bArr != null ? Integer.valueOf(bArr.length) : null;
            m2.j("MicroMsg.WXPLiteAppNetworkService", "cgi resp - cgiId: %d cgiUrl: %s errType: %d dataSize: %d", objArr);
            cVar.f303820b.getClass();
            WXPLiteAppNetworkResponse wXPLiteAppNetworkResponse = new WXPLiteAppNetworkResponse(i16, "", bArr != null ? ByteBuffer.wrap(bArr) : null);
            wXPLiteAppNetworkResponse.setExtraInfo(map);
            cVar.f303821c.onResp(wXPLiteAppNetworkResponse);
        }
    }
}
