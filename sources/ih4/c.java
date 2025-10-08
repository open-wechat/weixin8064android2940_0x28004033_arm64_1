package ih4;

import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public static final c f270099d = new c();

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = i.f270105a;
        LinkedList<String> linkedList = new LinkedList((LinkedList) ((oh5.n) i.f270106b).getValue());
        m2.j("MicroMsg.WebCanvasPackageDownManager", "init appId size = " + linkedList.size(), null);
        for (String str : linkedList) {
            i iVar2 = i.f270105a;
            kotlin.jvm.internal.o.d(str);
            w8 w8VarA = iVar2.a(str, 0);
            if (w8VarA != null) {
                iVar2.b(str, w8VarA.field_version);
                int iN = ((r4) ((oh5.n) i.f270107c).getValue()).n("LastUseVersion_".concat(str), w8VarA.field_version);
                if (!(iN == w8VarA.field_version)) {
                    iVar2.b(str, iN);
                }
            }
        }
    }
}
