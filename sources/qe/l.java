package qe;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class l implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final l f335823a = new l();

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("SecondaryMenuDelegate_EnableSkylineTrace", String.valueOf((String) obj), null);
    }
}
