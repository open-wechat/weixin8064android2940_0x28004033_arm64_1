package qr1;

import android.view.View;
import android.widget.ListView;

/* loaded from: classes14.dex */
public class g implements ie0.d {

    /* renamed from: a */
    public final /* synthetic */ e f339303a;

    public g(e eVar) {
        this.f339303a = eVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        try {
            boolean zC = ym5.l.c(str2, "onScrollChange");
            e eVar = this.f339303a;
            if (zC) {
                e.aa(eVar, (View) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            } else if (ym5.l.c(str2, "onScroll")) {
                Object obj2 = objArr[0];
                e.aa(eVar, (View) obj2, ((ListView) obj2).getScrollX(), ((ListView) objArr[0]).getScrollY());
            }
        } catch (Exception unused) {
        }
    }
}
