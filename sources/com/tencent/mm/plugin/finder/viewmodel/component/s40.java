package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.oc0;

/* loaded from: classes2.dex */
public final class s40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127726d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s40(t40 t40Var) {
        super(0);
        this.f127726d = t40Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f127726d.findViewById(R.id.hps);
        TextView textView = (TextView) (oc0.f120146a.l() == 1 ? ((ViewStub) viewFindViewById.findViewById(R.id.f41926q82)).inflate() : ((ViewStub) viewFindViewById.findViewById(R.id.f41927q83)).inflate()).findViewById(R.id.qck);
        if (textView != null) {
            textView.setText(viewFindViewById.getResources().getString(R.string.f47810eo5));
        }
        return viewFindViewById;
    }
}
