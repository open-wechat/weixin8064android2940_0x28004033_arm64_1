package fg2;

import android.content.Context;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import fg2.r0;
import fg2.s0;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes9.dex */
public final class s0 extends d05.k0 implements dc5.e {

    /* renamed from: g, reason: collision with root package name */
    public boolean f229161g;

    /* renamed from: h, reason: collision with root package name */
    public int f229162h;

    /* renamed from: i, reason: collision with root package name */
    public int f229163i;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f229158d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedQueue f229159e = new ConcurrentLinkedQueue();

    /* renamed from: f, reason: collision with root package name */
    public final q3 f229160f = new q3(Looper.getMainLooper());

    /* renamed from: m, reason: collision with root package name */
    public final HashSet f229164m = new HashSet();

    public void A3(final AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (this.f229163i == 0) {
            this.f229161g = false;
            this.f229162h = this.f229158d.size();
            Looper.getMainLooper().getQueue().addIdleHandler(new q0(this));
        }
        if (this.f229164m.add(Integer.valueOf(activity.hashCode()))) {
            this.f229163i++;
            activity.getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.nearby.live.play.NearbyLivePlayerViewRecycler$attach$1
                @l0(m.ON_DESTROY)
                public final void onDestroy() {
                    StringBuilder sb6 = new StringBuilder("onDestroy activityCount:");
                    s0 s0Var = this.f114577d;
                    sb6.append(s0Var.f229163i);
                    m2.j("NearbyLivePlayerViewRecycler", sb6.toString(), null);
                    int i16 = s0Var.f229163i - 1;
                    s0Var.f229163i = i16;
                    HashSet hashSet = s0Var.f229164m;
                    if (i16 == 0) {
                        hashSet.clear();
                        s0Var.f229161g = true;
                        s0Var.f229160f.post(new r0(s0Var));
                    }
                    AppCompatActivity appCompatActivity = activity;
                    hashSet.remove(Integer.valueOf(appCompatActivity.hashCode()));
                    appCompatActivity.getLifecycle().c(this);
                }
            });
        }
    }

    public final NearbyLivePreviewView B3() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        NearbyLivePreviewView nearbyLivePreviewView = new NearbyLivePreviewView(context);
        this.f229159e.add(new WeakReference(nearbyLivePreviewView));
        m2.j("NearbyLivePlayerViewRecycler", "createView view:" + nearbyLivePreviewView, null);
        return nearbyLivePreviewView;
    }

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f229164m.clear();
        this.f229161g = true;
        this.f229160f.post(new r0(this));
    }
}
