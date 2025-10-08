package ib;

import android.text.TextUtils;
import com.tencent.midas.api.request.APMidasDirectRequest;
import com.tencent.midas.data.APPluginDataInterface;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: b, reason: collision with root package name */
    public static g f269055b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f269056a = new HashMap();

    public void a(String str, j jVar) {
        if (TextUtils.isEmpty(APPluginDataInterface.singleton().getOfferId())) {
            return;
        }
        jb.b bVar = new jb.b();
        bVar.f269048e = new jb.a(d.a(), jVar, this.f269056a, "datareport");
        if (str.equals("") || TextUtils.isEmpty(APPluginDataInterface.singleton().getOfferId())) {
            return;
        }
        b bVar2 = bVar.f269047d;
        bVar2.f269043g.clear();
        bVar2.f269043g.put(str, "");
        bVar.start();
    }

    public void b(APMidasDirectRequest aPMidasDirectRequest, String str, j jVar) {
        jb.d dVar = new jb.d(aPMidasDirectRequest);
        dVar.f269048e = new jb.c(d.a(), jVar, this.f269056a, "directdatareport");
        String str2 = aPMidasDirectRequest.offerId;
        if (str.equals("") || TextUtils.isEmpty(str2)) {
            return;
        }
        b bVar = dVar.f269047d;
        bVar.f269043g.clear();
        bVar.f269043g.put("offer_id", str2);
        bVar.f269043g.put(str, "");
        dVar.start();
    }
}
