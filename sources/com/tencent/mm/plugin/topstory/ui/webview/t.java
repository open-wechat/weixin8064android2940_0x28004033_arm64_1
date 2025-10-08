package com.tencent.mm.plugin.topstory.ui.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class t implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f165272a;

    public t(l lVar, WeakReference weakReference) {
        this.f165272a = weakReference;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        Context context = (Context) this.f165272a.get();
        if (context == null || TextUtils.isEmpty(str2) || !w6.k(str2)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("sns_kemdia_path", str2);
        intent.putExtra("KFilterId", -1);
        intent.putExtra("Ksnsupload_source", 1);
        intent.putExtra("KBlockAdd", true);
        oq4.l.j(context, "sns", ".ui.SnsUploadUI", intent, null);
    }
}
