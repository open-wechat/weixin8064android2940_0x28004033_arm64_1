package at;

import android.app.Dialog;
import com.tencent.mm.storage.i8;
import oh3.g2;
import rd5.t0;

/* loaded from: classes7.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9018e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f9019f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Dialog f9020g;

    public c(String str, String str2, i8 i8Var, Dialog dialog) {
        this.f9017d = str;
        this.f9018e = str2;
        this.f9019f = i8Var;
        this.f9020g = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        g2.M(this.f9017d, this.f9018e, this.f9019f, false);
        ((t0) t0.f344539d).B(new b(this.f9020g));
    }
}
