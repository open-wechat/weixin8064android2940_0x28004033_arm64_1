package q11;

import java.util.List;

/* loaded from: classes4.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f332195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f332196e;

    public n(List list, s sVar) {
        this.f332195d = list;
        this.f332196e = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (String str : this.f332195d) {
            if (!(str == null || str.length() == 0)) {
                this.f332196e.d(str);
            }
        }
    }
}
