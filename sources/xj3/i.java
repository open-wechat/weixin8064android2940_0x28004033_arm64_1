package xj3;

import ah0.v;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.lang.reflect.Proxy;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class i implements RecyclerView.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.a f424287d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f424288e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f424289f;

    public i(k kVar) throws IllegalArgumentException {
        this.f424289f = kVar;
        if (!RecyclerView.a.class.isInterface()) {
            throw new IllegalArgumentException("T must be an interface".toString());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(RecyclerView.a.class.getClassLoader(), new Class[]{RecyclerView.a.class}, v.f3297b);
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener");
        }
        this.f424287d = (RecyclerView.a) objNewProxyInstance;
        this.f424288e = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void V1(View p06) {
        o.g(p06, "p0");
        this.f424287d.V1(p06);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void h2(View view) {
        o.g(view, "view");
        if (this.f424288e) {
            this.f424288e = false;
            k kVar = this.f424289f;
            WxRecyclerView wxRecyclerView = kVar.f424297c;
            if (wxRecyclerView != null) {
                wxRecyclerView.post(new h(kVar));
            }
        }
    }
}
