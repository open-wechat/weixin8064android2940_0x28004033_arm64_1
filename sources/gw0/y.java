package gw0;

import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.android.KeyboardMap;
import java.util.LinkedList;
import java.util.Random;

/* loaded from: classes7.dex */
public class y {

    /* renamed from: a */
    public final String f256601a;

    /* renamed from: i */
    public LinkedList f256609i;

    /* renamed from: b */
    public boolean f256602b = false;

    /* renamed from: c */
    public boolean f256603c = false;

    /* renamed from: d */
    public volatile int f256604d = Integer.MAX_VALUE;

    /* renamed from: e */
    public int f256605e = 0;

    /* renamed from: f */
    public int f256606f = -1;

    /* renamed from: g */
    public String f256607g = null;

    /* renamed from: h */
    public boolean f256608h = false;

    /* renamed from: j */
    public long f256610j = 0;

    public y(z zVar) {
        this.f256601a = a(zVar.f256611a);
    }

    public final String a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f256610j = jCurrentTimeMillis;
        long j16 = jCurrentTimeMillis & KeyboardMap.kValueMask;
        long jNextInt = KeyboardMap.kValueMask & new Random(System.currentTimeMillis()).nextInt();
        long jAbs = (j16 << 32) | jNextInt;
        if (jAbs < 0) {
            jAbs = Math.abs(jAbs);
        }
        String str2 = str + jAbs;
        m2.j("MicroMsg.ShortSentenceContainer", "finally random = %s(%s) time = %s(%s) id = %s(%s) session = %s strId = %s", Long.valueOf(jNextInt), Long.toBinaryString(jNextInt), Long.valueOf(j16), Long.toBinaryString(j16), Long.valueOf(jAbs), Long.toBinaryString(jAbs), str, str2);
        return str2;
    }

    public y(z zVar, String str) {
        this.f256601a = a(str);
    }
}
