package b45;

import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.io.ByteArrayOutputStream;
import nt0.n8;

/* loaded from: classes7.dex */
public class f1 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f12072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f12073e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f12074f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12075g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f12076h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ byte[] f12077i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12078m;

    public f1(MsgRetransmitUI msgRetransmitUI, com.tencent.mm.pluginsdk.model.app.d dVar, String str, i8 i8Var, rn0.q qVar, String str2, byte[] bArr) {
        this.f12078m = msgRetransmitUI;
        this.f12072d = dVar;
        this.f12073e = str;
        this.f12074f = i8Var;
        this.f12075g = qVar;
        this.f12076h = str2;
        this.f12077i = bArr;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        String str2 = this.f12073e;
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f12072d;
        dVar.field_fileFullPath = str2;
        if (i16 == 0 && fVar != null) {
            dVar.field_offset = fVar.field_finishedLength;
            com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVar, new String[0]);
        }
        if (i16 == 0 && gVar != null && gVar.field_retCode == 0) {
            dVar.field_status = 199L;
            dVar.field_offset = dVar.field_totalLen;
            com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVar, new String[0]);
            i8 i8Var = this.f12074f;
            i8Var.C1(3);
            ((k8) n8.b().v()).sb(i8Var.getMsgId(), i8Var);
            rn0.q qVar = this.f12075g;
            Object obj = com.tencent.mm.pluginsdk.model.app.t0.J(qVar, qVar.f347415d, qVar.G, this.f12076h, this.f12073e, this.f12077i, this.f12078m.f197579J).second;
            if (obj != null) {
                MsgRetransmitUI.G6(this.f12076h, (Long) obj);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
