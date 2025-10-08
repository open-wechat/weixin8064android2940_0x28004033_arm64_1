package wl2;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.hd0;

/* loaded from: classes2.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b f393407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f393407d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = this.f393407d;
        String str = bVar.f393408d;
        StringBuilder sb6 = new StringBuilder("invoke ecSourceReqStruct ");
        hd0 hd0Var = bVar.f393409e;
        sb6.append(hd0Var != null ? hd0Var.hashCode() : 0);
        sb6.append(' ');
        hd0 hd0Var2 = bVar.f393409e;
        sb6.append(ah0.v.t(hd0Var2 != null ? hd0Var2.getLong(0) : 0L));
        sb6.append(", ");
        hd0 hd0Var3 = bVar.f393409e;
        sb6.append(hd0Var3 != null ? hd0Var3.getString(1) : null);
        m2.j(str, sb6.toString(), null);
        return bVar.f393409e;
    }
}
