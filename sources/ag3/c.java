package ag3;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.n8;
import oq4.l;
import vf3.d;
import wq4.ui3;

/* loaded from: classes4.dex */
public class c implements u0 {

    /* renamed from: d */
    public d f3174d;

    /* renamed from: e */
    public r3 f3175e;

    /* renamed from: f */
    public final e4 f3176f = new e4(new b(this), false);

    /* renamed from: g */
    public final Activity f3177g;

    public c(Activity activity) {
        this.f3177g = activity;
    }

    public final void a(String str) {
        this.f3176f.d();
        r3 r3Var = this.f3175e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        Activity activity = this.f3177g;
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, activity.getString(R.string.bjg));
        intent.putExtra(V2TXJSAdapterConstants.PUSHER_KEY_ZOOM, true);
        intent.putExtra("vertical_scroll", false);
        l.j(activity, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n8.e().s(205, this);
        d dVar = (d) n1Var;
        if (i16 == 0 && i17 == 0) {
            a(((ui3) dVar.f381394e.f66621b.f66604a).f411646d);
            return;
        }
        if (i16 != 4) {
            m2.e("MicroMsg.ViewTWeibo", "view weibo failed: " + i16 + ", " + i17, null);
        }
        a("http://t.qq.com/" + dVar.f381395f);
    }
}
