package nz3;

import com.tencent.mm.plugin.sns.storage.n2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.q;
import wq4.sy5;

/* loaded from: classes4.dex */
public final class o extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f315613d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(0);
        this.f315613d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$wsGroupStruct$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$wsGroupStruct$2");
        p pVar = this.f315613d;
        n2 n2VarP1 = pVar.p1();
        sy5 sy5Var = null;
        if (x8.M0(n2VarP1 != null ? n2VarP1.field_groupStrcut : null)) {
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$wsGroupStruct$2");
        } else {
            try {
                sy5 sy5Var2 = new sy5();
                n2 n2VarP12 = pVar.p1();
                kotlin.jvm.internal.o.d(n2VarP12);
                sy5Var2.parseFrom(n2VarP12.field_groupStrcut);
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$wsGroupStruct$2");
                sy5Var = sy5Var2;
            } catch (Exception e16) {
                m2.s("MicroMsg.Improve.SnsInfo", "parse SnsWsGroupStruct fail:%s", e16.getMessage());
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$wsGroupStruct$2");
        return sy5Var;
    }
}
