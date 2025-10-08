package pz2;

import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.n;
import r25.x;

/* loaded from: classes.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f331923d;

    /* renamed from: e */
    public final /* synthetic */ j f331924e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity appCompatActivity, j jVar) {
        super(0);
        this.f331923d = appCompatActivity;
        this.f331924e = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f331923d;
        j jVar = this.f331924e;
        return new x(appCompatActivity, (HashSet) ((n) jVar.f331935i).getValue(), (List) ((n) jVar.f331931e).getValue(), "", "", ((Boolean) ((n) jVar.f331934h).getValue()).booleanValue());
    }
}
