package rq0;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.widgets.MovieComposingPlayerCoverView;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f348376e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(c5 c5Var, AppCompatActivity appCompatActivity) {
        super(0);
        this.f348375d = c5Var;
        this.f348376e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        MovieComposingPlayerCoverView movieComposingPlayerCoverView = new MovieComposingPlayerCoverView(this.f348375d.getContext(), null, 0, 6, null);
        ad.b(this.f348376e).inflate(R.layout.dfn, movieComposingPlayerCoverView);
        return movieComposingPlayerCoverView;
    }
}
