package com.tencent.mm.plugin.mmsight.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;

/* loaded from: classes10.dex */
public class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f140625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f140626e;

    public t2(u2 u2Var, String str) {
        this.f140626e = u2Var;
        this.f140625d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f140625d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "DEBUG showDebugInfo %s", str);
        if (CaptureMMProxy.getInstance().getInt(com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, 0) == 1) {
            TextView textView = (TextView) this.f140626e.f140634d.findViewById(R.id.oyh);
            textView.setVisibility(0);
            textView.setText(str);
        }
    }
}
