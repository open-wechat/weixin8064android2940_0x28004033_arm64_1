package mk4;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.n;
import wq4.mk5;

/* loaded from: classes6.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f305690d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f305690d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] bArr;
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) ((n) this.f305690d.f305693y).getValue();
        if (multiTaskInfo == null || (bArr = multiTaskInfo.field_data) == null) {
            return null;
        }
        mk5 mk5Var = new mk5();
        try {
            mk5Var.parseFrom(bArr);
        } catch (Throwable unused) {
            m2.e("MicroMsg.SearchMultiTaskHelperForUI", "taskData parse failed", null);
        }
        return mk5Var;
    }
}
