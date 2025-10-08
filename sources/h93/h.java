package h93;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;
import wq4.yf4;

/* loaded from: classes9.dex */
public abstract class h extends UIComponent implements b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public void B3(Object obj) {
    }

    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) {
        o.g(info, "info");
        o.g(animateData, "animateData");
    }

    public void D3(MultiTaskInfo obj, int i16) {
        o.g(obj, "obj");
    }

    public void E3() {
    }

    public void F3() {
    }

    public void G3() {
    }

    public void I3(MultiTaskInfo info, int i16) {
        o.g(info, "info");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
    }
}
