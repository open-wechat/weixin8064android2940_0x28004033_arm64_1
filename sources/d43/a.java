package d43;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import java.util.LinkedList;
import java.util.List;
import wq4.ae;
import wq4.zd;

/* loaded from: classes4.dex */
public class a extends h1 {

    /* renamed from: q, reason: collision with root package name */
    public final List f208105q;

    public a(LinkedList linkedList, int i16, int i17) {
        zd zdVar = new zd();
        zdVar.f415943d = linkedList;
        zdVar.f415944e = i16;
        zdVar.f415945f = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = zdVar;
        lVar.f66575b = new ae();
        lVar.f66577d = 2938;
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchfunctionoperate";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 1;
        k(lVar.a());
        this.f208105q = linkedList;
        m2.j("MicroMsg.CgiBatchFunctionOperate", "TpaCountry: %s", Integer.valueOf(i16));
    }
}
