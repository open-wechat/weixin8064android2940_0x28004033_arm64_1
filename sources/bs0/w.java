package bs0;

import com.tencent.mm.mj_template.sns.compose.widget.l7;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes6.dex */
public final class w implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f17683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f17684e;

    public w(d0 d0Var, kotlin.jvm.internal.c0 c0Var) {
        this.f17683d = d0Var;
        this.f17684e = c0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        List list = (List) obj;
        m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "onPreview: recommend end", null);
        d0 d0Var = this.f17683d;
        l7 l7Var = d0Var.f17610y;
        kotlin.jvm.internal.o.d(list);
        l7Var.d(list);
        kotlin.jvm.internal.c0 c0Var = this.f17684e;
        if (c0Var.f292771d) {
            d0.I3(d0Var);
            c0Var.f292771d = false;
        }
    }
}
