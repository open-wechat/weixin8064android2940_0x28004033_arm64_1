package os4;

import android.content.res.Configuration;
import com.tencent.tinker.entry.ApplicationLike;

/* loaded from: classes11.dex */
public class f implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ApplicationLike f322179a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Configuration f322180b;

    public f(a aVar, ApplicationLike applicationLike, Configuration configuration) {
        this.f322179a = applicationLike;
        this.f322180b = configuration;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((sg0.q) nVar).Df(this.f322179a, this.f322180b);
        return false;
    }
}
