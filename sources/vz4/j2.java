package vz4;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;

/* loaded from: classes7.dex */
public final class j2 extends com.tencent.mm.ui.chatting.viewitems.g0 {

    /* renamed from: b, reason: collision with root package name */
    public FrameLayout f387684b;

    /* renamed from: c, reason: collision with root package name */
    public MvvmView f387685c;

    public final j2 a(View view, MvvmView mvvmView) {
        kotlin.jvm.internal.o.g(view, "view");
        super.create(view);
        this.f387684b = (FrameLayout) view.findViewById(R.id.a1l);
        View viewFindViewById = view.findViewById(R.id.ott);
        this.uploadingPB = viewFindViewById instanceof ProgressBar ? (ProgressBar) viewFindViewById : null;
        View viewFindViewById2 = view.findViewById(R.id.bqx);
        this.stateIV = viewFindViewById2 instanceof ImageView ? (ImageView) viewFindViewById2 : null;
        View viewFindViewById3 = view.findViewById(R.id.brc);
        this.userTV = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        View viewFindViewById4 = view.findViewById(R.id.bkf);
        this.checkBox = viewFindViewById4 instanceof CheckBox ? (CheckBox) viewFindViewById4 : null;
        this.maskView = view.findViewById(R.id.bpa);
        FrameLayout frameLayout = this.f387684b;
        if (frameLayout != null && mvvmView != null) {
            this.f387685c = mvvmView;
            frameLayout.addView(mvvmView);
        }
        return this;
    }
}
