package cc2;

import android.app.Activity;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class n7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f22463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f22464e;

    public n7(e8 e8Var, Activity activity) {
        this.f22463d = e8Var;
        this.f22464e = activity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        g4Var.clear();
        e8.a(this.f22463d, g4Var, this.f22464e);
    }
}
