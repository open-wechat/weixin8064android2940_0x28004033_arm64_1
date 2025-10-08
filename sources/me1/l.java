package me1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;

/* loaded from: classes9.dex */
public class l implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MRecyclerView f304439a;

    public l(MRecyclerView mRecyclerView) {
        this.f304439a = mRecyclerView;
    }

    @Override // me1.p
    public void a(View view, int i16, long j16) {
        MRecyclerView mRecyclerView = this.f304439a;
        n nVar = mRecyclerView.V1;
        if (nVar != null) {
            nVar.a(mRecyclerView, view, i16, j16);
        }
    }
}
