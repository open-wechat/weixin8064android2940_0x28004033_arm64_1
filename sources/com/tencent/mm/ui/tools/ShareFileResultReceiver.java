package com.tencent.mm.ui.tools;

import android.os.Bundle;
import android.os.Handler;
import android.support.v4.os.ResultReceiver;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/ui/tools/ShareFileResultReceiver;", "Landroid/support/v4/os/ResultReceiver;", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ShareFileResultReceiver extends ResultReceiver {

    /* renamed from: g, reason: collision with root package name */
    public final String f196906g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareFileResultReceiver(Handler handler, String filePath) {
        super(handler);
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        this.f196906g = filePath;
    }

    @Override // android.support.v4.os.ResultReceiver
    public void a(int i16, Bundle bundle) {
        if (i16 != -1) {
            Integer numValueOf = Integer.valueOf(i16);
            String str = this.f196906g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "resultCode: %s, delete file %s", numValueOf, str);
            com.tencent.mm.vfs.w6.h(str);
        }
    }
}
