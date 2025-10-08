package u52;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.util.HashMap;
import java.util.Map;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class a implements PlatformView, MethodChannel.MethodCallHandler {

    /* renamed from: d */
    public final Context f370058d;

    /* renamed from: e */
    public final MethodChannel f370059e;

    /* renamed from: f */
    public final String f370060f;

    /* renamed from: g */
    public final String f370061g;

    /* renamed from: h */
    public final View f370062h;

    /* renamed from: i */
    public final o f370063i;

    public a(Context context, int i16, Map map, MethodChannel methodChannel, String anchorUsername) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        this.f370058d = context;
        this.f370059e = methodChannel;
        this.f370060f = anchorUsername;
        this.f370061g = "ShopWindowVideoView";
        View view = LayoutInflater.from(context).inflate(R.layout.b9_, (ViewGroup) null);
        this.f370062h = view;
        kotlin.jvm.internal.o.f(view, "view");
        o oVar = new o(view, this);
        us4.i.c(oVar.f370123g, null, new i(oVar, null), 1, null);
        this.f370063i = oVar;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(this);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        androidx.lifecycle.o lifecycle;
        o oVar = this.f370063i;
        m2.j(oVar.f370119c, "dispose", null);
        NearbyLivePreviewView nearbyLivePreviewView = oVar.f370122f;
        nearbyLivePreviewView.stop();
        nearbyLivePreviewView.release();
        nearbyLivePreviewView.r("completelyQuit");
        xh0.w wVar = nearbyLivePreviewView.player;
        if (wVar != null) {
            ((xh0.t) wVar).x();
        }
        androidx.lifecycle.y yVarD = oVar.d(oVar.f370118b.getView());
        if (yVarD == null || (lifecycle = yVarD.getLifecycle()) == null) {
            return;
        }
        lifecycle.c(oVar.f370128l);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        View view = this.f370062h;
        kotlin.jvm.internal.o.f(view, "view");
        return view;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result p16) {
        FinderObject feedObject;
        FinderObject feedObject2;
        jp1 liveInfo;
        FinderObject feedObject3;
        jp1 liveInfo2;
        FinderObject feedObject4;
        jp1 liveInfo3;
        kotlin.jvm.internal.o.g(methodCall, "methodCall");
        kotlin.jvm.internal.o.g(p16, "p1");
        y72.r rVarI = null;
        m2.j(this.f370061g, "on Method " + methodCall.method + " call, args = " + methodCall.arguments, null);
        if (kotlin.jvm.internal.o.b(methodCall.method, "sendJSEvent")) {
            Object obj = methodCall.arguments;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.util.HashMap<*, *>{ kotlin.collections.TypeAliasesKt.HashMap<*, *> }");
            Object obj2 = ((HashMap) obj).get(oa.b.METHOD);
            boolean zB = kotlin.jvm.internal.o.b(obj2, "resume");
            o oVar = this.f370063i;
            if (zB) {
                oVar.getClass();
                us4.i.c(oVar.f370123g, null, new n(oVar, null), 1, null);
                return;
            }
            if (kotlin.jvm.internal.o.b(obj2, "stop")) {
                NearbyLivePreviewView nearbyLivePreviewView = oVar.f370122f;
                if (nearbyLivePreviewView.isPlaying()) {
                    nearbyLivePreviewView.pause();
                    return;
                }
                return;
            }
            if (kotlin.jvm.internal.o.b(obj2, "enterLive")) {
                NearbyLivePreviewView nearbyLivePreviewView2 = oVar.f370122f;
                boolean zIsPlaying = nearbyLivePreviewView2.isPlaying();
                FinderItem finderItem = oVar.f370120d;
                boolean z16 = (finderItem == null || (feedObject4 = finderItem.getFeedObject()) == null || (liveInfo3 = feedObject4.getLiveInfo()) == null || liveInfo3.getInteger(2) != 1) ? false : true;
                boolean z17 = nearbyLivePreviewView2.isFirstFrameRendered;
                TextureView videoView = nearbyLivePreviewView2.getRenderView().getVideoView();
                boolean z18 = (videoView != null ? videoView.getSurfaceTexture() : null) != null;
                FinderItem finderItem2 = oVar.f370120d;
                boolean zY = ah0.v.y((finderItem2 == null || (feedObject3 = finderItem2.getFeedObject()) == null || (liveInfo2 = feedObject3.getLiveInfo()) == null) ? 0 : (int) liveInfo2.getLong(32), 256);
                m2.j(oVar.f370119c, "isPlaying = " + zIsPlaying + ", isFirstRendered = " + z17 + ", isSurfaceTextureAvailable = " + z18, null);
                if (zIsPlaying && z17 && !zY && z16 && z18) {
                    a aVar = oVar.f370118b;
                    View view = aVar.getView();
                    FinderItem finderItem3 = oVar.f370120d;
                    if (finderItem3 != null && (feedObject = finderItem3.getFeedObject()) != null) {
                        long id6 = feedObject.getId();
                        up2.a aVar2 = up2.a.f374663q;
                        FinderItem finderItem4 = oVar.f370120d;
                        y72.j jVar = new y72.j(aVar2, id6, (finderItem4 == null || (feedObject2 = finderItem4.getFeedObject()) == null || (liveInfo = feedObject2.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0), view, nearbyLivePreviewView2.getC(), nearbyLivePreviewView2.getD(), nearbyLivePreviewView2.getE(), nearbyLivePreviewView2.d(), nearbyLivePreviewView2.getRenderView().getVideoView(), false, false);
                        jVar.f432740m = aVar.getView();
                        rVarI = y72.m.f432745a.i(aVar.f370058d, jVar);
                    }
                }
                if (rVarI != null) {
                    rVarI.b(new e(oVar));
                }
            }
        }
    }
}
