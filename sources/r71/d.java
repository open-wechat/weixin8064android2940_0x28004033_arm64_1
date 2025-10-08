package r71;

import android.view.View;
import c71.l1;
import c71.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.plugin.appbrand.jsapi.video.danmu.DanmuView;
import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AppBrandVideoViewControlBar;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import l71.p;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l1 f342939d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandVideoViewControlBar f342940e;

    public d(AppBrandVideoViewControlBar appBrandVideoViewControlBar, l1 l1Var) {
        this.f342940e = appBrandVideoViewControlBar;
        this.f342939d = l1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/video/progressbar/AppBrandVideoViewControlBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandVideoViewControlBar appBrandVideoViewControlBar = this.f342940e;
        boolean z16 = !appBrandVideoViewControlBar.S;
        appBrandVideoViewControlBar.S = z16;
        if (z16) {
            appBrandVideoViewControlBar.D.setImageResource(R.raw.app_brand_video_danmu_on);
        } else {
            appBrandVideoViewControlBar.D.setImageResource(R.raw.app_brand_video_danmu_off);
        }
        l1 l1Var = this.f342939d;
        if (l1Var != null) {
            boolean z17 = appBrandVideoViewControlBar.S;
            AppBrandVideoView appBrandVideoView = ((r) l1Var).f19967a;
            if (!z17) {
                DanmuView danmuView = appBrandVideoView.f78614h;
                danmuView.f78675t = 4;
                danmuView.invalidate();
            } else if (appBrandVideoView.f78612f.isPlaying()) {
                DanmuView danmuView2 = appBrandVideoView.f78614h;
                danmuView2.f78675t = 1;
                danmuView2.invalidate();
            } else {
                DanmuView danmuView3 = appBrandVideoView.f78614h;
                danmuView3.f78675t = 2;
                danmuView3.invalidate();
            }
            p pVar = appBrandVideoView.C;
            if (pVar != null) {
                int i16 = appBrandVideoView.f78639y;
                try {
                    m2.j("MicroMsg.Video.JsApiVideoCallback", "onVideoClickDanmuBtn showDanmu=%b", Boolean.valueOf(z17));
                    JSONObject jSONObjectB = pVar.b();
                    jSONObjectB.put("showDanmu", z17);
                    jSONObjectB.put("videoPlayerId", i16);
                    pVar.a(new l71.c(null), jSONObjectB);
                } catch (JSONException e16) {
                    m2.e("MicroMsg.Video.JsApiVideoCallback", "onVideoClickDanmuBtn e=%s", e16);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/video/progressbar/AppBrandVideoViewControlBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
