package fe2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewStub f228101e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ td2.c f228102f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(l5 l5Var, ViewStub viewStub, td2.c cVar) {
        super(0);
        this.f228100d = l5Var;
        this.f228101e = viewStub;
        this.f228102f = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f228100d.f389182b;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        View viewInflate = this.f228101e.inflate();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        td2.c cVar = this.f228102f;
        return new d62.q((MMActivity) appCompatActivity, (ViewGroup) viewInflate, cVar, cVar);
    }
}
