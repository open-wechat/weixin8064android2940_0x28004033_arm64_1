package oz2;

import android.content.Context;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;

/* loaded from: classes7.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AbsLabelUserDialog f323303d;

    /* renamed from: e */
    public final /* synthetic */ Context f323304e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AbsLabelUserDialog absLabelUserDialog, Context context) {
        super(0);
        this.f323303d = absLabelUserDialog;
        this.f323304e = context;
    }

    @Override // di5.a
    public Object invoke() {
        return new e(this.f323303d, this.f323304e);
    }
}
