package c61;

import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import android.util.Base64;
import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.t3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import ph5.c1;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f19805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f19806e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(com.tencent.mm.plugin.appbrand.jsapi.l lVar, b0 b0Var) {
        super(3);
        this.f19805d = lVar;
        this.f19806e = b0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        byte[] bArr = (byte[]) obj;
        List techs = (List) obj2;
        List list = (List) obj3;
        kotlin.jvm.internal.o.g(techs, "techs");
        b0 b0Var = this.f19806e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f19805d;
        if (list != null) {
            list.toString();
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (true) {
                int i16 = 0;
                if (!it.hasNext()) {
                    break;
                }
                NdefMessage ndefMessage = (NdefMessage) it.next();
                Objects.toString(ndefMessage);
                NdefRecord[] records = ndefMessage.getRecords();
                kotlin.jvm.internal.o.f(records, "getRecords(...)");
                ArrayList arrayList2 = new ArrayList(records.length);
                int length = records.length;
                while (i16 < length) {
                    NdefRecord ndefRecord = records[i16];
                    kotlin.jvm.internal.o.d(ndefRecord);
                    Objects.toString(ndefRecord);
                    oh5.l lVar2 = new oh5.l("tnf", Short.valueOf(ndefRecord.getTnf()));
                    byte[] bArrEncode = Base64.encode(ndefRecord.getType(), 2);
                    kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
                    Charset UTF_8 = StandardCharsets.UTF_8;
                    kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
                    Iterator it5 = it;
                    oh5.l lVar3 = new oh5.l("type", new String(bArrEncode, UTF_8));
                    byte[] bArrEncode2 = Base64.encode(ndefRecord.getId(), 2);
                    kotlin.jvm.internal.o.f(bArrEncode2, "encode(...)");
                    Charset UTF_82 = StandardCharsets.UTF_8;
                    kotlin.jvm.internal.o.f(UTF_82, "UTF_8");
                    Map mapJ = c1.j(lVar2, lVar3, new oh5.l(d4.COL_ID, new String(bArrEncode2, UTF_82)));
                    mapJ.toString();
                    arrayList2.add(new oh5.l(mapJ, u3.e(ndefRecord.getPayload())));
                    i16++;
                    it = it5;
                }
                Iterator it6 = it;
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
                Iterator it7 = arrayList2.iterator();
                while (it7.hasNext()) {
                    arrayList3.add((Map) ((oh5.l) it7.next()).f319907d);
                }
                ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList2, 10));
                Iterator it8 = arrayList2.iterator();
                while (it8.hasNext()) {
                    arrayList4.add((ByteBuffer) ((oh5.l) it8.next()).f319908e);
                }
                oh5.l lVar4 = new oh5.l(arrayList3, arrayList4);
                lVar4.toString();
                arrayList.add(lVar4);
                it = it6;
            }
            oh5.l[] lVarArr = new oh5.l[1];
            ArrayList arrayList5 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it9 = arrayList.iterator();
            while (it9.hasNext()) {
                arrayList5.add((List) ((oh5.l) it9.next()).f319907d);
            }
            lVarArr[0] = new oh5.l("messages", arrayList5);
            Map mapK = c1.k(lVarArr);
            Iterator it10 = arrayList.iterator();
            int i17 = 0;
            while (it10.hasNext()) {
                Object next = it10.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                int i19 = 0;
                for (Object obj4 : (Iterable) ((oh5.l) next).f319908e) {
                    int i26 = i19 + 1;
                    if (i19 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    mapK.put("payload-" + i17 + '-' + i19, (ByteBuffer) obj4);
                    i19 = i26;
                }
                i17 = i18;
            }
            mapK.toString();
            HashMap map = new HashMap(mapK);
            if (t3.FAIL_SIZE_EXCEED_LIMIT == u3.d(lVar.getF139120e(), map, (s3) lVar.b(s3.class))) {
                m2.s("MicroMsg.AppBrand.JsApiStartNFCDiscovery", "invoke, convert NativeBuffer fail", null);
            } else {
                f fVar = (f) ((oh5.n) b0Var.f19771g).getValue();
                fVar.v(lVar);
                fVar.u(bArr, techs, map);
            }
        } else {
            f fVar2 = (f) ((oh5.n) b0Var.f19771g).getValue();
            fVar2.v(lVar);
            fVar2.u(bArr, techs, null);
        }
        return oh5.f0.f319900a;
    }
}
