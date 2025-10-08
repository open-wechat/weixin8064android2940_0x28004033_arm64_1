package qa1;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class f implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ g f334051d;

    public f(g gVar) {
        this.f334051d = gVar;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        HashMap map = new HashMap();
        map.put("state", Integer.valueOf(bVar.ordinal()));
        this.f334051d.c(map);
    }
}
