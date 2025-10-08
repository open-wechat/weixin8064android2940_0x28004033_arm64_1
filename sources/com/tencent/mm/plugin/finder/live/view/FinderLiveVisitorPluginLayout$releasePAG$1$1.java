package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.rfx.RfxPagView;
import kotlin.Metadata;
import org.libpag.PAGView;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveVisitorPluginLayout$releasePAG$1$1 extends kotlin.jvm.internal.q implements di5.a {
    final /* synthetic */ View $it;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorPluginLayout$releasePAG$1$1(View view) {
        super(0);
        this.$it = view;
    }

    @Override // di5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m120invoke();
        return oh5.f0.f319900a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m120invoke() {
        View view = this.$it;
        PAGView pAGView = view instanceof PAGView ? (PAGView) view : null;
        if (pAGView != null) {
            pAGView.release();
        }
        View view2 = this.$it;
        RfxPagView rfxPagView = view2 instanceof RfxPagView ? (RfxPagView) view2 : null;
        if (rfxPagView != null) {
            rfxPagView.release();
        }
    }
}
