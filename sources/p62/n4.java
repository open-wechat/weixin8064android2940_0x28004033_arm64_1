package p62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class n4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f324986d;

    public n4(l8 l8Var) {
        this.f324986d = l8Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        g4Var.l(3, this.f324986d.getString(R.string.nlf), R.raw.download_regular, false);
    }
}
