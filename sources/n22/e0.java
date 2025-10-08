package n22;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import i90.t0;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class e0 implements t0 {

    /* renamed from: a */
    public final /* synthetic */ AppCompatActivity f308272a;

    /* renamed from: b */
    public final /* synthetic */ Intent f308273b;

    public e0(AppCompatActivity appCompatActivity, Intent intent) {
        this.f308272a = appCompatActivity;
        this.f308273b = intent;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() throws JSONException {
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).yg(this.f308272a, this.f308273b);
    }
}
