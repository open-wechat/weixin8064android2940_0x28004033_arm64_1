package g35;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;
import ft4.f;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import x25.l0;

/* loaded from: classes.dex */
public class d extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        l0 l0Var;
        super.onBeforeFinish(intent);
        f fVarD3 = D3();
        if (fVarD3 == null || (l0Var = (l0) fVarD3.getState()) == null || !l0Var.e()) {
            return;
        }
        LinkedList linkedList = l0Var.f419610o;
        Intent intent2 = new Intent();
        intent2.putExtra("Select_Conv_User", x8.c1(linkedList, ","));
        getActivity().setResult(-1, intent2);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new c(this));
        }
    }
}
