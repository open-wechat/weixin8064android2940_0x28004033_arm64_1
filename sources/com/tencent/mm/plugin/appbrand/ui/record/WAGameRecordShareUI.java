package com.tencent.mm.plugin.appbrand.ui.record;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.p0;
import com.tencent.mm.pluginsdk.ui.CommonVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.q7;
import com.tencent.wcdb.FileUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.f0;
import oq4.l;
import rd5.t0;
import rv2.k4;
import rv2.l4;
import vt2.k1;
import vt2.l1;
import wc1.u;
import wv2.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/record/WAGameRecordShareUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "ShareResult", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class WAGameRecordShareUI extends MMActivity {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f84951q = 0;

    /* renamed from: e, reason: collision with root package name */
    public CommonVideoView f84952e;

    /* renamed from: h, reason: collision with root package name */
    public String f84955h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f84956i;

    /* renamed from: m, reason: collision with root package name */
    public Button f84957m;

    /* renamed from: n, reason: collision with root package name */
    public Button f84958n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f84959o;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f84953f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public k1 f84954g = new k1();

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f84960p = new HashMap(4);

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/record/WAGameRecordShareUI$ShareResult;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
    public static final class ShareResult implements Parcelable {
        public static final Parcelable.Creator<ShareResult> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        public final int f84961d;

        /* renamed from: e, reason: collision with root package name */
        public final String f84962e;

        public ShareResult(int i16, String errMsg) {
            o.g(errMsg, "errMsg");
            this.f84961d = i16;
            this.f84962e = errMsg;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i16) {
            o.g(out, "out");
            out.writeInt(this.f84961d);
            out.writeString(this.f84962e);
        }
    }

    public static final void K6(WAGameRecordShareUI wAGameRecordShareUI, String str) {
        wAGameRecordShareUI.getClass();
        m2.j("MicroMsg.WAGameRecordShareUI", "hy: jump to " + str, null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("geta8key_username", w1.s());
        l.j(wAGameRecordShareUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static final void L6(WAGameRecordShareUI wAGameRecordShareUI, int i16, int i17, String str) {
        f0 f0Var;
        HashMap map = wAGameRecordShareUI.f84960p;
        ShareResult shareResult = (ShareResult) map.get(Integer.valueOf(i16));
        if (shareResult != null) {
            if (shareResult.f84961d != 0) {
                m2.j("MicroMsg.WAGameRecordShareUI", "hy: share option " + i16 + " update with " + i17 + ", " + str, null);
                map.put(Integer.valueOf(i16), new ShareResult(i17, str));
            } else {
                m2.j("MicroMsg.WAGameRecordShareUI", "hy: share option " + i16 + " will not update result due to former success", null);
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("MicroMsg.WAGameRecordShareUI", "hy: share option " + i16 + " init with " + i17 + ", " + str, null);
            map.put(Integer.valueOf(i16), new ShareResult(i17, str));
        }
    }

    public static final void M6(WAGameRecordShareUI wAGameRecordShareUI) {
        wAGameRecordShareUI.getClass();
        l1 l1Var = (l1) n0.c(l1.class);
        ArrayList videoFiles = wAGameRecordShareUI.f84953f;
        u uVar = new u(wAGameRecordShareUI);
        ((p0) l1Var).getClass();
        l4 l4Var = new l4();
        o.g(videoFiles, "videoFiles");
        if (videoFiles.isEmpty()) {
            uVar.a("videoFiles is empty");
            return;
        }
        Iterator it = videoFiles.iterator();
        while (it.hasNext()) {
            k1 k1Var = (k1) it.next();
            String str = k1Var.f386084a;
            String str2 = k1Var.f386087d;
            b.c(new vd0.b(str, 0L, 1L, 2, 2, 0, k1Var.f386090g, k1Var.f386091h, str2, 34, null));
        }
        String strB = q7.b("gameCenterVideos");
        ArrayList arrayList = new ArrayList();
        ((t0) t0.f344539d).g(new k4(videoFiles, strB, l4Var, arrayList, 50, uVar));
    }

    public static /* synthetic */ void R6(WAGameRecordShareUI wAGameRecordShareUI, long j16, long j17, int i16, int i17, String str, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report");
        }
        wAGameRecordShareUI.Q6(j16, j17, i16, (i18 & 8) != 0 ? 0 : i17, (i18 & 16) != 0 ? null : str);
    }

    public int N6(int i16) {
        float f16;
        int i17;
        if (i16 == R.layout.f44130ey) {
            f16 = getResources().getDisplayMetrics().density;
            i17 = FileUtils.S_IRWXU;
        } else {
            if (i16 != R.layout.f44131ez) {
                return 0;
            }
            f16 = getResources().getDisplayMetrics().density;
            i17 = 371;
        }
        return (int) (f16 * i17);
    }

    public double O6() {
        return 0.74d;
    }

    public void P6(View reLayoutButton, View hideButton) {
        o.g(reLayoutButton, "reLayoutButton");
        o.g(hideButton, "hideButton");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(hideButton, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/record/WAGameRecordShareUI", "reLayoutAndHideButton", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        hideButton.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(hideButton, "com/tencent/mm/plugin/appbrand/ui/record/WAGameRecordShareUI", "reLayoutAndHideButton", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(reLayoutButton.getLayoutParams());
        layoutParams.width = getResources().getDimensionPixelSize(R.dimen.f36497cf);
        layoutParams.setMarginStart(0);
        layoutParams.setMarginEnd(0);
        reLayoutButton.setLayoutParams(layoutParams);
    }

    public final void Q6(long j16, long j17, int i16, int i17, String str) {
        Object obj = this.f84953f.get(0);
        o.f(obj, "get(...)");
        k1 k1Var = (k1) obj;
        this.f84954g = k1Var;
        vd0.b bVar = new vd0.b(k1Var.f386084a, j16, j17, i16, i17, 0, k1Var.f386090g, k1Var.f386091h, str);
        ((p0) ((l1) n0.c(l1.class))).getClass();
        b.c(bVar);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra("k_ext_data", this.f84960p);
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44135f3;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01c7  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f84953f.clear();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        CommonVideoView commonVideoView = this.f84952e;
        if (commonVideoView == null) {
            o.o("playView");
            throw null;
        }
        if (commonVideoView.isPlaying()) {
            CommonVideoView commonVideoView2 = this.f84952e;
            if (commonVideoView2 != null) {
                commonVideoView2.pause();
            } else {
                o.o("playView");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CommonVideoView commonVideoView = this.f84952e;
        if (commonVideoView == null) {
            o.o("playView");
            throw null;
        }
        if (commonVideoView.isPlaying()) {
            return;
        }
        CommonVideoView commonVideoView2 = this.f84952e;
        if (commonVideoView2 != null) {
            commonVideoView2.start();
        } else {
            o.o("playView");
            throw null;
        }
    }
}
