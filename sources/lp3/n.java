package lp3;

import com.tencent.mm.app.z2;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import rg0.j1;

/* loaded from: classes10.dex */
public class n {

    /* renamed from: f, reason: collision with root package name */
    public static m f299127f;

    /* renamed from: g, reason: collision with root package name */
    public static n f299128g;

    /* renamed from: b, reason: collision with root package name */
    public String f299130b;

    /* renamed from: c, reason: collision with root package name */
    public String f299131c;

    /* renamed from: d, reason: collision with root package name */
    public String f299132d;

    /* renamed from: a, reason: collision with root package name */
    public boolean f299129a = false;

    /* renamed from: e, reason: collision with root package name */
    public int f299133e = 0;

    public static n a() {
        if (f299128g == null) {
            f299128g = new n();
        }
        return f299128g;
    }

    public final int b(String str, int i16) {
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length == 2 && strArrSplit[0].length() == 2) {
            try {
                return Integer.parseInt(strArrSplit[0], 10);
            } catch (Exception unused) {
                m2.j("MicroMsg.FixToolsUplogModel", "parse int %s failed", strArrSplit[0]);
            }
        } else {
            m2.j("MicroMsg.FixToolsUplogModel", "hour to int %s failed", str);
        }
        return i16;
    }

    public void c(m mVar, String str, String str2, String str3, String str4, String str5) {
        f299127f = mVar;
        m2.j("MicroMsg.FixToolsUplogModel", "startUplog, date:%s, isUploading:%b, beginHour: %s, endHour: %s", str, Boolean.valueOf(this.f299129a), str2, str3);
        if (this.f299129a) {
            return;
        }
        this.f299129a = true;
        int iH = j1.a() ? j1.b().h() : 0;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = (((System.currentTimeMillis() / 86400000) * 86400000) + 57600000) - 1;
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append("000000");
        String string = stringBuffer.toString();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            jCurrentTimeMillis2 = simpleDateFormat.parse(string).getTime();
        } catch (ParseException unused) {
            m2.e("MicroMsg.FixToolsUplogModel", "dateToTimeStamp failed. date:%s, stack:%s", string, new c4());
        }
        int iB = b(str2, 0);
        int iB2 = b(str3, 24);
        int i16 = (int) ((jCurrentTimeMillis - jCurrentTimeMillis2) / 86400000);
        m2.j("MicroMsg.FixToolsUplogModel", "startNewUplog, chooseTime:%d, chooseBeginHour:%s, chooseEndHour:%s, time:%d", Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(iB), Integer.valueOf(iB2), Integer.valueOf(i16));
        j1.d().k();
        m2.b();
        this.f299133e = z2.d(new int[]{i16}, j1.a(), iH, iB, iB2, str4, str5, null, new l(this));
        this.f299130b = str;
        this.f299131c = str2;
        this.f299132d = str3;
    }
}
