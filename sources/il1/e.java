package il1;

import android.content.Context;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.network.h2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.b0;
import vk4.w;
import wk5.n0;
import zc1.o0;

/* loaded from: classes6.dex */
public final class e implements aj4.a {

    /* renamed from: a */
    public final HashMap f270812a = new HashMap();

    /* renamed from: b */
    public final /* synthetic */ jl1.d f270813b;

    /* renamed from: c */
    public final /* synthetic */ jl1.b f270814c;

    /* renamed from: d */
    public final /* synthetic */ String f270815d;

    /* renamed from: e */
    public final /* synthetic */ long f270816e;

    /* renamed from: f */
    public final /* synthetic */ String f270817f;

    /* renamed from: g */
    public final /* synthetic */ String f270818g;

    public e(jl1.d dVar, jl1.b bVar, String str, long j16, String str2, String str3) {
        this.f270813b = dVar;
        this.f270814c = bVar;
        this.f270815d = str;
        this.f270816e = j16;
        this.f270817f = str2;
        this.f270818g = str3;
    }

    @Override // aj4.a
    public int a(h2 connection, CronetLogic.ResponseHeader responseHeader, int i16, String str) {
        o.g(connection, "connection");
        m2.j("MicroMsg.WebPrefetcherHttpDownloader", "downloadUrl onCronetReceiveHeader statusCode: " + i16 + ", session: " + this.f270816e, null);
        HashMap map = this.f270812a;
        if ((i16 == 200 || i16 == 304 || i16 == 301 || i16 == 302) && map.isEmpty()) {
            e(connection, i16, map);
        }
        jl1.b bVar = this.f270814c;
        if (bVar.b(connection, i16, map)) {
            return 0;
        }
        bVar.a(connection, new jl1.e(this.f270818g, false, map));
        return -99;
    }

    @Override // aj4.a
    public void b(h2 connection, String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
        o.g(connection, "connection");
    }

    @Override // aj4.a
    public void c(h2 connection, String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
        o.g(connection, "connection");
        StringBuilder sb6 = new StringBuilder("downloadUrl onCronetTaskCompleted statusCode: %s, session: %s, fileSize:");
        String str3 = this.f270815d;
        sb6.append(w6.l(str3));
        String string = sb6.toString();
        Object[] objArr = new Object[2];
        objArr[0] = cronetTaskResult != null ? Integer.valueOf(cronetTaskResult.statusCode) : null;
        objArr[1] = Long.valueOf(this.f270816e);
        m2.j("MicroMsg.WebPrefetcherHttpDownloader", string, objArr);
        jl1.b bVar = this.f270814c;
        String str4 = this.f270818g;
        String str5 = this.f270817f;
        HashMap map = this.f270812a;
        if (cronetTaskResult != null) {
            int i16 = cronetTaskResult.statusCode;
            if (i16 != 200) {
                if (i16 == 301 || i16 == 302) {
                    if (map.isEmpty()) {
                        e(connection, cronetTaskResult.statusCode, map);
                    }
                    bVar.b(connection, cronetTaskResult.statusCode, map);
                }
            } else if (w6.y(str3, str5, true)) {
                m2.j("MicroMsg.WebPrefetcherHttpDownloader", "downloadUrl save file success:" + str4 + " to " + str5 + " fileSize:" + w6.l(str5), null);
            } else {
                m2.e("MicroMsg.WebPrefetcherHttpDownloader", "downloadUrl save file failed:" + str4 + " to " + str3, null);
            }
        }
        r6 r6Var = new r6(str3);
        if (r6Var.m()) {
            r6Var.l();
        }
        boolean zK = w6.k(str5);
        jl1.e eVar = new jl1.e(str4, zK, map);
        if (zK) {
            if (!(str5 == null || str5.length() == 0)) {
                eVar.f280865c = new r6(str5);
            }
        }
        bVar.a(connection, eVar);
    }

    @Override // aj4.a
    public void d(h2 connection) {
        o.g(connection, "connection");
        jl1.d dVar = this.f270813b;
        if (dVar.f280859b.m()) {
            if (!n0.K(dVar.f280862e)) {
                connection.e("x-wx-if-none-match", dVar.f280862e);
            }
            if (!n0.K(dVar.f280861d)) {
                connection.e("if-none-match", dVar.f280861d);
            }
        }
        Context context = a3.f181960a;
        String strA = w.f384093f.a();
        p2 p2Var = p2.f89035a;
        connection.e("User-Agent", o0.a(context, strA, (w) ((n) p2.f89039e).getValue()));
        connection.f67890f = 10000;
        connection.f67889e = 3000;
        this.f270814c.c(connection);
    }

    public final void e(h2 h2Var, int i16, HashMap map) {
        synchronized (h2Var) {
            Map map2 = h2Var.f67902r;
            o.f(map2, "getHeaderFields(...)");
            for (Map.Entry entry : map2.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (!o.b(str, "status")) {
                    o.d(str);
                    Locale locale = Locale.getDefault();
                    o.f(locale, "getDefault(...)");
                    String lowerCase = str.toLowerCase(locale);
                    o.f(lowerCase, "toLowerCase(...)");
                    o.d(list);
                    map.put(lowerCase, list);
                }
            }
            if (i16 == 304) {
                map.put("status", b0.c("200"));
            } else {
                map.put("status", b0.c(String.valueOf(i16)));
            }
        }
    }
}
