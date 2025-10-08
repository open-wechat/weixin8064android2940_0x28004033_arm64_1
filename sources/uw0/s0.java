package uw0;

import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes8.dex */
public final class s0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f376381d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f376382e;

    /* renamed from: f, reason: collision with root package name */
    public final MMSwitchBtn f376383f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(View item) {
        super(item);
        kotlin.jvm.internal.o.g(item, "item");
        View viewFindViewById = this.itemView.findViewById(R.id.f40666cu2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f376381d = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.gcl);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f376382e = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.nsz);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById3;
        this.f376383f = mMSwitchBtn;
        qd1.m.f335553l.a(mMSwitchBtn, (4090 & 2) != 0 ? null : Switch.class, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : Boolean.FALSE, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : new r0(this), (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
    }
}
