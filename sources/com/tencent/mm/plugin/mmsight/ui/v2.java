package com.tencent.mm.plugin.mmsight.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;

/* loaded from: classes10.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f140638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140639e;

    public v2(SightCaptureUI sightCaptureUI, String str) {
        this.f140639e = sightCaptureUI;
        this.f140638d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f140638d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "DEBUG showCameraInfoImpl: %s", str);
        if (CaptureMMProxy.getInstance().getInt(com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, 0) == 1) {
            TextView textView = (TextView) this.f140639e.findViewById(R.id.oyh);
            textView.setVisibility(0);
            textView.setText(str);
        }
    }
}
