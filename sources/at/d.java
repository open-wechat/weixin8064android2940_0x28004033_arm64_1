package at;

import com.tencent.mm.R;
import com.tencent.mm.feature.appmsg.ui.RecordDetailUI;
import com.tencent.mm.storage.i8;
import nt0.s9;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f9021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecordDetailUI f9023f;

    public d(i8 i8Var, boolean z16, RecordDetailUI recordDetailUI) {
        this.f9021d = i8Var;
        this.f9022e = z16;
        this.f9023f = recordDetailUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        i8 i8Var = this.f9021d;
        if (s9.e(i8Var)) {
            return;
        }
        boolean z16 = this.f9022e;
        RecordDetailUI recordDetailUI = this.f9023f;
        if (z16 && !s9.B(i8Var)) {
            g4Var.f(1, recordDetailUI.getString(R.string.lag));
        }
        if (z16 && recordDetailUI.getIntent().getIntExtra("from_scene", 0) == 0) {
            g4Var.f(2, recordDetailUI.getString(R.string.hjg));
        }
    }
}
