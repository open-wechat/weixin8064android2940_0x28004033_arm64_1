package b45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes4.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f12182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f12183e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12184f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f12185g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(com.tencent.mm.ui.widget.dialog.r3 r3Var, AppCompatActivity appCompatActivity, int i16, List list) {
        super(0);
        this.f12182d = r3Var;
        this.f12183e = appCompatActivity;
        this.f12184f = i16;
        this.f12185g = list;
    }

    @Override // di5.a
    public Object invoke() {
        this.f12182d.setMessage(this.f12183e.getString(R.string.o0x, Integer.valueOf(this.f12184f + 1), Integer.valueOf(this.f12185g.size())));
        return oh5.f0.f319900a;
    }
}
