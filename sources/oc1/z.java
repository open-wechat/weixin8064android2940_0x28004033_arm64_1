package oc1;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f317831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f317832e;

    public z(Context context, boolean z16) {
        this.f317831d = context;
        this.f317832e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f317832e;
        Context context = this.f317831d;
        co.a.makeText(context, z16 ? context.getString(R.string.f46058kg) : context.getString(R.string.f46056ke), 0).show();
    }
}
