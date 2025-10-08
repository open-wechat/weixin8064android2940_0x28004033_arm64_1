package mw4;

import android.app.Instrumentation;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class j extends UIComponent {

    /* renamed from: d */
    public final g f307414d;

    /* renamed from: e */
    public final h f307415e;

    /* renamed from: f */
    public boolean f307416f;

    /* renamed from: g */
    public boolean f307417g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f307414d = new g(activity, this);
        this.f307415e = new h(activity, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onBeforeFinishAfterTransition() {
        super.onBeforeFinishAfterTransition();
        this.f307417g = true;
        Iterator it = d.f307406a.a(getActivity()).f307404e.iterator();
        while (it.hasNext()) {
            ow4.a aVar = (ow4.a) ((WeakReference) it.next()).get();
            if (aVar != null) {
                aVar.q();
                aVar.k(false);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f307416f) {
            this.f307416f = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
        this.f307416f = true;
        if (bundle != null && Build.VERSION.SDK_INT >= 29 && !getActivity().isFinishing()) {
            new Instrumentation().callActivityOnSaveInstanceState(getActivity(), new Bundle());
        }
        super.onStartActivityForResult(intent, i16, bundle);
    }
}
