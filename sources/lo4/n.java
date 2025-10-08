package lo4;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import bv4.w;
import java.util.ArrayList;
import java.util.List;

@cv4.b
/* loaded from: classes6.dex */
public class n extends w {

    /* renamed from: d, reason: collision with root package name */
    public Handler f298939d;

    /* renamed from: e, reason: collision with root package name */
    public final List f298940e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f298941f = new m(this);

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        List list = this.f298940e;
        ((ArrayList) list).add(new mo4.c());
        ((ArrayList) list).add(new mo4.b());
        Handler handler = new Handler(Looper.getMainLooper());
        this.f298939d = handler;
        handler.postDelayed(this.f298941f, 15000L);
    }
}
