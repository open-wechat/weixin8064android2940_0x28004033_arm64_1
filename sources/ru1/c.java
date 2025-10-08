package ru1;

import android.app.Activity;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class c implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f349650d;

    public c(int i16, Activity activity, int i17) {
        this.f349650d = activity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Activity activity = this.f349650d;
        g4Var.g(1001, activity.getString(R.string.by5), R.raw.bottomsheet_icon_transmit);
        g4Var.g(1000, activity.getString(R.string.by6), R.raw.bottomsheet_icon_moment);
    }
}
