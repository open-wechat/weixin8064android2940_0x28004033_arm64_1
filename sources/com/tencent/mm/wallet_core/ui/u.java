package com.tencent.mm.wallet_core.ui;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f200879d;

    public u(w wVar) {
        this.f200879d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewGroup viewGroup = (ViewGroup) this.f200879d.f200901n.findViewById(R.id.jc9);
        if (viewGroup != null) {
            viewGroup.sendAccessibilityEvent(128);
        }
    }
}
