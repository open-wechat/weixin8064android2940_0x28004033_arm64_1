package uw0;

import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes8.dex */
public final class u0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f376389d;

    /* renamed from: e, reason: collision with root package name */
    public final MMSwitchBtn f376390e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(View item) {
        super(item);
        kotlin.jvm.internal.o.g(item, "item");
        View viewFindViewById = this.itemView.findViewById(R.id.f40666cu2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f376389d = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.nsy);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById2;
        this.f376390e = mMSwitchBtn;
        qd1.m.f335553l.a(mMSwitchBtn, (4090 & 2) != 0 ? null : Switch.class, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : Boolean.FALSE, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : new t0(this), (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
    }
}
