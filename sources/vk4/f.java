package vk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class f {
    public static boolean a(e eVar) {
        String str = (String) ((HashMap) eVar.f383994b).get("Content-Type");
        if (str == null) {
            Map map = eVar.f383994b;
            str = (String) ((HashMap) map).get("Content-type");
            if (str == null && (str = (String) ((HashMap) map).get("content-type")) == null) {
                return false;
            }
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.startsWith("image/") || lowerCase.startsWith("video/") || lowerCase.startsWith("audio/");
    }

    public static void b(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e16) {
                m2.o("MicroMsg.RequestUtil", "", e16);
            } catch (Exception e17) {
                m2.o("MicroMsg.RequestUtil", "", e17);
            }
        }
    }

    public static byte[] c(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        while (true) {
            try {
                try {
                    int i16 = inputStream.read(bArr, 0, 16384);
                    if (i16 == -1) {
                        byteArrayOutputStream.flush();
                        x8.v1(inputStream);
                        return byteArrayOutputStream.toByteArray();
                    }
                    byteArrayOutputStream.write(bArr, 0, i16);
                } catch (Exception e16) {
                    m2.e("MicroMsg.RequestUtil", "convertStreamToBytes: " + e16, null);
                    x8.v1(inputStream);
                    return null;
                }
            } catch (Throwable th6) {
                x8.v1(inputStream);
                throw th6;
            }
        }
    }

    public static String d(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader, 512);
        StringBuilder sb6 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        b(inputStreamReader);
                        b(bufferedReader);
                        return sb6.toString();
                    }
                    sb6.append(line + "\n");
                } catch (IOException e16) {
                    m2.o("MicroMsg.RequestUtil", "", e16);
                    return null;
                } catch (Exception e17) {
                    m2.o("MicroMsg.RequestUtil", "", e17);
                    return null;
                }
            } finally {
                b(inputStreamReader);
                b(bufferedReader);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static vk4.e e(java.lang.String r6, java.util.Map r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vk4.f.e(java.lang.String, java.util.Map, java.lang.String):vk4.e");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static vk4.e f(java.lang.String r7, java.util.Map r8, java.lang.String r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vk4.f.f(java.lang.String, java.util.Map, java.lang.String):vk4.e");
    }

    public static void g(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if ((key instanceof String) && (value instanceof Map)) {
                Map map2 = (Map) value;
                g(map2);
                map.put(key, new JSONObject(map2));
            }
        }
    }

    public static InputStream h(String str, InputStream inputStream) {
        if (str == null || "identity".equalsIgnoreCase(str)) {
            return inputStream;
        }
        if ("gzip".equalsIgnoreCase(str)) {
            return new GZIPInputStream(inputStream);
        }
        if ("deflate".equalsIgnoreCase(str)) {
            return new InflaterInputStream(inputStream, new Inflater(false), 512);
        }
        throw new RuntimeException("unsupported content-encoding: ".concat(str));
    }
}
