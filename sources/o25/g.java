package o25;

import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MvvmContactListUI f316098d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(MvvmContactListUI mvvmContactListUI) {
        super(0);
        this.f316098d = mvvmContactListUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f316098d.getIntent().getBooleanExtra("INTENT_KEY_PUSH_DOWN_OUT_ANIMATION", false));
    }
}
