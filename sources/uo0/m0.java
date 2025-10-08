package uo0;

import android.content.Context;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView;

/* loaded from: classes3.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f374595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DurationModifyTimelineView f374596e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(Context context, DurationModifyTimelineView durationModifyTimelineView) {
        super(0);
        this.f374595d = context;
        this.f374596e = durationModifyTimelineView;
    }

    @Override // di5.a
    public Object invoke() {
        sr0.y yVar = new sr0.y(this.f374595d);
        yVar.f358254a = new l0(this.f374596e);
        return yVar;
    }
}
