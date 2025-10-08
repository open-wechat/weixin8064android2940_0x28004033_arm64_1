package xs4;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* loaded from: classes10.dex */
public class e {

    /* renamed from: a */
    public String f427508a;

    /* renamed from: b */
    public String f427509b;

    /* renamed from: c */
    public String f427510c;

    public e(int i16, Map map, Map map2, d dVar) {
    }

    public String a() {
        StringBuilder sb6 = new StringBuilder();
        if (!this.f427510c.startsWith("http://") && !this.f427510c.startsWith("https://")) {
            sb6.append(this.f427508a + this.f427509b);
        }
        sb6.append(this.f427510c);
        return sb6.toString();
    }

    public String toString() {
        try {
            return a();
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.HttpWrapperBase", e16, "", new Object[0]);
            return "";
        }
    }
}
