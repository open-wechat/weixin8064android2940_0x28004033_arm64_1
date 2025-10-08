package fl3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerKeyboardChangeDemoUI;

/* loaded from: classes.dex */
public final class s2 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerKeyboardChangeDemoUI f231476d;

    public s2(RepairerKeyboardChangeDemoUI repairerKeyboardChangeDemoUI) {
        this.f231476d = repairerKeyboardChangeDemoUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        AppCompatActivity activity = this.f231476d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((nb3.d) d05.z.f207384a.a(activity).a(nb3.d.class)).K3(z16);
    }
}
