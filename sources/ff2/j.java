package ff2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public class j extends UIComponent {

    /* renamed from: d */
    public com.tencent.mm.protobuf.f f228684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public void B3() {
    }

    public void C3() {
    }

    public void D3(int i16, String str) {
    }

    public void E3(com.tencent.mm.protobuf.f fVar) {
        G3(fVar);
        I3();
    }

    public void F3() {
    }

    public void G3(com.tencent.mm.protobuf.f fVar) {
        this.f228684d = fVar;
    }

    public void I3() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        B3();
        C3();
        F3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
    }
}
