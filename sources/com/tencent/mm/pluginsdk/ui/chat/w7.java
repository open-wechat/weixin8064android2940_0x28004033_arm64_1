package com.tencent.mm.pluginsdk.ui.chat;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class w7 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a8 f180293a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(a8 a8Var, Looper looper) {
        super(looper);
        this.f180293a = a8Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        Bitmap bitmap;
        View view;
        View view2;
        a8 a8Var = this.f180293a;
        if (!((ChatFooter) a8Var.f179882l).s0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecentImageBubble", "[checkIfShow] is not support.", null);
            return;
        }
        ImageView imageView = a8Var.f179876f;
        if (imageView == null || a8Var.f179873c == null || (bitmap = a8Var.f179877g) == null || a8Var.f179878h == null || (view = a8Var.f179879i) == null || (view2 = a8Var.f179880j) == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
        boolean z16 = a8Var.f179881k;
        int i16 = z16 ? 83 : 85;
        int i17 = z16 ? 0 : 10;
        t7 t7Var = a8Var.f179882l;
        int yFromBottom = t7Var != null ? t7Var.getYFromBottom() : view2.getHeight();
        Rect rect = oj.f196301a;
        int i18 = a8Var.f179881k ? 0 : i17 + rect.right;
        int i19 = yFromBottom + rect.bottom;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentImageBubble", "recent bubble navbar height %s %s", Integer.valueOf(rect.right), Integer.valueOf(rect.bottom));
        Context context = a8Var.f179871a;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                try {
                    a8Var.f179878h.showAtLocation(view, i16, i18, i19);
                } catch (NullPointerException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RecentImageBubble", e16, "", new Object[0]);
                }
            }
        }
        new com.tencent.mm.sdk.platformtools.e4(new y7(a8Var), false).c(10000L, 10000L);
    }
}
