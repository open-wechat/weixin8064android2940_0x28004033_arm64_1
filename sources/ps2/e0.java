package ps2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes4.dex */
public final class e0 extends ob3.a {

    /* renamed from: d */
    public final String f330530d;

    /* renamed from: e */
    public long f330531e;

    /* renamed from: f */
    public String f330532f;

    /* renamed from: g */
    public boolean f330533g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.i f330534h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f330530d = "MicroMsg.FTS.FTSRelevantSearchUIC";
        this.f330532f = "";
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.o0(getActivity(), new c0(this));
        }
    }
}
