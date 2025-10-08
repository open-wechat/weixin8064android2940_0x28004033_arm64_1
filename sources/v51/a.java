package v51;

import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.AppBrandNetWorkReqHeaderReceivedEvent;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.jsapi.file.w1;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import dl.u;
import java.util.HashMap;
import java.util.Map;
import mt4.g;
import org.json.JSONObject;
import zc1.e0;

/* loaded from: classes8.dex */
public class a implements ia1.d {

    /* renamed from: a, reason: collision with root package name */
    public JSONObject f378380a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f378381b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f378382c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f378383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f378384e;

    public a(c cVar, String str, l lVar, String str2) {
        this.f378384e = cVar;
        this.f378381b = str;
        this.f378382c = lVar;
        this.f378383d = str2;
    }

    @Override // ia1.d
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("__AppBrandRemoteDebugRequestHeader__");
        l lVar = this.f378382c;
        String str = this.f378383d;
        if (zOptBoolean) {
            if (((ia1.a) lVar.b(ia1.a.class)).F) {
                jSONObject.remove("__AppBrandRemoteDebugRequestHeader__");
                AppBrandNetWorkReqHeaderReceivedEvent appBrandNetWorkReqHeaderReceivedEvent = new AppBrandNetWorkReqHeaderReceivedEvent();
                u uVar = appBrandNetWorkReqHeaderReceivedEvent.f51327g;
                uVar.f214190a = "download";
                uVar.f214192c = jSONObject;
                uVar.f214191b = str;
                appBrandNetWorkReqHeaderReceivedEvent.e();
                return;
            }
            return;
        }
        this.f378380a = jSONObject;
        HashMap map = new HashMap();
        map.put("downloadTaskId", str);
        map.put("state", "headersReceived");
        map.put("header", this.f378380a);
        String string = new JSONObject(map).toString();
        b bVar = new b();
        bVar.p(lVar);
        bVar.r(string);
        bVar.n(this.f378384e.f378387f.a(str));
    }

    @Override // ia1.d
    public void b(int i16, long j16, long j17) {
        HashMap map = new HashMap();
        String str = this.f378383d;
        map.put("downloadTaskId", str);
        map.put("state", "progressUpdate");
        map.put("progress", Integer.valueOf(i16));
        map.put("totalBytesWritten", Long.valueOf(j16));
        map.put("totalBytesExpectedToWrite", Long.valueOf(j17));
        String string = new JSONObject(map).toString();
        b bVar = new b();
        bVar.p(this.f378382c);
        bVar.r(string);
        bVar.n(this.f378384e.f378387f.a(str));
    }

    @Override // ia1.d
    public void c(int i16, String str, String str2, int i17, long j16, Map map) {
        m2.j("MicroMsg.BaseCreateDownloadTask", "onDownloadResultWithCode errMsg = %d, mimeType = %s, filePath = %s, statusCode = %d, dataLength = %d", Integer.valueOf(i16), str, str2, Integer.valueOf(i17), Long.valueOf(j16));
        if (!x8.K0(this.f378381b)) {
            String str3 = w1.D(this.f378382c, new r6(z7.a(str2)), this.f378381b, null).f225938b;
            if (!"ok".equals(str3)) {
                if (c.b(this.f378384e, this.f378382c, this.f378383d)) {
                    return;
                }
                this.f378384e.e(this.f378382c, this.f378383d, str3, 603300);
                return;
            }
            m2.j("MicroMsg.BaseCreateDownloadTask", "onDownloadResultWithCode filePath %s", this.f378381b);
            HashMap map2 = new HashMap();
            map2.put("downloadTaskId", this.f378383d);
            map2.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.f378381b);
            map2.put("dataLength", Long.valueOf(j16));
            map2.put("statusCode", Integer.valueOf(i17));
            map2.put("state", oa.b.SUCCESS);
            JSONObject jSONObject = this.f378380a;
            if (jSONObject != null) {
                map2.put("header", jSONObject);
            }
            if (map != null && map.size() > 0) {
                map2.put(Scopes.PROFILE, map);
            }
            String string = new JSONObject(map2).toString();
            b bVar = new b();
            bVar.p(this.f378382c);
            bVar.r(string);
            bVar.n(this.f378384e.f378387f.a(this.f378383d));
            this.f378384e.f378387f.b(this.f378383d);
            return;
        }
        c cVar = this.f378384e;
        l lVar = this.f378382c;
        cVar.getClass();
        String strA = g.a(str);
        if (x8.K0(strA) && MimeTypes.AUDIO_MP4.equals(str)) {
            strA = "mp4";
        }
        e0 e0Var = new e0();
        i1 i1VarCreateTempFileFrom = lVar.getFileSystem().createTempFileFrom(new r6(z7.a(str2)), strA, true, e0Var);
        String str4 = i1VarCreateTempFileFrom != i1.OK ? null : (String) e0Var.f443487a;
        if (str4 == null) {
            if (c.b(this.f378384e, this.f378382c, this.f378383d)) {
                return;
            }
            this.f378384e.e(this.f378382c, this.f378383d, i1VarCreateTempFileFrom == i1.ERR_EXCEED_DIRECTORY_MAX_SIZE ? "temp file size exceed limit" : "download fail save file fail", 603300);
            return;
        }
        m2.j("MicroMsg.BaseCreateDownloadTask", "onDownloadResultWithCode localId %s", str4);
        HashMap map3 = new HashMap();
        map3.put("downloadTaskId", this.f378383d);
        map3.put("tempFilePath", str4);
        map3.put("dataLength", Long.valueOf(j16));
        map3.put("statusCode", Integer.valueOf(i17));
        map3.put("state", oa.b.SUCCESS);
        JSONObject jSONObject2 = this.f378380a;
        if (jSONObject2 != null) {
            map3.put("header", jSONObject2);
        }
        if (map != null && map.size() > 0) {
            map3.put(Scopes.PROFILE, map);
        }
        String string2 = new JSONObject(map3).toString();
        b bVar2 = new b();
        bVar2.p(this.f378382c);
        bVar2.r(string2);
        bVar2.n(this.f378384e.f378387f.a(this.f378383d));
        this.f378384e.f378387f.b(this.f378383d);
    }

    @Override // ia1.d
    public void d(int i16, String str, int i17) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        String str2 = this.f378383d;
        m2.j("MicroMsg.BaseCreateDownloadTask", "onDownloadError downloadTaskId=%s,errMsg=%d,error=%s,errno=%d", str2, numValueOf, str, numValueOf2);
        c cVar = this.f378384e;
        l lVar = this.f378382c;
        if (c.b(cVar, lVar, str2)) {
            return;
        }
        cVar.e(lVar, str2, str, i17);
    }
}
