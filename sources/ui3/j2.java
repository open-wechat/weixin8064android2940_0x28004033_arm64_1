package ui3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout;
import com.tencent.mm.vfs.w6;
import dl.d4;
import java.util.Arrays;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes4.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WebviewScreenShotPluginLayout f373136d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(WebviewScreenShotPluginLayout webviewScreenShotPluginLayout) {
        super(1);
        this.f373136d = webviewScreenShotPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CaptureDataManager$CaptureVideoNormalModel it = (CaptureDataManager$CaptureVideoNormalModel) obj;
        kotlin.jvm.internal.o.g(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = it.f146448f;
        if (str == null) {
            str = "";
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        String strS = nt0.w1.s();
        String str2 = String.format("%s#%s", Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis()), strS}, 2));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        bm0Var.e(strS);
        bm0Var.j(strS);
        bm0Var.g(3);
        bm0Var.c(jCurrentTimeMillis);
        bm0Var.d(str2);
        bm0Var.i(str2);
        zk0Var.j0(str2);
        zk0Var.V = str;
        boolean zK = w6.k(str);
        d4 d4Var = doFavoriteEvent.f51437g;
        if (zK) {
            zk0Var.W = str;
        } else {
            d4Var.f212568l = R.string.cad;
        }
        zk0Var.k0(2);
        tl0Var.f410838f.add(zk0Var);
        tl0Var.o(bm0Var);
        d4Var.f212557a = tl0Var;
        Context context = this.f373136d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        d4Var.f212565i = (Activity) context;
        d4Var.f212559c = 2;
        doFavoriteEvent.e();
        return oh5.f0.f319900a;
    }
}
