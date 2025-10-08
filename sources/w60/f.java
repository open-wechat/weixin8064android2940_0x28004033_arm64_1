package w60;

import android.content.Context;
import com.tencent.mm.feature.openmsg.ui.OpenMsgHalfScreenDialog;
import com.tencent.mm.ui.nk;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ OpenMsgHalfScreenDialog f389119d;

    /* renamed from: e */
    public final /* synthetic */ Context f389120e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(OpenMsgHalfScreenDialog openMsgHalfScreenDialog, Context context) {
        super(0);
        this.f389119d = openMsgHalfScreenDialog;
        this.f389120e = context;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = OpenMsgHalfScreenDialog.f63374w;
        return Integer.valueOf(((int) (this.f389119d.Y() * 0.6d)) - nk.c(this.f389120e));
    }
}
