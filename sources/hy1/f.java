package hy1;

/* loaded from: classes13.dex */
public final class f implements ie0.d {

    /* renamed from: a */
    public final /* synthetic */ g f265614a;

    public f(g gVar, e eVar) {
        this.f265614a = gVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        int iIntValue;
        g gVar = this.f265614a;
        if (obj != null) {
            gVar.f265618d = obj.getClass().getCanonicalName();
            gVar.f265619e = obj.hashCode();
        }
        if ("finish".equals(str2) && "()V".equals(str3)) {
            if (gVar.f265617c) {
                return;
            }
            gVar.f265617c = true;
            hx1.e.a().e(217, Long.valueOf(System.currentTimeMillis()));
            return;
        }
        if ("dealContentView".equals(str2) && "(Landroid/view/View;)V".equals(str3)) {
            gVar.f265617c = false;
            hx1.e.a().e(219, Long.valueOf(System.currentTimeMillis()));
        } else if ("onKeyDown".equals(str2) && "(ILandroid/view/KeyEvent;)Z".equals(str3)) {
            if (objArr == null || objArr.length < 2 || !((iIntValue = ((Integer) objArr[0]).intValue()) == 4 || iIntValue == 25 || iIntValue == 24)) {
                hx1.e.a().e(218, Long.valueOf(System.currentTimeMillis()));
            }
        }
    }
}
