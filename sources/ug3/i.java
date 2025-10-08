package ug3;

import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.message.BasicNameValuePair;
import tq4.lf;

/* loaded from: classes11.dex */
public class i extends q {

    /* renamed from: f, reason: collision with root package name */
    public static final String f372885f;

    /* renamed from: a, reason: collision with root package name */
    public HttpClient f372886a = null;

    /* renamed from: b, reason: collision with root package name */
    public HttpRequestBase f372887b = null;

    /* renamed from: c, reason: collision with root package name */
    public HttpResponse f372888c = null;

    /* renamed from: d, reason: collision with root package name */
    public int f372889d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f372890e = false;

    static {
        StringBuilder sb6 = new StringBuilder("weixin/");
        int i16 = lf.f366620a;
        sb6.append(vn.q.f384892a);
        sb6.append("/0x");
        sb6.append(Integer.toHexString(lf.f366626g));
        f372885f = sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x026e A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011e A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0132 A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0146 A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0154 A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0169 A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c5 A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0235 A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x025b A[Catch: all -> 0x00db, OutOfMemoryError -> 0x02d5, Exception -> 0x02d7, FileNotFoundException -> 0x0334, IllegalStateException -> 0x034a, ClientProtocolException -> 0x0360, UnknownHostException -> 0x0376, UnsupportedEncodingException -> 0x038c, TRY_LEAVE, TryCatch #4 {Exception -> 0x02d7, blocks: (B:35:0x00f5, B:37:0x00fd, B:38:0x0102, B:40:0x011e, B:42:0x012a, B:44:0x0132, B:46:0x013e, B:48:0x0146, B:51:0x0154, B:53:0x015c, B:58:0x0169, B:60:0x0171, B:62:0x017d, B:64:0x0183, B:66:0x0190, B:71:0x01a6, B:73:0x01b5, B:75:0x01bd, B:77:0x01c5, B:79:0x01d4, B:81:0x01e3, B:83:0x01f6, B:84:0x020f, B:86:0x023a, B:87:0x023e, B:89:0x0242, B:91:0x0248, B:92:0x0257, B:94:0x025b, B:100:0x026e, B:116:0x02a7, B:117:0x02b3, B:119:0x02c1, B:120:0x02c4, B:80:0x01dd, B:85:0x0235), top: B:191:0x00f5 }] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.lang.String, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.lang.String, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ug3.o b(java.lang.String r25, java.lang.String r26, ug3.n r27, ug3.m r28) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ug3.i.b(java.lang.String, java.lang.String, ug3.n, ug3.m):ug3.o");
    }

    public final void c(n nVar, HttpRequestBase httpRequestBase) {
        if (nVar.f372902b == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Map map = nVar.f372902b;
        for (String str : map.keySet()) {
            arrayList.add(new BasicNameValuePair(str, (String) map.get(str)));
        }
        ((HttpPost) httpRequestBase).setEntity(new UrlEncodedFormEntity(arrayList, ProtocolPackage.ServerEncoding));
    }
}
