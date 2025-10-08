package vn2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritBuffView;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePkCritBuffView f385081d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(LivePkCritBuffView livePkCritBuffView) {
        super(0);
        this.f385081d = livePkCritBuffView;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f385081d.f123972e;
        if (view != null) {
            return view.findViewById(R.id.i99);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
