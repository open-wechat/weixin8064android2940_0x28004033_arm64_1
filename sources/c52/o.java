package c52;

import com.tencent.mm.ui.widget.dialog.v1;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f19652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f19653e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f19654f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(i iVar, long j16, v1 v1Var) {
        super(1);
        this.f19652d = iVar;
        this.f19653e = j16;
        this.f19654f = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList reasons = (LinkedList) obj;
        kotlin.jvm.internal.o.g(reasons, "reasons");
        i iVar = this.f19652d;
        iVar.f19640d.addAll(reasons);
        iVar.f19641e = this.f19653e;
        iVar.notifyDataSetChanged();
        this.f19654f.q();
        return f0.f319900a;
    }
}
