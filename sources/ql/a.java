package ql;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public Bitmap f337851a;

    public static Bitmap a(Context context, Bitmap bitmap) {
        if (context == null || bitmap == null) {
            return null;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.notification_large_icon_height) - context.getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.a5x);
        return com.tencent.mm.sdk.platformtools.x.o0(com.tencent.mm.sdk.platformtools.x.N(bitmap, dimensionPixelSize, dimensionPixelSize, false, false), false, context.getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.a5w));
    }

    public final Bitmap b(String str, r6 r6Var) {
        try {
        } catch (Throwable th6) {
            m2.e("MicroMsg.NotificationAvatar", "loadAvatar err: " + th6, null);
        }
        if (r6Var == null) {
            return ((r4) ((lf3.h) n0.c(lf3.h.class))).Ba(str, 9);
        }
        if (r6Var.m()) {
            return com.tencent.mm.sdk.platformtools.x.H(r6Var.toString(), 96, 96);
        }
        return null;
    }
}
