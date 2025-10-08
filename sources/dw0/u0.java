package dw0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public class u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f216727d = Pattern.compile(":");

    /* renamed from: a, reason: collision with root package name */
    public final String f216728a;

    /* renamed from: b, reason: collision with root package name */
    public final long f216729b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f216730c;

    public u0(String str) {
        try {
            int i16 = 1;
            String[] strArrSplit = f216727d.split(str.endsWith("\n") ? str.substring(0, str.length() - 1) : str);
            if (strArrSplit.length != 4 || !d3.E3(strArrSplit[0])) {
                i16 = 0;
            }
            if (strArrSplit.length > i16) {
                this.f216728a = strArrSplit[i16];
            }
            int i17 = i16 + 1;
            if (strArrSplit.length > i17) {
                this.f216729b = x8.U(strArrSplit[i17], 0L);
            }
            int i18 = i16 + 2;
            if (strArrSplit.length > i18) {
                this.f216730c = strArrSplit[i18].equals("1");
            }
        } catch (Exception unused) {
            if (this.f216728a == null) {
                this.f216728a = "";
            }
            this.f216730c = false;
            this.f216729b = 0L;
            m2.e("MicroMsg.VoiceContent", "VoiceContent parse failed.", null);
        }
    }

    public static String d(String str, long j16, boolean z16) {
        return str + ":" + j16 + ":" + (z16 ? 1 : 0) + "\n";
    }

    public String a() {
        return this.f216728a;
    }

    public float b() {
        float f16 = this.f216729b / 1000.0f;
        if (f16 < 1.0f) {
            f16 = 1.0f;
        }
        if (f16 > 60.0f) {
            f16 = 60.0f;
        }
        return Math.round(f16);
    }

    public String c() {
        return this.f216728a + ":" + this.f216729b + ":" + (this.f216730c ? 1 : 0) + ":\n";
    }
}
