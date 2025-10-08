package on5;

import com.tencent.mapsdk.internal.rv;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import nn5.c;
import nn5.d;
import nn5.e;
import nn5.g;
import nn5.h;
import nn5.i;
import nn5.j;
import nn5.k;

/* loaded from: classes11.dex */
public class a implements b {

    /* renamed from: c, reason: collision with root package name */
    public static /* synthetic */ int[] f321153c;

    /* renamed from: a, reason: collision with root package name */
    public final nn5.a f321154a;

    /* renamed from: b, reason: collision with root package name */
    public final kn5.b f321155b;

    public a(kn5.b bVar, nn5.a aVar) {
        this.f321155b = bVar;
        this.f321154a = aVar;
    }

    public final void a(c cVar, i iVar) throws NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        kn5.b bVar = this.f321155b;
        bVar.getClass();
        cVar.d("oauth_timestamp", String.valueOf(Long.valueOf(Long.valueOf(System.currentTimeMillis()).longValue() / 1000)));
        bVar.getClass();
        cVar.d("oauth_nonce", String.valueOf(Long.valueOf(Long.valueOf(System.currentTimeMillis()).longValue() / 1000).longValue() + Integer.valueOf(new Random().nextInt()).intValue()));
        nn5.a aVar = this.f321154a;
        cVar.d("oauth_consumer_key", aVar.f312910a);
        bVar.getClass();
        cVar.d("oauth_signature_method", "HMAC-SHA1");
        cVar.d("oauth_version", "1.0");
        aVar.getClass();
        aVar.a("generating signature...");
        bVar.getClass();
        pn5.c.b(cVar, "Cannot extract base string from null object");
        Map map = cVar.f312914g;
        if (map == null || ((HashMap) map).size() <= 0) {
            throw new ln5.c(cVar);
        }
        String strB = pn5.b.b(cVar.f312919b.name());
        String str = cVar.f312918a;
        String str2 = "";
        String strB2 = pn5.b.b(str.replaceAll("\\?.*", "").replace("\\:\\d{4}", ""));
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList();
            String query = new URL(str).getQuery();
            if (query != null && query.length() > 0) {
                String[] strArrSplit = query.split("&");
                int length = strArrSplit.length;
                char c16 = 0;
                int i16 = 0;
                while (i16 < length) {
                    String[] strArrSplit2 = strArrSplit[i16].split("=");
                    arrayList2.add(new d(pn5.b.a(strArrSplit2[c16]), strArrSplit2.length > 1 ? pn5.b.a(strArrSplit2[1]) : ""));
                    i16++;
                    c16 = 0;
                }
            }
            arrayList2.addAll(cVar.f312920c.f312917a);
            arrayList.addAll(arrayList2);
            arrayList.addAll(cVar.f312921d.f312917a);
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                arrayList3.add(new d((String) entry.getKey(), (String) entry.getValue()));
            }
            arrayList.addAll(arrayList3);
            e eVar = new e(arrayList);
            Collections.sort(eVar.f312917a);
            String str3 = String.format("%s&%s&%s", strB, strB2, pn5.b.b(eVar.a()));
            String str4 = aVar.f312911b;
            String str5 = iVar.f312930e;
            try {
                pn5.c.a(str3, "Base string cant be null or empty string");
                pn5.c.a(str4, "Api secret cant be null or empty string");
                SecretKeySpec secretKeySpec = new SecretKeySpec((String.valueOf(pn5.b.b(str4)) + '&' + pn5.b.b(str5)).getBytes(rv.f32703b), "HmacSHA1");
                Mac mac = Mac.getInstance("HmacSHA1");
                mac.init(secretKeySpec);
                String strReplace = new String(pn5.a.b(mac.doFinal(str3.getBytes(rv.f32703b)), true)).replace(APLogFileUtil.SEPARATOR_LINE, "");
                aVar.a("base string is: ".concat(str3));
                aVar.a("signature is: " + strReplace);
                cVar.d("oauth_signature", strReplace);
                StringBuilder sb6 = new StringBuilder("appended additional OAuth parameters: ");
                if (map != null) {
                    HashMap map2 = (HashMap) map;
                    if (map2.isEmpty()) {
                        str2 = "{}";
                    } else {
                        StringBuilder sb7 = new StringBuilder();
                        for (Map.Entry entry2 : map2.entrySet()) {
                            sb7.append(String.format(", %s -> %s ", entry2.getKey().toString(), entry2.getValue().toString()));
                        }
                        str2 = "{" + sb7.substring(1) + "}";
                    }
                }
                sb6.append(str2);
                aVar.a(sb6.toString());
            } catch (Exception e16) {
                throw new ln5.d(str3, e16);
            }
        } catch (MalformedURLException e17) {
            throw new ln5.b("Malformed URL", e17);
        }
    }

    public final void b(c cVar) {
        int[] iArr = f321153c;
        if (iArr == null) {
            iArr = new int[h.valuesCustom().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f321153c = iArr;
        }
        nn5.a aVar = this.f321154a;
        aVar.getClass();
        int i16 = iArr[0];
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            aVar.a("using Querystring signature");
            for (Map.Entry entry : ((HashMap) cVar.f312914g).entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                ((ArrayList) cVar.f312920c.f312917a).add(new d(str, str2));
            }
            return;
        }
        aVar.a("using Http Header signature");
        this.f321155b.getClass();
        pn5.c.b(cVar, "Cannot extract a header from a null object");
        Map map = cVar.f312914g;
        if (map == null || ((HashMap) map).size() <= 0) {
            throw new ln5.c(cVar);
        }
        HashMap map2 = (HashMap) cVar.f312914g;
        StringBuffer stringBuffer = new StringBuffer(map2.size() * 20);
        stringBuffer.append("OAuth ");
        for (String str3 : map2.keySet()) {
            if (stringBuffer.length() > 6) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(String.format("%s=\"%s\"", str3, pn5.b.b((String) map2.get(str3))));
        }
        ((HashMap) cVar.f312922e).put("Authorization", stringBuffer.toString());
    }

    public i c(i iVar, k kVar) throws NoSuchAlgorithmException, InvalidKeyException, IOException {
        this.f321155b.getClass();
        this.f321154a.getClass();
        c cVar = new c(j.POST, "https://api.twitter.com/oauth/access_token");
        cVar.d("oauth_token", iVar.f312929d);
        cVar.d("oauth_verifier", kVar.f312935a);
        iVar.toString();
        a(cVar, iVar);
        b(cVar);
        g gVarC = cVar.c();
        mn5.a aVar = new mn5.a();
        String strA = gVarC.a();
        pn5.c.a(strA, "Response body is incorrect. Can't extract a token from an empty string");
        return new i(aVar.a(strA, mn5.a.f306015a), aVar.a(strA, mn5.a.f306016b), strA);
    }

    public i d() throws NoSuchAlgorithmException, InvalidKeyException, IOException {
        this.f321155b.getClass();
        nn5.a aVar = this.f321154a;
        aVar.getClass();
        c cVar = new c(j.POST, "https://api.twitter.com/oauth/request_token");
        cVar.d("oauth_callback", aVar.f312912c);
        a(cVar, nn5.b.f312913a);
        b(cVar);
        String strA = cVar.c().a();
        mn5.a aVar2 = new mn5.a();
        pn5.c.a(strA, "Response body is incorrect. Can't extract a token from an empty string");
        return new i(aVar2.a(strA, mn5.a.f306015a), aVar2.a(strA, mn5.a.f306016b), strA);
    }
}
