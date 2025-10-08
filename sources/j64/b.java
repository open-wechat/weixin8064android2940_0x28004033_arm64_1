package j64;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASCommonFragment;
import kotlin.jvm.internal.h0;

/* loaded from: classes10.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f277652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f277653e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f277654f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f277655g;

    public b(h0 h0Var, e eVar, FragmentManager fragmentManager, VASCommonFragment vASCommonFragment) {
        this.f277652d = h0Var;
        this.f277653e = eVar;
        this.f277654f = fragmentManager;
        this.f277655g = vASCommonFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f277653e;
        View viewFindViewById = eVar.getActivity().findViewById(R.id.s1e);
        h0 h0Var = this.f277652d;
        h0Var.f292782d = viewFindViewById;
        eVar.G3(this.f277654f, (ViewGroup) h0Var.f292782d, this.f277655g);
    }
}
