package cv;

import android.database.Cursor;
import gl.d4;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.oj;
import wq4.p23;

/* loaded from: classes4.dex */
public final class p0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final p0 f206301a = new p0();

    @Override // a65.a
    public Object call(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetBizLatestItemListResp");
            p23 p23Var = (p23) fVar2;
            LinkedList list = p23Var.f407011d;
            kotlin.jvm.internal.o.f(list, "list");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((oj) it.next()).f406595f));
            }
            int iHashCode = ph5.n0.B0(arrayList2).hashCode();
            Cursor cursorL = rj1.z0.ma().f4083d.l("BizFollowedContactDigest", new String[]{d4.COL_UPDATETIME}, null, null, null, null, d4.COL_UPDATETIME);
            if (cursorL != null) {
                try {
                    arrayList = new ArrayList();
                    while (cursorL.moveToNext()) {
                        arrayList.add(Long.valueOf(cursorL.getLong(0)));
                    }
                    ai5.b.a(cursorL, null);
                } finally {
                }
            } else {
                arrayList = new ArrayList();
            }
            if (iHashCode == ph5.n0.B0(arrayList).hashCode()) {
                w0 w0Var = w0.f206343a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterHelper", "there is no difference between saved and current data.", null);
            } else {
                LinkedList<oj> list2 = p23Var.f407011d;
                kotlin.jvm.internal.o.f(list2, "list");
                for (oj ojVar : list2) {
                    ak1.a aVar = new ak1.a();
                    kotlin.jvm.internal.o.d(ojVar);
                    aVar.field_bizUsername = ojVar.f406593d;
                    aVar.field_updateTime = ojVar.f406595f;
                    aVar.field_digest = ojVar.f406594e;
                    ak1.b bVarMa = rj1.z0.ma();
                    bVarMa.getClass();
                    ak1.a aVar2 = new ak1.a();
                    String str = aVar.field_bizUsername;
                    aVar2.field_bizUsername = str;
                    lt4.d0 d0VarI = gl.e1.f249079g.i();
                    d0VarI.f300465d = gl.e1.f249080h.j(str);
                    d0VarI.f300464c = "MicroMsg.SDK.BaseBizFollowedContactDigest";
                    ak1.a aVar3 = (ak1.a) d0VarI.a().o(bVarMa.f4083d, ak1.a.class);
                    if (aVar3 == null) {
                        bVarMa.insert(aVar);
                    } else if (aVar3.field_updateTime != aVar.field_updateTime) {
                        bVarMa.replace(aVar);
                    }
                }
            }
        } else {
            w0 w0Var2 = w0.f206343a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizFlutterHelper", "fetchContactMsgDigest error:" + fVar.f66520a + ' ' + fVar.f66521b, null);
        }
        return oh5.f0.f319900a;
    }
}
