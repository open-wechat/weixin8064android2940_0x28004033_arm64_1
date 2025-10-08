package t52;

import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Objects;
import kotlin.jvm.internal.o;
import t52.a;
import t52.b;
import t52.c;

/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: d */
    public a f361586d;

    /* renamed from: e */
    public final a[] f361587e;

    /* renamed from: f */
    public c f361588f;

    public b() {
        a aVar = a.f361584m;
        this.f361586d = aVar;
        this.f361587e = new a[]{a.f361578d, a.f361579e, a.f361580f, aVar};
    }

    public final void k0(final MMFragmentActivity activity, final c cVar) {
        o.g(activity, "activity");
        m2.j("Finder.EventObserver", "life " + activity + ' ' + this, null);
        c cVar2 = new c() { // from class: com.tencent.mm.plugin.finder.life.SupportLifecycle$life$1
            @Override // t52.c
            public void onCreate(y var1) {
                o.g(var1, "var1");
                this.f105634d.f361586d = a.f361578d;
                c cVar3 = cVar;
                if (cVar3 != null) {
                    cVar3.onCreate(var1);
                }
            }

            @Override // t52.c
            public void onDestroy(y var1) {
                o.g(var1, "var1");
                a aVar = a.f361583i;
                b bVar = this.f105634d;
                bVar.f361586d = aVar;
                c cVar3 = cVar;
                if (cVar3 != null) {
                    cVar3.onDestroy(var1);
                }
                c cVar4 = bVar.f361588f;
                if (cVar4 != null) {
                    StringBuilder sb6 = new StringBuilder("auto life remove ");
                    MMFragmentActivity mMFragmentActivity = activity;
                    sb6.append(mMFragmentActivity);
                    sb6.append(" this");
                    sb6.append(bVar);
                    m2.j("Finder.EventObserver", sb6.toString(), null);
                    mMFragmentActivity.getLifecycle().c(cVar4);
                    bVar.f361588f = null;
                }
            }

            @Override // t52.c
            public void onPause(y var1) {
                o.g(var1, "var1");
                a aVar = a.f361581g;
                b bVar = this.f105634d;
                bVar.f361586d = aVar;
                c cVar3 = cVar;
                if (cVar3 != null) {
                    cVar3.onPause(var1);
                }
                Objects.toString(activity);
                Objects.toString(bVar);
            }

            @Override // t52.c
            public void onResume(y var1) {
                o.g(var1, "var1");
                a aVar = a.f361580f;
                b bVar = this.f105634d;
                bVar.f361586d = aVar;
                c cVar3 = cVar;
                if (cVar3 != null) {
                    cVar3.onResume(var1);
                }
                Objects.toString(activity);
                Objects.toString(bVar);
            }

            @Override // t52.c
            public void onStart(y var1) {
                o.g(var1, "var1");
                this.f105634d.f361586d = a.f361579e;
                c cVar3 = cVar;
                if (cVar3 != null) {
                    cVar3.onStart(var1);
                }
            }

            @Override // t52.c
            public void onStop(y var1) {
                o.g(var1, "var1");
                this.f105634d.f361586d = a.f361582h;
                c cVar3 = cVar;
                if (cVar3 != null) {
                    cVar3.onStop(var1);
                }
            }
        };
        this.f361588f = cVar2;
        activity.getLifecycle().a(cVar2);
    }
}
