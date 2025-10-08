package o25;

import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import hl.i1;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MvvmContactListUI f316099d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MvvmContactListUI mvvmContactListUI) {
        super(0);
        this.f316099d = mvvmContactListUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = MvvmContactListUI.f196108i;
        return new i1(this.f316099d.getContentView());
    }
}
