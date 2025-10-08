package b22;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public class q extends UIComponent implements p {

    /* renamed from: d */
    public com.tencent.mm.protobuf.f f11289d;

    /* renamed from: e */
    public FrameLayout f11290e;

    /* renamed from: f */
    public e f11291f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public void B3(int i16, String str) {
    }

    public void C3(int i16, String str) {
    }

    public void D3() {
        e eVar = this.f11291f;
        if (eVar != null) {
            eVar.b(getActivity());
        }
    }

    public void E3() {
        FrameLayout frameLayout = (FrameLayout) getActivity().findViewById(R.id.io);
        this.f11290e = frameLayout;
        if ((frameLayout != null ? frameLayout.getChildCount() : -1) == 0 && (getActivity() instanceof x12.b)) {
            LayoutInflater.Factory activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.activity.base.config.IHeaderConfig");
            int iH2 = ((x12.b) activity).H2();
            if (iH2 > 0) {
                View viewInflate = ad.b(getActivity()).inflate(iH2, (ViewGroup) null);
                FrameLayout frameLayout2 = this.f11290e;
                if (frameLayout2 != null) {
                    frameLayout2.addView(viewInflate);
                }
            }
        }
    }

    public void F3(com.tencent.mm.protobuf.f fVar) {
        G3(fVar);
        I3();
    }

    public void G3(com.tencent.mm.protobuf.f fVar) {
        this.f11289d = fVar;
        e eVar = this.f11291f;
        if (eVar == null) {
            return;
        }
        eVar.f11260a = fVar;
    }

    public void I3() {
        a3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        LayoutInflater.Factory activity = getActivity();
        x12.a aVar = activity instanceof x12.a ? (x12.a) activity : null;
        this.f11291f = aVar != null ? aVar.getF96047r() : null;
        D3();
        E3();
    }

    public void p1() {
    }

    @Override // b22.p
    public String r1() {
        String strA;
        e eVar = this.f11291f;
        return (eVar == null || (strA = eVar.a()) == null) ? "" : strA;
    }

    public void setNormalStyle() {
    }
}
