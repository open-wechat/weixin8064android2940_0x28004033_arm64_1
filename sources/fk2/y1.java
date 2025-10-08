package fk2;

import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONObject;
import wq4.al2;
import wq4.yw4;

/* loaded from: classes2.dex */
public final class y1 extends r4 {

    /* renamed from: w, reason: collision with root package name */
    public int f230698w;

    /* renamed from: x, reason: collision with root package name */
    public yw4 f230699x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230698w = -1;
        this.f230523p = false;
    }

    @Override // fk2.r4
    public JSONObject C0(t4 record) {
        kotlin.jvm.internal.o.g(record, "record");
        return q22.e.f332550a.b(this.f230699x, this.f230698w, "poitab");
    }

    @Override // fk2.r4
    public void D0(String invokeSource) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        if (kotlin.jvm.internal.o.b(invokeSource, "onRelease")) {
            return;
        }
        super.D0(invokeSource);
    }

    @Override // fk2.r4, fk2.o0, h42.d
    public void o0() {
        super.o0();
        com.tencent.mm.sdk.platformtools.m2.j("FinderPoiTwoFeedFlowReporter", "onRelease", null);
    }

    @Override // fk2.r4, fk2.o0
    public void x0() {
        if (this.f230523p) {
            super.x0();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderPoiTwoFeedFlowReporter", "onInvisible", null);
        }
    }
}
