package mg1;

import java.util.HashMap;

/* loaded from: classes7.dex */
public class g extends zf1.a {

    /* renamed from: c, reason: collision with root package name */
    public static g f304865c;

    /* renamed from: b, reason: collision with root package name */
    public HashMap f304866b;

    @Override // zf1.a
    public void b() {
        f304865c = null;
    }

    public p c(int i16) {
        if (this.f304866b == null) {
            HashMap map = new HashMap();
            this.f304866b = map;
            map.put(3, new h());
            this.f304866b.put(47, new f());
            this.f304866b.put(49, new e());
            this.f304866b.put(34, new k());
            j jVar = new j();
            this.f304866b.put(43, jVar);
            this.f304866b.put(44, jVar);
            this.f304866b.put(62, jVar);
            i iVar = new i();
            this.f304866b.put(48, iVar);
            this.f304866b.put(42, iVar);
            this.f304866b.put(66, iVar);
            this.f304866b.put(10000, iVar);
            this.f304866b.put(1, iVar);
            this.f304866b.put(37, iVar);
            this.f304866b.put(40, iVar);
            this.f304866b.put(50, iVar);
        }
        return (p) this.f304866b.get(Integer.valueOf(i16));
    }
}
