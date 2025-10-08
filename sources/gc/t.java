package gc;

import android.content.res.Resources;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes12.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237222d;

    /* renamed from: e */
    public final /* synthetic */ LiteAppCenter.PageInfo f237223e;

    public t(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, LiteAppCenter.PageInfo pageInfo) {
        this.f237222d = wxaLiteAppWidgetAdapter;
        this.f237223e = pageInfo;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, Resources.NotFoundException, InstantiationException, ClassNotFoundException {
        LiteAppCenter.PageInfo pageInfo = this.f237223e;
        int i16 = pageInfo.flags;
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237222d;
        wxaLiteAppWidgetAdapter.setFlags(i16);
        wxaLiteAppWidgetAdapter.setPageOrientation(pageInfo.pageOrientation);
        if (kotlin.jvm.internal.o.b(wxaLiteAppWidgetAdapter.f27496g, pageInfo.appId)) {
            return;
        }
        wxaLiteAppWidgetAdapter.e();
    }
}
