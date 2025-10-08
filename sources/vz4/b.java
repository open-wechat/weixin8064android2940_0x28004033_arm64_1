package vz4;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.l5;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFileMvvmView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class b extends com.tencent.mm.ui.chatting.viewitems.g0 {

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f387598b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f387599c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f387600d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f387601e;

    /* renamed from: f, reason: collision with root package name */
    public ChattingFileMvvmView f387602f;

    public final b a(View view, boolean z16) {
        if (view == null) {
            return this;
        }
        super.create(view);
        View viewFindViewById = view.findViewById(R.id.sjj);
        this.f387602f = viewFindViewById instanceof ChattingFileMvvmView ? (ChattingFileMvvmView) viewFindViewById : null;
        View viewFindViewById2 = view.findViewById(R.id.ott);
        this.uploadingPB = viewFindViewById2 instanceof ProgressBar ? (ProgressBar) viewFindViewById2 : null;
        View viewFindViewById3 = view.findViewById(R.id.bqx);
        this.stateIV = viewFindViewById3 instanceof ImageView ? (ImageView) viewFindViewById3 : null;
        View viewFindViewById4 = view.findViewById(R.id.brc);
        this.userTV = viewFindViewById4 instanceof TextView ? (TextView) viewFindViewById4 : null;
        View viewFindViewById5 = view.findViewById(R.id.bkf);
        this.checkBox = viewFindViewById5 instanceof CheckBox ? (CheckBox) viewFindViewById5 : null;
        this.maskView = view.findViewById(R.id.bpa);
        View viewFindViewById6 = view.findViewById(R.id.a1l);
        this.f387598b = viewFindViewById6 instanceof LinearLayout ? (LinearLayout) viewFindViewById6 : null;
        l5.e(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.f387599c = (LinearLayout) this.convertView.findViewById(R.id.sk7);
        this.f387600d = (TextView) this.convertView.findViewById(R.id.sk9);
        this.f387601e = (WeImageView) this.convertView.findViewById(R.id.sk8);
        return this;
    }
}
