package ww;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class v0 {

    /* renamed from: a */
    public static final v0 f417734a = new v0();

    public final boolean a(bn4.b appMsg) {
        kotlin.jvm.internal.o.g(appMsg, "appMsg");
        bn4.a aVar = (bn4.a) appMsg.getCustom(appMsg.f17155e + 8);
        if (aVar == null) {
            return false;
        }
        int i16 = aVar.f437857d;
        return (((x8.K0(aVar.getString(i16 + 3)) || x8.K0(aVar.getString(i16 + 2))) && (x8.K0(aVar.w()) || x8.K0(aVar.B()))) || aVar.C() == 1) ? false : true;
    }

    public final bn4.b b(i8 i8Var) {
        bn4.b bVar = new bn4.b();
        String strJ = i8Var.j();
        if (strJ == null) {
            strJ = "";
        }
        bVar.fromXml(strJ);
        return bVar;
    }

    public final String c(bn4.b bVar) {
        bn4.a aVar = (bn4.a) bVar.getCustom(bVar.f17155e + 8);
        com.tencent.mm.pluginsdk.model.app.d dVarG = com.tencent.mm.pluginsdk.model.app.t0.g(aVar != null ? aVar.getString(aVar.f437857d + 1) : null);
        String str = dVarG != null ? dVarG.field_fileFullPath : null;
        return str == null ? "" : str;
    }
}
