package o25;

import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MvvmContactListUI f316092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MvvmContactListUI mvvmContactListUI) {
        super(0);
        this.f316092d = mvvmContactListUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f316092d.getIntent().getBooleanExtra("INTENT_KEY_KEEP_ACTIVITY_WHEN_BACK_PRESSED", false));
    }
}
