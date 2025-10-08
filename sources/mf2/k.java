package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI;
import wq4.al2;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ al2 f304799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMemberFanListUI f304800e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(al2 al2Var, FinderMemberFanListUI finderMemberFanListUI) {
        super(0);
        this.f304799d = al2Var;
        this.f304800e = finderMemberFanListUI;
    }

    @Override // di5.a
    public Object invoke() {
        return new if2.d(this.f304799d, np2.c.e(this.f304800e), null, 4, null);
    }
}
