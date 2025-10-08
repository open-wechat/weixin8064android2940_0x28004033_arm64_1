package lf2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f298048a = new e();

    public final void a(Context context, String authorFinderUsername, long j16, String username) {
        o.g(context, "context");
        o.g(authorFinderUsername, "authorFinderUsername");
        o.g(username, "username");
        String string = context.getString(R.string.mqm);
        o.f(string, "getString(...)");
        String string2 = context.getString(R.string.mqk);
        o.f(string2, "getString(...)");
        d dVar = new d(context, authorFinderUsername, j16, username);
        i1 i1Var = new i1(context, 1, true);
        i1Var.q(string, 17, is4.a.b(context, 14));
        i1Var.f198461i = new a(1, context, string2);
        i1Var.f198469q = new b(1, dVar);
        i1Var.u();
    }
}
