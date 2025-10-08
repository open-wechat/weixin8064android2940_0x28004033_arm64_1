package i52;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import vi2.p4;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f267125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ch0.j f267126e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context, ch0.j jVar) {
        super(0);
        this.f267125d = context;
        this.f267126e = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context it = this.f267125d;
        kotlin.jvm.internal.o.f(it, "$it");
        d05.z zVar = d05.z.f207384a;
        if (!(it instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        p4 p4Var = (p4) zVar.a((AppCompatActivity) it).a(p4.class);
        ch0.j jVar = this.f267126e;
        p4Var.onSceneEnd(jVar.f23797e, jVar.f23798f, jVar.f23799g, null);
        int i16 = c4.f198366n;
        b4 b4Var = new b4(it);
        b4Var.d(R.string.exk);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
