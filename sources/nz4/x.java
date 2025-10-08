package nz4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes13.dex */
public final class x extends ob3.a {

    /* renamed from: d */
    public boolean f315776d;

    /* renamed from: e */
    public boolean f315777e;

    /* renamed from: f */
    public boolean f315778f;

    /* renamed from: g */
    public boolean f315779g;

    /* renamed from: k6 */
    public boolean f315780k6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new w(this));
        }
    }
}
