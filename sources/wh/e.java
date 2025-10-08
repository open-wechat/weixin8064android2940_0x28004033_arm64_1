package wh;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a */
    public final String f391948a;

    /* renamed from: b */
    public int f391949b;

    public e() {
        this.f391949b = 0;
        this.f391948a = "";
    }

    public void a() {
        int i16 = this.f391949b - 1;
        this.f391949b = i16;
        if (i16 == 0) {
            ((ConcurrentHashMap) f.f391951b).remove(this.f391948a);
        }
    }

    public e(String str) {
        this.f391949b = 0;
        this.f391948a = str;
    }
}
