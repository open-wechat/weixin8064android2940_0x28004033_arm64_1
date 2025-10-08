package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;
import com.tencent.mm.vfs.w6;
import java.util.function.BiConsumer;

/* loaded from: classes7.dex */
public final /* synthetic */ class n4$$d implements t4 {

    /* renamed from: a */
    public final /* synthetic */ n4 f135128a;

    /* renamed from: b */
    public final /* synthetic */ BiConsumer f135129b;

    /* renamed from: c */
    public final /* synthetic */ Runnable f135130c;

    public /* synthetic */ n4$$d(n4 n4Var, BiConsumer biConsumer, Runnable runnable) {
        this.f135128a = n4Var;
        this.f135129b = biConsumer;
        this.f135130c = runnable;
    }

    public final void a(String str, Bitmap bitmap, String str2) {
        n4 n4Var = this.f135128a;
        String strA = n4Var.A(n4Var.f135112g, "[uploadImageToCDN] download http picture error");
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(23449, strA);
            this.f135130c.run();
        } else {
            this.f135129b.accept(w6.i(str2, false), bitmap);
        }
    }
}
