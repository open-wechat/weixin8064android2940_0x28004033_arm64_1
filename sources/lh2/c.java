package lh2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class c extends UIComponent implements u0 {

    /* renamed from: d */
    public sb3.b f298125d;

    /* renamed from: e */
    public sb3.b f298126e;

    /* renamed from: f */
    public final Map f298127f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f298127f = new HashMap();
    }

    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f298127f = new HashMap();
    }
}
