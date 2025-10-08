package vn;

import java.util.Map;

/* loaded from: classes8.dex */
public class s0 extends q0 {

    /* renamed from: d, reason: collision with root package name */
    public final p f384909d;

    /* renamed from: e, reason: collision with root package name */
    public final int f384910e;

    public s0(int i16) {
        super(null);
        this.f384909d = p.a();
        this.f384910e = i16;
    }

    @Override // vn.q0
    public String b() {
        p pVar = this.f384909d;
        Map map = pVar.f384884a;
        int i16 = this.f384910e;
        String str = (String) map.get(Integer.valueOf(i16));
        if (str == null && !pVar.f384886c) {
            if (i16 == 256) {
                x0.a(1064, 27, 1, true);
            } else if (i16 == 258) {
                x0.a(1064, 25, 1, true);
            } else if (i16 == 259) {
                x0.a(1064, 26, 1, true);
            }
        }
        return str;
    }

    @Override // vn.q0
    public void c(String str) {
        this.f384909d.b(this.f384910e, str);
    }
}
