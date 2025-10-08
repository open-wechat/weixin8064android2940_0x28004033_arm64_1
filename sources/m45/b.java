package m45;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.h0;

/* loaded from: classes10.dex */
public final class b extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        c cVar = c.f302604a;
        Intent intent = getIntent();
        o.g(intent, "intent");
        Map mapB = cVar.b(intent);
        if (mapB != null) {
            h0.z(mapB.entrySet(), a.f302603d);
            cVar.a(getIntent());
        }
    }
}
