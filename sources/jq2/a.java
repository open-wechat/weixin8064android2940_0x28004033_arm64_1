package jq2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class a implements YtSDKKitFramework.IYtSDKKitNetResponseParser {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ YtSDKKitFramework.IYtSDKKitNetResponseParser f282111a;

    public a(e eVar, YtSDKKitFramework.IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser) {
        this.f282111a = iYtSDKKitNetResponseParser;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitNetResponseParser
    public void onNetworkResponseEvent(HashMap map, Exception exc) {
        m2.j("MicroMsg.FaceFlashManagerData", "onNetworkRequestEvent  result:%s", map);
        this.f282111a.onNetworkResponseEvent(map, exc);
    }
}
