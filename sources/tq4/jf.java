package tq4;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class jf {

    /* renamed from: a, reason: collision with root package name */
    public static Set f366607a;

    public static final boolean a(String str) {
        if (f366607a == null) {
            HashSet hashSet = new HashSet();
            f366607a = hashSet;
            hashSet.add("menu:share:QZone");
            f366607a.add("onImageDownloadProgress");
            f366607a.add("onVoiceUploadProgress");
            f366607a.add("onVoiceDownloadProgress");
            f366607a.add("onVoiceRecordEnd");
            f366607a.add("onVoicePlayBegin");
            f366607a.add("onVoicePlayEnd");
            f366607a.add("onLocalImageUploadProgress");
            f366607a.add("wxdownload:state_change");
            f366607a.add("wxdownload:progress_change");
            f366607a.add("hdOnDeviceStateChanged");
            f366607a.add("activity:state_change");
            f366607a.add("onWXDeviceBluetoothStateChange");
            f366607a.add("onWXDeviceLanStateChange");
            f366607a.add("onWXDeviceBindStateChange");
            f366607a.add("onReceiveDataFromWXDevice");
            f366607a.add("onScanWXDeviceResult");
            f366607a.add("onWXDeviceStateChange");
            f366607a.add("onGetKeyboardHeight");
            f366607a.add(d51.d.NAME);
            f366607a.add("onAddShortcutStatus");
            f366607a.add("onMediaFileUploadProgess");
            f366607a.add("onGetA8KeyUrl");
            f366607a.add("onPageStateChange");
            f366607a.add("onGetMsgProofItems");
            f366607a.add("onNavigationBarRightButtonClick");
            f366607a.add("onBackgroundAudioStateChange");
            f366607a.add("onNetWorkChange");
            f366607a.add("onCustomGameMenuClicked");
            f366607a.add("onArticleReadingBtnClicked");
            f366607a.add("onRecordHistory");
            f366607a.add("onBeaconsInRange");
            f366607a.add("onPublishHaowanEnd");
            f366607a.add("onPublishHaowanProgress");
            f366607a.add("onMiniProgramData");
            f366607a.add("onUserGoBack");
            f366607a.add("onShareEmbedExcerptEvent");
        }
        return f366607a.contains(str);
    }
}
