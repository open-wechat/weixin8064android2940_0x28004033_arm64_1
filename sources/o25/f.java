package o25;

import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MvvmContactListUI f316097d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MvvmContactListUI mvvmContactListUI) {
        super(0);
        this.f316097d = mvvmContactListUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f316097d.getIntent().getIntExtra("KOrientation", -1));
    }
}
