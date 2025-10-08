package cd3;

import android.view.View;
import java.util.List;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f23056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f23057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f23058f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean[] f23059g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f23060h;

    public f(u uVar, int i16, View view, List list, boolean[] zArr) {
        this.f23060h = uVar;
        this.f23056d = i16;
        this.f23057e = view;
        this.f23058f = list;
        this.f23059g = zArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f23060h.g(this.f23056d, this.f23057e, this.f23058f);
        synchronized (this.f23059g) {
            boolean[] zArr = this.f23059g;
            zArr[0] = true;
            zArr.notifyAll();
        }
    }
}
