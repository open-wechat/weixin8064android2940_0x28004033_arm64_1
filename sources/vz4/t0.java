package vz4;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.l5;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingRecordMvvmView;

/* loaded from: classes7.dex */
public final class t0 extends com.tencent.mm.ui.chatting.viewitems.g0 {

    /* renamed from: b, reason: collision with root package name */
    public ChattingRecordMvvmView f387760b;

    public final t0 a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        super.create(view);
        this.f387760b = (ChattingRecordMvvmView) view.findViewById(R.id.skk);
        View viewFindViewById = view.findViewById(R.id.ott);
        this.uploadingPB = viewFindViewById instanceof ProgressBar ? (ProgressBar) viewFindViewById : null;
        View viewFindViewById2 = view.findViewById(R.id.bqx);
        this.stateIV = viewFindViewById2 instanceof ImageView ? (ImageView) viewFindViewById2 : null;
        View viewFindViewById3 = view.findViewById(R.id.brc);
        this.userTV = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        View viewFindViewById4 = view.findViewById(R.id.bkf);
        this.checkBox = viewFindViewById4 instanceof CheckBox ? (CheckBox) viewFindViewById4 : null;
        this.maskView = view.findViewById(R.id.bpa);
        l5.e(com.tencent.mm.sdk.platformtools.a3.f181960a);
        return this;
    }
}
