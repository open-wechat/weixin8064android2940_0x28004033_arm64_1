package nf5;

import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.shadow.dynamic.host.ErrorInfo;
import com.tencent.shadow.dynamic.host.FailedException;

/* loaded from: classes14.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final ErrorInfo f310974a;

    /* renamed from: b, reason: collision with root package name */
    public static final ErrorInfo f310975b;

    /* renamed from: c, reason: collision with root package name */
    public static final ErrorInfo f310976c;

    /* renamed from: d, reason: collision with root package name */
    public static final ErrorInfo f310977d;

    /* renamed from: e, reason: collision with root package name */
    public static final ErrorInfo f310978e;

    /* renamed from: f, reason: collision with root package name */
    public static final ErrorInfo f310979f;

    /* renamed from: g, reason: collision with root package name */
    public static final ErrorInfo f310980g;

    /* renamed from: h, reason: collision with root package name */
    public static final ErrorInfo f310981h;

    /* renamed from: i, reason: collision with root package name */
    public static final ErrorInfo f310982i;

    static {
        new ErrorInfo(0, "ok");
        new ErrorInfo(1, "cancel");
        f310974a = new ErrorInfo(2, VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR);
        f310975b = new ErrorInfo(3, "input error");
        f310976c = new ErrorInfo(1002, "framework not booted");
        f310977d = new ErrorInfo(1003, "framework is booting");
        f310978e = new ErrorInfo(1004, "framework already booted");
        new ErrorInfo(1005, "framework exiting");
        f310979f = new ErrorInfo(1006, "framework pkg error");
        f310980g = new ErrorInfo(1007, "framework pkg error");
        f310981h = new ErrorInfo(1008);
        new ErrorInfo(1009);
        new ErrorInfo(1010);
        f310982i = new ErrorInfo(1011, "android api not support");
        new ErrorInfo(1012, "loader loaded in legacy mode");
        new ErrorInfo(1013, "framework unpack path not in /data/data(/data/user)");
        new ErrorInfo(2001, "app not installed");
        new ErrorInfo(2002, "pkg file not exist");
        new ErrorInfo(2004, "pkg app id not match");
        new ErrorInfo(TXLiveConstants.PLAY_EVT_PLAY_PROGRESS, "pkg version not allowed");
        new ErrorInfo(TXLiveConstants.PLAY_EVT_PLAY_END, "pkg file path not ends with zip");
        new ErrorInfo(TXLiveConstants.PLAY_EVT_PLAY_LOADING, "pkg file read fail");
        new ErrorInfo(TXLiveConstants.PLAY_EVT_VOD_LOADING_END, "pkg not in /data/data(/data/user) can not be launched directly, copy it first");
        new ErrorInfo(3001, "remote exception");
        new ErrorInfo(3002, "runtime exception");
        new ErrorInfo(3003, "file not found exception");
        new ErrorInfo(3004, "uuid manager null exception");
        new ErrorInfo(3005, "uuid manager dead exception");
        new ErrorInfo(3006, "reset uuid exception");
        new ErrorInfo(FailedException.ERROR_CODE_RELOAD_RUNTIME_EXCEPTION, "runtime exception");
        new ErrorInfo(FailedException.ERROR_CODE_RELOAD_LOADER_EXCEPTION, "loader exception");
        new ErrorInfo(3009);
        new ErrorInfo(FailedException.ERROR_PLUGIN_PROCESS_LOADER_NOT_LOADED, "");
    }
}
