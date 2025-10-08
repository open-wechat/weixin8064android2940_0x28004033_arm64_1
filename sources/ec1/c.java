package ec1;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nc;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f220400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaExposedParams f220401e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, WxaExposedParams wxaExposedParams) {
        super(1);
        this.f220400d = str;
        this.f220401e = wxaExposedParams;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMActivity it = (MMActivity) obj;
        o.g(it, "it");
        it.mmSetOnActivityResultCallback(new b(this.f220400d, it));
        Intent intent = new Intent();
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, it.getString(R.string.f46228ph));
        intent.putExtra("rawUrl", l9.a(this.f220401e));
        intent.putExtra("forceHideShare", true);
        oq4.l.o(it, "webview", ".ui.tools.WebViewUI", intent, je.a.a(it), true);
        it.overridePendingTransition(nc.f196245a, nc.f196246b);
        return f0.f319900a;
    }
}
