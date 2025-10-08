package jr;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.app.h6;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.sm3;

/* loaded from: classes14.dex */
public class s implements h6 {
    @Override // com.tencent.mm.app.h6
    public void onActivityCreated(Activity activity, Bundle bundle) {
        boolean z16;
        String[] strArrSplit;
        x01.l.a().getClass();
        LinkedList linkedList = dy1.a.a().f409171d;
        if (linkedList == null || linkedList.size() == 0) {
            return;
        }
        if (activity.getClass().getName().endsWith(((sm3) linkedList.get(linkedList.size() - 1)).f410011d)) {
            linkedList.remove(linkedList.size() - 1);
        }
        if (linkedList.size() == 0) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            sm3 sm3Var = (sm3) it.next();
            if (sm3Var != null) {
                if ("CropImageNewUI;MiniQbCallBackUI;MiniQBReaderUI;NfcWebViewUI;WNNoteFavWebViewUI;WNNoteMsgWebViewUI;SnsAdNativeLandingPagesUI;VideoFullScreenActivity;EmojiCaptureUI;StickerPreviewUI;AppBrandNearbyWebViewUI;AppBrandSOSUI;ShortCutPermissionDetailUI;GameWebViewUI;GameTabWebUI;GameTabWebUI1;GameTabWebUI2;LuggageGameWebViewUI;TmplWebViewToolUI;DownloadDetailUI;WebViewUI;CustomSchemeEntryWebViewUI;WebViewTestUI;TransparentWebViewUI;ContactQZoneWebView;QRCodeIntroductionWebViewUI;GameChattingRoomWebViewUI;H5GameWebViewUI;EmojiStoreSearchWebViewUI;ToolsRecordUI;SightCaptureUITest;FaceDetectUI;ReadMailUI;MailWebViewUI;SightCaptureUI;SightSettingsUI;MMSightEditUI;MMNewPhotoEditUI;VideoSegmentUI;VideoCompressUI;AppBrandSearchUI;LuggageGameUI;LuggageGameHalfWebViewUI;GameWebTabUI;FTSWebViewUI;FTSSearchTabWebViewUI;FTSSOSHomeWebViewUI;FTSSOSMoreWebViewUI;SosWebViewUI;".contains(sm3Var.f410011d + ";")) {
                    z16 = true;
                    break;
                }
            }
        }
        if (z16 || (strArrSplit = activity.getClass().getName().split("\\.")) == null || strArrSplit.length == 0) {
            return;
        }
        String str = strArrSplit[strArrSplit.length - 1] + ";";
        if (com.tencent.mm.plugin.ai.data.business.tools_mp.a.f70285e.contains(str) || str.contains("LauncherUI") || str.contains("SnsTimeLineUI")) {
            return;
        }
        com.tencent.mm.plugin.ai.data.business.tools_mp.a.f70285e += str;
        r4.G().putString("ai_is_tools_or_mp_entry", com.tencent.mm.plugin.ai.data.business.tools_mp.a.f70285e);
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityDestroyed(Activity activity) {
        x01.l.a().getClass();
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityPaused(Activity activity) {
        x01.l.a().getClass();
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityResumed(Activity activity) {
        x01.l.a().getClass();
    }

    @Override // com.tencent.mm.app.h6
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        x01.l.a().getClass();
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStarted(Activity activity) {
        x01.l.a().getClass();
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStopped(Activity activity) {
        x01.l.a().getClass();
    }
}
