package kp4;

import com.tencent.mm.autogen.mmdata.rpt.SendFileWithSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: a */
    public static final g f293499a = new g();

    /* renamed from: b */
    public static final HashMap f293500b = new HashMap();

    /* renamed from: c */
    public static final HashMap f293501c = new HashMap();

    public final void a(String str, i8 i8Var) {
        String strT;
        bn4.b bVar = new bn4.b();
        String str2 = "";
        if (str == null || n0.K(str)) {
            String strJ = i8Var != null ? i8Var.j() : null;
            if (strJ == null) {
                strJ = "";
            }
            bVar.fromXml(strJ);
            str = bVar.getString(bVar.f437858d + 2);
        }
        if (str == null || i8Var == null) {
            return;
        }
        Integer num = (Integer) f293500b.get(str);
        if (num == null) {
            num = 0;
        }
        o.d(num);
        int iIntValue = num.intValue();
        if (i8Var.getMsgId() > 0) {
            String strV0 = i8Var.V0();
            if (strV0 == null || n0.K(strV0)) {
                return;
            }
            m2.j("MicroMsg.FileSourceReporter", "reportSendStart " + str + ", " + iIntValue + ", " + i8Var.getMsgId() + ", " + i8Var.V0(), null);
            f293501c.put(new g73.a(i8Var.getMsgId(), i8Var.V0()), Integer.valueOf(iIntValue));
            SendFileWithSourceStruct sendFileWithSourceStruct = new SendFileWithSourceStruct();
            sendFileWithSourceStruct.f57282d = sendFileWithSourceStruct.b("ToUsername", i8Var.V0(), true);
            int i16 = bVar.f17155e;
            int i17 = i16 + 8;
            bn4.a aVar = (bn4.a) bVar.getCustom(i17);
            sendFileWithSourceStruct.f57283e = aVar != null ? aVar.getLong(aVar.f437857d + 0) : 0L;
            bn4.a aVar2 = (bn4.a) bVar.getCustom(i17);
            if (aVar2 != null && (strT = aVar2.t()) != null) {
                str2 = strT;
            }
            sendFileWithSourceStruct.f57284f = sendFileWithSourceStruct.b("FileExt", str2, true);
            sendFileWithSourceStruct.f57285g = iIntValue;
            sendFileWithSourceStruct.f57286h = sendFileWithSourceStruct.b("FileId", bVar.getString(i16 + 24) + '_' + i8Var.getCreateTime(), true);
            sendFileWithSourceStruct.k();
        }
    }

    public final void b(String str, int i16) {
        if (x8.K0(str)) {
            return;
        }
        HashMap map = f293500b;
        if (str == null) {
            str = "";
        }
        map.put(str, Integer.valueOf(i16));
    }
}
