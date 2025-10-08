package com.tencent.mm.plugin.finder.view;

import android.content.DialogInterface;
import com.tencent.mm.ui.widget.MMWebView;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class i implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ m f124331d;

    public i(m mVar) {
        this.f124331d = mVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m mVar = this.f124331d;
        mVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogWrapper", "onDismiss", null);
        MMWebView mMWebView = mVar.f124599h.f124277c;
        if (mMWebView != null) {
            mMWebView.setWebViewCallbackClient(null);
        }
        DialogInterface.OnDismissListener onDismissListener = mVar.f124598g;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(mVar.f124592a);
        }
        mVar.f124596e = false;
        mVar.f124600i.release();
    }
}
