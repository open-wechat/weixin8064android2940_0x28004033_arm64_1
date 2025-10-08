package s;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Map;
import l.t;
import l.w;

/* loaded from: classes11.dex */
public abstract class c extends mb5.d {

    /* renamed from: b, reason: collision with root package name */
    public final int f351238b;

    /* renamed from: c, reason: collision with root package name */
    public final l.e f351239c;

    public c(int i16) {
        this.f351238b = i16;
        this.f351239c = new l.e(h(), i16);
    }

    @Override // l.p
    public l.e a() {
        return this.f351239c;
    }

    @Override // l.p
    public kb5.f b(w wVar) throws Throwable {
        BufferedReader bufferedReader;
        String strF;
        if (wVar == null) {
            throw new IllegalArgumentException("lookupParams".concat(" can not be null"));
        }
        String str = wVar.f294834o;
        int i16 = wVar.f294822c;
        String str2 = wVar.f294823d;
        n nVar = (n) wVar.f294824e;
        mb5.a aVar = new mb5.a();
        aVar.f303804q = wVar.f294832m;
        aVar.f303806s = wVar.f294831l;
        aVar.f303807t = wVar.f294833n;
        aVar.f309755g = SystemClock.elapsedRealtime();
        if (d(wVar, aVar)) {
            aVar.h();
            return new kb5.f(aVar.f309752d, aVar);
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                strF = f(str2, str, nVar);
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = null;
            }
        } catch (Exception e16) {
            e = e16;
        }
        if (TextUtils.isEmpty(strF)) {
            aVar.f303799i = 1007;
            kb5.f fVar = new kb5.f(aVar.f309752d, aVar);
            aVar.h();
            return fVar;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strF).openConnection();
            httpURLConnection.setConnectTimeout(i16);
            httpURLConnection.setReadTimeout(i16);
            bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), rv.f32703b));
            String str3 = "";
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        str3 = str3 + (line + '\n');
                    } catch (Exception e17) {
                        e = e17;
                        if (!(e instanceof SocketTimeoutException)) {
                            aVar.f303799i = 31002;
                        }
                        aVar.f303800m = e.getMessage();
                        aVar.f309753e = true;
                        throw e;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    c.a.g(bufferedReader);
                    aVar.h();
                    throw th;
                }
            }
            String strSubstring = str3.length() > 0 ? str3.substring(0, str3.length() - 2) : "";
            bufferedReader.close();
            int responseCode = httpURLConnection.getResponseCode();
            aVar.f303808u = responseCode;
            j jVar = this.f303818a;
            if (responseCode == 401) {
                try {
                    jVar.a(str);
                } catch (Exception e18) {
                    e = e18;
                    bufferedReader2 = bufferedReader;
                    g.b.a(3, e, i() + "lookup failed", new Object[0]);
                    bufferedReader = bufferedReader2;
                    c.a.g(bufferedReader);
                    aVar.h();
                    return new kb5.f(c.a.o(aVar.f309752d, wVar), aVar);
                }
            }
            String strE = e(strSubstring, nVar.f351257c);
            g.b.b(i() + "lookup byUrl: %s, rsp:[%s]", strF, strE);
            if (TextUtils.isEmpty(strE)) {
                aVar.f309753e = true;
                aVar.f303799i = 41001;
            }
            t.a aVarA = t.b.a(this.f351238b, strE);
            String str4 = i() + "lookup response: ====> %s";
            Object[] objArr = new Object[1];
            String string = aVarA.toString();
            Map map = aVarA.f360028c;
            objArr[0] = string;
            g.b.b(str4, objArr);
            if (aVarA == t.a.f360024d) {
                aVar.f309753e = true;
                aVar.f303799i = 41002;
                if (aVar.f303808u == 200) {
                    jVar.a(str);
                }
                kb5.f fVar2 = new kb5.f(aVar.f309752d, aVar);
                c.a.g(bufferedReader);
                aVar.h();
                return fVar2;
            }
            aVar.f303801n = aVarA.f360026a;
            aVar.f303802o = map;
            String[] strArr = aVarA.f360027b;
            aVar.f309752d = strArr;
            if (strArr.length != 0) {
                jVar.b(wVar, aVarA);
                aVar.f303799i = 0;
                aVar.f303803p = aVar.i(map);
                c.a.g(bufferedReader);
                aVar.h();
                return new kb5.f(c.a.o(aVar.f309752d, wVar), aVar);
            }
            g.b.b(i() + "receive success, but no record", new Object[0]);
            aVar.f309753e = true;
            aVar.f303799i = 3;
            if (aVar.f303808u == 200) {
                jVar.a(str);
            }
            kb5.f fVar3 = new kb5.f(aVar.f309752d, aVar);
            c.a.g(bufferedReader);
            aVar.h();
            return fVar3;
        } catch (Exception e19) {
            e = e19;
        }
    }

    @Override // l.p
    public l.n c(t tVar) {
        return new b(this, tVar, this, null);
    }

    public abstract String e(String str, String str2);

    public abstract String f(String str, String str2, n nVar);

    public abstract SocketAddress g(String str, int i16);

    public abstract String h();

    public abstract String i();
}
