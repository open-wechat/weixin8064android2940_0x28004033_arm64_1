package ee2;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f220648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f220649f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r2 r2Var, String str, int i16) {
        super(0);
        this.f220647d = r2Var;
        this.f220648e = str;
        this.f220649f = i16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        r2 r2Var = this.f220647d;
        AppCompatActivity appCompatActivity = r2Var.f389177b;
        String string = this.f220648e;
        if (string == null) {
            string = appCompatActivity.getResources().getString(R.string.cla);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        u7.makeText(appCompatActivity, string, 0).show();
        td2.b bVar = r2Var.f389178c;
        if (bVar != null) {
            aj0.c.e(bVar, aj0.b.f3766i, null, 2, null);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("live_user_exit_reason", this.f220649f);
        td2.b bVar2 = r2Var.f389178c;
        if (bVar2 != null) {
            bVar2.statusChange(aj0.b.f3835x1, bundle);
        }
        return oh5.f0.f319900a;
    }
}
