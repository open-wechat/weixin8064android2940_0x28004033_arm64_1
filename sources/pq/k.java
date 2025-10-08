package pq;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.a6;
import com.tencent.mm.feature.emoji.u0;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.SmileyPanelImpl;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;

/* loaded from: classes10.dex */
public final class k implements PlatformView {

    /* renamed from: d, reason: collision with root package name */
    public final Context f329756d;

    /* renamed from: e, reason: collision with root package name */
    public final MethodChannel f329757e;

    /* renamed from: f, reason: collision with root package name */
    public final ChatFooterPanel f329758f;

    public k(Context context, int i16, MethodChannel viewMethodChannel) {
        kotlin.jvm.internal.o.g(viewMethodChannel, "viewMethodChannel");
        this.f329756d = context;
        this.f329757e = viewMethodChannel;
        n nVar = new n();
        m2.j("MicroMsg.EmoticonBoardNativeView", "started init emoticon board native view: " + i16, null);
        if (context != null) {
            nVar.f329765a = new j(this);
            ((u0) ((a6) n0.c(a6.class))).getClass();
            SmileyPanelImpl smileyPanelImpl = new SmileyPanelImpl(context, true);
            this.f329758f = smileyPanelImpl;
            int iD = is4.a.d(context, R.color.a9e);
            smileyPanelImpl.setShowSmiley(false);
            smileyPanelImpl.p(true, false);
            smileyPanelImpl.setShowGame(false);
            smileyPanelImpl.o(true, false);
            smileyPanelImpl.setShowSearch(true);
            smileyPanelImpl.setSearchDialogForceDarkMode(true);
            smileyPanelImpl.setTabBackgroundColor(iD);
            smileyPanelImpl.setPanelBackgroundColor(iD);
            smileyPanelImpl.setCallback(nVar);
            m2.j("MicroMsg.EmoticonBoardNativeView", "finished init emoticon board native view: " + i16, null);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.f329758f;
    }
}
