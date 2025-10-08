package com.tencent.mm.plugin.remittance.mobile.ui;

import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f147429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f147430e;

    public w1(x1 x1Var, Bitmap bitmap) {
        this.f147430e = x1Var;
        this.f147429d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        x1 x1Var = this.f147430e;
        Bitmap bitmap = this.f147429d;
        if (bitmap != null) {
            x1Var.f147432a.E.setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, bitmap.getWidth() * 0.1f));
        } else {
            x1Var.f147432a.E.setImageResource(R.drawable.bhm);
        }
    }
}
