package vc;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public class l {

    /* renamed from: a */
    public final p f380918a;

    /* renamed from: b */
    public final k f380919b;

    /* renamed from: c */
    public final f f380920c;

    /* renamed from: d */
    public final m f380921d;

    /* renamed from: e */
    public final ConcurrentHashMap f380922e = new ConcurrentHashMap();

    /* renamed from: f */
    public final ConcurrentHashMap f380923f = new ConcurrentHashMap();

    /* renamed from: g */
    public final ConcurrentHashMap f380924g = new ConcurrentHashMap();

    public l(p pVar) {
        new AtomicInteger(1);
        this.f380918a = pVar;
        k kVar = new k(this);
        this.f380919b = kVar;
        this.f380920c = new f(pVar);
        this.f380921d = new n(this);
        pVar.addJavascriptInterface(new o(kVar), "_luggageBridgeNative");
    }

    public void a() throws Throwable {
        p pVar = this.f380918a;
        char[] cArr = new char[4096];
        StringWriter stringWriter = new StringWriter();
        InputStreamReader inputStreamReader = null;
        try {
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(pVar.getContext().getAssets().open("LuggageBridge.js"));
                while (true) {
                    try {
                        int i16 = inputStreamReader2.read(cArr);
                        if (-1 != i16) {
                            stringWriter.write(cArr, 0, i16);
                        } else {
                            try {
                                break;
                            } catch (Exception e16) {
                                m2.e("LuggageBridge", "injectJavascript: close error, %s", e16);
                            }
                        }
                    } catch (Exception e17) {
                        e = e17;
                        inputStreamReader = inputStreamReader2;
                        m2.e("LuggageBridge", "injectJavascript: read error, %s", e);
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                                return;
                            } catch (Exception e18) {
                                m2.e("LuggageBridge", "injectJavascript: close error, %s", e18);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStreamReader = inputStreamReader2;
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (Exception e19) {
                                m2.e("LuggageBridge", "injectJavascript: close error, %s", e19);
                            }
                        }
                        throw th;
                    }
                }
                inputStreamReader2.close();
                pVar.evaluateJavascript(stringWriter.toString(), null);
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e26) {
            e = e26;
        }
    }
}
