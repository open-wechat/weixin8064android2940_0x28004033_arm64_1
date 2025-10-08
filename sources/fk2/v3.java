package fk2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import t42.z7;
import wq4.h71;

/* loaded from: classes2.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h71 f230670d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(h71 h71Var) {
        super(1);
        this.f230670d = h71Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z7 z7Var;
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        y42.l0 l0Var = observer.f12658g;
        FinderJumpInfo finderJumpInfo = l0Var != null ? l0Var.f429607a : null;
        h71 h71Var = this.f230670d;
        boolean z16 = false;
        if (kotlin.jvm.internal.o.b(finderJumpInfo, (FinderJumpInfo) h71Var.getCustom(0))) {
            y42.l0 l0Var2 = observer.f12658g;
            if (l0Var2 != null && (z7Var = l0Var2.f429606J) != null && z7Var.f361404a) {
                z16 = true;
            }
            if (z16) {
                h71Var.set(1, 2);
            }
        }
        return oh5.f0.f319900a;
    }
}
