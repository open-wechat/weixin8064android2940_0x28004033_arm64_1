package d61;

import android.nfc.NfcAdapter;
import android.nfc.Tag;
import com.tencent.mm.plugin.appbrand.utils.m2;

/* loaded from: classes8.dex */
public final class h extends b {

    /* renamed from: g */
    public int f208312g;

    /* renamed from: h */
    public final NfcAdapter.ReaderCallback f208313h;

    /* renamed from: i */
    public volatile Tag f208314i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String appId, m2 activityProvider) {
        super(appId, activityProvider);
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(activityProvider, "activityProvider");
        this.f208312g = 15;
        this.f208313h = new g(this);
    }
}
