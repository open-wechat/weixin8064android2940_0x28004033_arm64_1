package y42;

import com.tencent.mm.plugin.finder.convert.od;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f429732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f429733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(WeakReference weakReference, c75.s0 s0Var) {
        super(0);
        this.f429732d = weakReference;
        this.f429733e = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var = (c75.s0) this.f429732d.get();
        if (s0Var != null) {
            androidx.recyclerview.widget.c2 c2Var = s0Var.f20432f;
            WxRecyclerAdapter wxRecyclerAdapter = c2Var instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) c2Var : null;
            c75.r rVarS0 = wxRecyclerAdapter != null ? wxRecyclerAdapter.s0(s0Var.getItemViewType()) : null;
            od odVar = rVarS0 instanceof od ? (od) rVarS0 : null;
            if (odVar != null) {
                odVar.t(this.f429733e);
            }
            com.tencent.mm.sdk.platformtools.m2.s("Finder.JumperUtils", "adjust seekbar layout on highlight drawer close", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.JumperUtils", "holder is null, skip adjust seekbar layout", null);
        }
        return oh5.f0.f319900a;
    }
}
