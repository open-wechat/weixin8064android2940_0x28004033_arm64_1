package cc2;

import android.app.Activity;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class u7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f22682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f22683e;

    public u7(e8 e8Var, Activity activity) {
        this.f22682d = e8Var;
        this.f22683e = activity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        g4Var.clear();
        e8.a(this.f22682d, g4Var, this.f22683e);
    }
}
