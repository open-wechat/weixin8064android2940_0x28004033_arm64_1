package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class m4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f191759d;

    /* renamed from: e */
    public final /* synthetic */ String f191760e;

    /* renamed from: f */
    public final /* synthetic */ n4 f191761f;

    public m4(n4 n4Var, Bitmap bitmap, String str) {
        this.f191761f = n4Var;
        this.f191759d = bitmap;
        this.f191760e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.f191759d;
        if (bitmap != null) {
            n4 n4Var = this.f191761f;
            if (this.f191760e.equals(n4Var.f191855c.f191959f.getTag(R.id.nvv))) {
                n4Var.f191855c.f191959f.setImageBitmap(u4.g(bitmap, n4Var.f191853a, n4Var.f191854b, !n4Var.f191855c.f191962i));
            }
        }
    }
}
