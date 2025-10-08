package r75;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public final class w0 extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) throws NoSuchFieldException, SecurityException {
        super.onCreateBefore(bundle);
        if (q0.f343063a.b().a() != null) {
            try {
                if (q1.f343076c == null) {
                    Field declaredField = View.class.getDeclaredField("mContext");
                    q1.f343076c = declaredField;
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.X2C.X2CViewCreator", e16, "prepareReflect", new Object[0]);
            }
            if (q1.f343076c != null) {
                ((rd5.t0) rd5.t0.f344539d).d(n1.f343058d, 0L, 300000L);
            }
        }
    }
}
