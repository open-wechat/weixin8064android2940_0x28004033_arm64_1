package com.tencent.mm.plugin.emojicapture.proxy;

import android.app.Notification;
import android.os.Build;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.service.MMService;
import eo.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s3.j0;
import s3.w1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/proxy/EmojiCaptureService;", "Lcom/tencent/mm/service/MMService;", "<init>", "()V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EmojiCaptureService extends MMService {

    /* renamed from: i, reason: collision with root package name */
    public final String f93062i = "MicroMsg.EmojiCaptureService";

    @Override // com.tencent.mm.service.MMService
    public void d() {
        super.d();
        m2.j(this.f93062i, "onCreate: ", null);
        if (h.c(26)) {
            j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
            j0Var.B.icon = R.drawable.c7v;
            j0Var.f(a3.f181960a.getString(R.string.f47045bv4));
            Notification notificationC = j0Var.c();
            o.f(notificationC, "build(...)");
            w1.a(this.f182722f, -2564, notificationC, Build.VERSION.SDK_INT >= 30 ? 64 : 0);
        }
    }

    @Override // com.tencent.mm.service.MMService
    public void e() {
        super.e();
        m2.j(this.f93062i, "onDestroy: ", null);
        this.f182722f.stopForeground(true);
    }
}
