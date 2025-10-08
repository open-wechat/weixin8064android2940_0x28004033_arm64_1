package hp2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.view.FinderPostOriginView;

/* loaded from: classes2.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f264177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(p0 p0Var) {
        super(0);
        this.f264177d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f264177d.f264162d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        PostMainUIC postMainUIC = (PostMainUIC) zVar.a((AppCompatActivity) context).a(PostMainUIC.class);
        wm2.m0 m0Var = postMainUIC.f115620t;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("postOriginWidget");
            throw null;
        }
        boolean z16 = postMainUIC.f115616p != null;
        long jS3 = postMainUIC.S3();
        FinderPostOriginView finderPostOriginView = m0Var.f393623e;
        finderPostOriginView.f123575w = jS3;
        finderPostOriginView.f123576x = z16;
        finderPostOriginView.d();
        return oh5.f0.f319900a;
    }
}
