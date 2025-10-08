package ir0;

import android.content.Context;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class c extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f272073d;

    /* renamed from: e, reason: collision with root package name */
    public final i f272074e;

    /* renamed from: f, reason: collision with root package name */
    public TabLayout f272075f;

    /* renamed from: g, reason: collision with root package name */
    public f0 f272076g;

    /* renamed from: h, reason: collision with root package name */
    public final q2 f272077h;

    /* renamed from: i, reason: collision with root package name */
    public List f272078i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f272079m;

    /* renamed from: n, reason: collision with root package name */
    public final int f272080n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, x0 scope, i dataProvider, j jVar) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(dataProvider, "dataProvider");
        this.f272073d = scope;
        this.f272074e = dataProvider;
        this.f272078i = new ArrayList();
        this.f272080n = 1;
        setOrientation(1);
        setGravity(17);
        o0 o0Var = p1.f293214a;
        this.f272077h = kotlinx.coroutines.l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new b(context, this, jVar, null), 2, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            Result.Companion companion = Result.INSTANCE;
            q2 q2Var = this.f272077h;
            if (((kotlinx.coroutines.a) q2Var).a()) {
                o2.a(q2Var, null, 1, null);
            }
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }
}
