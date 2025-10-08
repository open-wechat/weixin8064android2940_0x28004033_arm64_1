package vp3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import h90.h1;
import kotlin.jvm.internal.o;
import ug0.e;
import ug0.g;

/* loaded from: classes6.dex */
public final class c extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f385368d;

    /* renamed from: e, reason: collision with root package name */
    public final b f385369e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f385369e = new b(this);
    }

    public final void I3() {
        m2.j("MicroMsg.SettingsUserInfoStatusUIC", "unInitUserStatusListener", null);
        m mVarC = n0.c(h1.class);
        o.f(mVarC, "getService(...)");
        ug0.o oVar = (ug0.o) mVarC;
        if (!g.class.isAssignableFrom(j90.a.class)) {
            throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(oVar.getViewModel(), new e(oVar)).a(j90.a.class);
        o.f(c1VarA, "get(...)");
        b listener = this.f385369e;
        o.g(listener, "listener");
        ((j90.a) ((g) c1VarA)).f278645f.remove(listener);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.SettingsUserInfoStatusUIC", "initUserStatusListener", null);
        m mVarC = n0.c(h1.class);
        o.f(mVarC, "getService(...)");
        ug0.o oVar = (ug0.o) mVarC;
        if (!g.class.isAssignableFrom(j90.a.class)) {
            throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(oVar.getViewModel(), new e(oVar)).a(j90.a.class);
        o.f(c1VarA, "get(...)");
        b listener = this.f385369e;
        o.g(listener, "listener");
        ((j90.a) ((g) c1VarA)).f278645f.add(listener);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        I3();
    }
}
