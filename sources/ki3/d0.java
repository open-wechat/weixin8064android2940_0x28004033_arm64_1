package ki3;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes13.dex */
public final class d0 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f289994d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f289995e;

    /* renamed from: f, reason: collision with root package name */
    public fn0.b f289996f;

    /* renamed from: g, reason: collision with root package name */
    public RecordConfigProvider f289997g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f289998h;

    public d0(ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f289994d = parent;
        this.f289998h = (ViewGroup) parent.findViewById(R.id.pqw);
    }

    public final int a() {
        Bundle bundle;
        RecordConfigProvider recordConfigProvider = this.f289997g;
        int iPa = 0;
        int i16 = (recordConfigProvider == null || (bundle = recordConfigProvider.M) == null) ? 0 : bundle.getInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 0);
        int i17 = i16 >> 4;
        if (i17 == 2) {
            iPa = 1;
        } else if (i17 == 3) {
            iPa = ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Pa(yi3.h.f437076a.l());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditJumpThirdPlugin", "[getVideoSource] tecScene:" + i16 + " tecSceneShr:" + i17 + " videoSource:" + iPa, null);
        return iPa;
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        ViewGroup viewGroup = this.f289998h;
        if (i16 != 0) {
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
        } else {
            if (!this.f289995e || viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(0);
        }
    }
}
