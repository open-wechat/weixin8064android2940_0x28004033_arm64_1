package u52;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.liteapp.ShowWindowPreviewManagerForLiteApp$lifeObserver$1;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.qa;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import org.json.JSONException;
import ph5.n0;
import sf2.f1;
import wq4.jp1;
import wq4.q04;

/* loaded from: classes9.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final View f370117a;

    /* renamed from: b, reason: collision with root package name */
    public final a f370118b;

    /* renamed from: c, reason: collision with root package name */
    public final String f370119c;

    /* renamed from: d, reason: collision with root package name */
    public FinderItem f370120d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f370121e;

    /* renamed from: f, reason: collision with root package name */
    public final NearbyLivePreviewView f370122f;

    /* renamed from: g, reason: collision with root package name */
    public final LifecycleScope f370123g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.a f370124h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.a f370125i;

    /* renamed from: j, reason: collision with root package name */
    public final di5.p f370126j;

    /* renamed from: k, reason: collision with root package name */
    public final di5.l f370127k;

    /* renamed from: l, reason: collision with root package name */
    public final ShowWindowPreviewManagerForLiteApp$lifeObserver$1 f370128l;

    /* JADX WARN: Type inference failed for: r8v12, types: [com.tencent.mm.plugin.finder.liteapp.ShowWindowPreviewManagerForLiteApp$lifeObserver$1] */
    public o(View parentView, a previewView) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        kotlin.jvm.internal.o.g(previewView, "previewView");
        this.f370117a = parentView;
        this.f370118b = previewView;
        String str = "ShowWindowPreviewController";
        this.f370119c = "ShowWindowPreviewController";
        View viewFindViewById = previewView.getView().findViewById(R.id.cl6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f370121e = (ImageView) viewFindViewById;
        View viewFindViewById2 = previewView.getView().findViewById(R.id.icq);
        ((NearbyLivePreviewView) viewFindViewById2).setTag("nearby-live-preview-view-tag");
        kotlin.jvm.internal.o.f(viewFindViewById2, "apply(...)");
        this.f370122f = (NearbyLivePreviewView) viewFindViewById2;
        androidx.lifecycle.y yVarD = d(previewView.getView());
        this.f370123g = new LifecycleScope(str, yVarD instanceof androidx.lifecycle.y ? yVarD : null, 0, 4, null);
        this.f370124h = new m(this);
        this.f370125i = new k(this);
        this.f370126j = new l(this);
        this.f370127k = new j(this);
        this.f370128l = new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.liteapp.ShowWindowPreviewManagerForLiteApp$lifeObserver$1
            @l0(m.ON_STOP)
            public final void onStop() {
                NearbyLivePreviewView nearbyLivePreviewView = this.f105637d.f370122f;
                if (nearbyLivePreviewView.isPlaying()) {
                    nearbyLivePreviewView.pause();
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(u52.o r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u52.o.a(u52.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void b(o oVar) {
        FinderItem finderItem = oVar.f370120d;
        if (finderItem == null) {
            m2.e(oVar.f370119c, "FinderObject is null, can not play", null);
            return;
        }
        q04 q04Var = (q04) n0.V(finderItem.getLiveMediaList());
        String string = q04Var.getString(16);
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        String string2 = q04Var.getString(20);
        if (string2 == null) {
            string2 = "";
        }
        String strConcat = string.concat(string2);
        if (x8.K0(strConcat)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getString(1));
            String string3 = q04Var.getString(19);
            sb6.append(string3 != null ? string3 : "");
            strConcat = sb6.toString();
        }
        String str = strConcat;
        jp1 liveInfo = finderItem.getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            p1 p1Var = p1.f319052a;
            p1Var.e().c(new z3(str, f40.f119621e), oVar.f370121e, p1Var.h(o1.f319025d));
        } else {
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.ye((qa) mVarC, oVar.f370121e, str, 0, 4, null);
        }
    }

    public static final void c(o oVar) throws JSONException, Resources.NotFoundException {
        jp1 liveInfo;
        String string;
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.n nVarB;
        androidx.lifecycle.y yVarD = oVar.d(oVar.f370118b.getView());
        boolean zA = (yVarD == null || (lifecycle = yVarD.getLifecycle()) == null || (nVarB = lifecycle.b()) == null) ? false : nVarB.a(androidx.lifecycle.n.RESUMED);
        String str = oVar.f370119c;
        if (!zA) {
            m2.e(str, "try start play when inactive!", null);
            return;
        }
        FinderItem finderItem = oVar.f370120d;
        if (finderItem == null || (liveInfo = finderItem.getFeedObject().getLiveInfo()) == null || (string = liveInfo.getString(3)) == null) {
            return;
        }
        if (string.length() == 0) {
            m2.e(str, "liveUrl is empty", null);
            return;
        }
        fg2.a aVar = new fg2.a(string, new f1(finderItem), false);
        NearbyLivePreviewView nearbyLivePreviewView = oVar.f370122f;
        nearbyLivePreviewView.setMediaSource(aVar);
        nearbyLivePreviewView.setMute(true);
        nearbyLivePreviewView.l(oVar.f370124h, oVar.f370125i, oVar.f370126j, oVar.f370127k);
    }

    public final androidx.lifecycle.y d(View view) {
        if (view == null) {
            return null;
        }
        if (!(view.getContext() instanceof androidx.lifecycle.y)) {
            ViewParent parent = view.getParent();
            return d(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        Object context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        return (androidx.lifecycle.y) context;
    }

    public final void e(String str, HashMap map) {
        m2.j(this.f370119c, "notify event " + str + ", params = " + map, null);
        HashMap map2 = new HashMap();
        if (map == null) {
            map = new HashMap();
        }
        map.put("event", str);
        map2.put("event", "playEvent");
        map2.put("data", map);
        MethodChannel methodChannel = this.f370118b.f370059e;
        if (methodChannel != null) {
            methodChannel.invokeMethod("platformViewEvent", map2);
        }
    }
}
