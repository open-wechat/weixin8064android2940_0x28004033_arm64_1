package e5;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final i5.e f218570a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f218571b;

    /* renamed from: c, reason: collision with root package name */
    public final String f218572c;

    /* renamed from: d, reason: collision with root package name */
    public final p f218573d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f218574e;

    /* renamed from: f, reason: collision with root package name */
    public final Executor f218575f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f218576g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f218577h;

    public a(Context context, String str, i5.e eVar, p pVar, List list, boolean z16, o oVar, Executor executor, Executor executor2, boolean z17, boolean z18, boolean z19, Set set, String str2, File file) {
        this.f218570a = eVar;
        this.f218571b = context;
        this.f218572c = str;
        this.f218573d = pVar;
        this.f218574e = executor;
        this.f218575f = executor2;
        this.f218576g = z18;
        this.f218577h = z19;
    }

    public boolean a(int i16, int i17) {
        return !((i16 > i17) && this.f218577h) && this.f218576g;
    }
}
