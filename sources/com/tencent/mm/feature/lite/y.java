package com.tencent.mm.feature.lite;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes12.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3[] f63354d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f63355e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f63356f;

    public y(i iVar, r3[] r3VarArr, boolean z16, Context context) {
        this.f63354d = r3VarArr;
        this.f63355e = z16;
        this.f63356f = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        r3 r3VarP;
        if (this.f63355e) {
            Context context = this.f63356f;
            r3VarP = tw4.e1.P(context, context.getString(R.string.f46545yv), this.f63356f.getString(R.string.f46576zq), true, false, new x(this));
        } else {
            r3VarP = null;
        }
        this.f63354d[0] = r3VarP;
    }
}
