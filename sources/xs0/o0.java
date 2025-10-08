package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;

/* loaded from: classes6.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b2 f427423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(b2 b2Var) {
        super(0);
        this.f427423d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = this.f427423d;
        Activity context = b2Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Activity context2 = b2Var.getContext();
        k0 k0Var = new k0(b2Var);
        l0 l0Var = new l0(b2Var);
        m0 m0Var = new m0(b2Var);
        n0 n0Var = new n0(b2Var);
        EditorAudioView.a aVarN3 = b2Var.N3();
        kotlin.jvm.internal.o.g(context2, "context");
        return new ks0.e(context2, k0Var, l0Var, m0Var, n0Var, aVarN3);
    }
}
