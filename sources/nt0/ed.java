package nt0;

import android.content.Context;
import com.tencent.mm.pointers.PInt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class ed implements com.tencent.mm.sdk.platformtools.k9 {

    /* renamed from: b */
    public static final ed f314204b = new xc();

    /* renamed from: a */
    public Map f314205a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Context context, String str, dd ddVar) throws Throwable {
        Throwable th6;
        InputStream inputStream;
        Throwable e16;
        InputStream inputStream2;
        InputStream inputStreamOpen;
        StringWriter stringWriter;
        char[] cArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InputStream inputStream3 = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                stringWriter = new StringWriter();
                try {
                    cArr = new char[1024];
                } catch (IOException e17) {
                    e16 = e17;
                    inputStream3 = stringWriter;
                    InputStream inputStream4 = inputStream3;
                    inputStream3 = inputStreamOpen;
                    inputStream = inputStream4;
                    try {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", e16, "#loadDefTable fail, %s", str);
                        com.tencent.mm.vfs.e8.c(inputStream3);
                        inputStream2 = inputStream;
                        com.tencent.mm.vfs.e8.c(inputStream2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table path:%s spent %s(ms)", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    } catch (Throwable th7) {
                        th6 = th7;
                        com.tencent.mm.vfs.e8.c(inputStream3);
                        com.tencent.mm.vfs.e8.c(inputStream);
                        throw th6;
                    }
                } catch (JSONException e18) {
                    e16 = e18;
                    inputStream3 = stringWriter;
                    InputStream inputStream42 = inputStream3;
                    inputStream3 = inputStreamOpen;
                    inputStream = inputStream42;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", e16, "#loadDefTable fail, %s", str);
                    com.tencent.mm.vfs.e8.c(inputStream3);
                    inputStream2 = inputStream;
                    com.tencent.mm.vfs.e8.c(inputStream2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table path:%s spent %s(ms)", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable th8) {
                    th6 = th8;
                    inputStream3 = stringWriter;
                    InputStream inputStream5 = inputStream3;
                    inputStream3 = inputStreamOpen;
                    inputStream = inputStream5;
                    com.tencent.mm.vfs.e8.c(inputStream3);
                    com.tencent.mm.vfs.e8.c(inputStream);
                    throw th6;
                }
            } catch (IOException e19) {
                e16 = e19;
            } catch (JSONException e26) {
                e16 = e26;
            } catch (Throwable th9) {
                th6 = th9;
            }
        } catch (IOException e27) {
            e = e27;
            e16 = e;
            inputStream = null;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", e16, "#loadDefTable fail, %s", str);
            com.tencent.mm.vfs.e8.c(inputStream3);
            inputStream2 = inputStream;
            com.tencent.mm.vfs.e8.c(inputStream2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table path:%s spent %s(ms)", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (JSONException e28) {
            e = e28;
            e16 = e;
            inputStream = null;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", e16, "#loadDefTable fail, %s", str);
            com.tencent.mm.vfs.e8.c(inputStream3);
            inputStream2 = inputStream;
            com.tencent.mm.vfs.e8.c(inputStream2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table path:%s spent %s(ms)", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th10) {
            th6 = th10;
            inputStream = null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, StandardCharsets.UTF_8));
            while (true) {
                int i16 = bufferedReader.read(cArr);
                if (i16 == -1) {
                    break;
                } else {
                    stringWriter.write(cArr, 0, i16);
                }
            }
            inputStreamOpen.close();
            ddVar.a(new JSONObject(stringWriter.toString()));
            com.tencent.mm.vfs.e8.c(inputStreamOpen);
            inputStream2 = stringWriter;
            com.tencent.mm.vfs.e8.c(inputStream2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table path:%s spent %s(ms)", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th11) {
            inputStreamOpen.close();
            throw th11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(Context context, int i16, dd ddVar) throws Throwable {
        Throwable th6;
        InputStream inputStream;
        Throwable e16;
        InputStream inputStream2;
        InputStream inputStreamOpenRawResource;
        StringWriter stringWriter;
        char[] cArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InputStream inputStream3 = null;
        try {
            inputStreamOpenRawResource = context.getResources().openRawResource(i16);
            try {
                stringWriter = new StringWriter();
                try {
                    cArr = new char[1024];
                } catch (IOException e17) {
                    e16 = e17;
                    inputStream3 = stringWriter;
                    InputStream inputStream4 = inputStream3;
                    inputStream3 = inputStreamOpenRawResource;
                    inputStream = inputStream4;
                    try {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", e16, "#loadDefTable fail, %s", Integer.valueOf(i16));
                        com.tencent.mm.vfs.e8.c(inputStream3);
                        inputStream2 = inputStream;
                        com.tencent.mm.vfs.e8.c(inputStream2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table %s spent %s(ms)", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    } catch (Throwable th7) {
                        th6 = th7;
                        com.tencent.mm.vfs.e8.c(inputStream3);
                        com.tencent.mm.vfs.e8.c(inputStream);
                        throw th6;
                    }
                } catch (JSONException e18) {
                    e16 = e18;
                    inputStream3 = stringWriter;
                    InputStream inputStream42 = inputStream3;
                    inputStream3 = inputStreamOpenRawResource;
                    inputStream = inputStream42;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", e16, "#loadDefTable fail, %s", Integer.valueOf(i16));
                    com.tencent.mm.vfs.e8.c(inputStream3);
                    inputStream2 = inputStream;
                    com.tencent.mm.vfs.e8.c(inputStream2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table %s spent %s(ms)", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable th8) {
                    th6 = th8;
                    inputStream3 = stringWriter;
                    InputStream inputStream5 = inputStream3;
                    inputStream3 = inputStreamOpenRawResource;
                    inputStream = inputStream5;
                    com.tencent.mm.vfs.e8.c(inputStream3);
                    com.tencent.mm.vfs.e8.c(inputStream);
                    throw th6;
                }
            } catch (IOException e19) {
                e16 = e19;
            } catch (JSONException e26) {
                e16 = e26;
            } catch (Throwable th9) {
                th6 = th9;
            }
        } catch (IOException e27) {
            e = e27;
            e16 = e;
            inputStream = null;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", e16, "#loadDefTable fail, %s", Integer.valueOf(i16));
            com.tencent.mm.vfs.e8.c(inputStream3);
            inputStream2 = inputStream;
            com.tencent.mm.vfs.e8.c(inputStream2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table %s spent %s(ms)", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (JSONException e28) {
            e = e28;
            e16 = e;
            inputStream = null;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.XAgreementSettings", e16, "#loadDefTable fail, %s", Integer.valueOf(i16));
            com.tencent.mm.vfs.e8.c(inputStream3);
            inputStream2 = inputStream;
            com.tencent.mm.vfs.e8.c(inputStream2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table %s spent %s(ms)", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th10) {
            th6 = th10;
            inputStream = null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, StandardCharsets.UTF_8));
            while (true) {
                int i17 = bufferedReader.read(cArr);
                if (i17 == -1) {
                    break;
                } else {
                    stringWriter.write(cArr, 0, i17);
                }
            }
            inputStreamOpenRawResource.close();
            ddVar.a(new JSONObject(stringWriter.toString()));
            com.tencent.mm.vfs.e8.c(inputStreamOpenRawResource);
            inputStream2 = stringWriter;
            com.tencent.mm.vfs.e8.c(inputStream2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "Load default res table %s spent %s(ms)", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th11) {
            inputStreamOpenRawResource.close();
            throw th11;
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.k9
    /* renamed from: d */
    public abstract String a(String str, PInt pInt);
}
