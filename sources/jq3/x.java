package jq3;

import android.content.Context;

/* loaded from: classes9.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eq3.r f282291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f282292e;

    public x(eq3.r rVar, Context context) {
        this.f282291d = rVar;
        this.f282292e = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        z.c(this.f282291d, this.f282292e, false);
    }
}
