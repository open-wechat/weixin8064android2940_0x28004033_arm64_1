package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.scanner.i1;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oh5.f0;
import org.json.JSONException;
import ph5.d0;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ List f78050d;

    /* renamed from: e */
    public final /* synthetic */ List f78051e;

    /* renamed from: f */
    public final /* synthetic */ c0 f78052f;

    /* renamed from: g */
    public final /* synthetic */ int f78053g;

    /* renamed from: h */
    public final /* synthetic */ i f78054h;

    /* renamed from: i */
    public final /* synthetic */ String f78055i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(List list, List list2, c0 c0Var, int i16, i iVar, String str) {
        super(1);
        this.f78050d = list;
        this.f78051e = list2;
        this.f78052f = c0Var;
        this.f78053g = i16;
        this.f78054h = iVar;
        this.f78055i = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        List list = (List) obj;
        List list2 = this.f78051e;
        ArrayList arrayList = new ArrayList(d0.q(list2, 10));
        Iterator it = list2.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            i iVar = this.f78054h;
            if (!zHasNext) {
                List list3 = this.f78050d;
                list3.addAll(arrayList);
                HashMap map = new HashMap();
                map.put("results", list3);
                iVar.getClass();
                String str = z.f182616a;
                map.put("errno", 0);
                this.f78052f.a(this.f78053g, iVar.t("ok", map));
                return f0.f319900a;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            JsApiDetectImageCode$A8KeyRespData jsApiDetectImageCode$A8KeyRespData = null;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            gc5.z zVar = (gc5.z) next;
            int iA = i1.a(zVar.f237464e);
            String str2 = this.f78055i;
            kotlin.jvm.internal.o.d(str2);
            if (list != null) {
                jsApiDetectImageCode$A8KeyRespData = (JsApiDetectImageCode$A8KeyRespData) list.get(i16);
            }
            arrayList.add(iVar.C(str2, iA, zVar, jsApiDetectImageCode$A8KeyRespData));
            i16 = i17;
        }
    }
}
