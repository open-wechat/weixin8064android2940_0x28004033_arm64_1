package rb4;

import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.plugin.vlog.ui.fake.VLogFakePlayActivity;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VLogFakePlayActivity f344082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f344083e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(VLogFakePlayActivity vLogFakePlayActivity, z zVar) {
        super(0);
        this.f344082d = vLogFakePlayActivity;
        this.f344083e = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        co.a.makeText(this.f344082d, "export over " + this.f344083e, 0).show();
        return f0.f319900a;
    }
}
