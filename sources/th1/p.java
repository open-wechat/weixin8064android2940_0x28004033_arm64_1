package th1;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f364517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f364518e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r3 f364519f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(long j16, v vVar, r3 r3Var) {
        super(1);
        this.f364517d = j16;
        this.f364518e = vVar;
        this.f364519f = r3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList linkedList;
        com.tencent.wechat.aff.affroam.f fVar = (com.tencent.wechat.aff.affroam.f) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f364517d;
        v vVar = this.f364518e;
        com.tencent.wechat.aff.affroam.g gVar = vVar.f364543m;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        int i16 = gVar.f202443g.f202603d;
        int size = (fVar == null || (linkedList = fVar.f202433d) == null) ? 0 : linkedList.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("deviceType", Long.valueOf(i16));
        linkedHashMap.put("conversationSize", Long.valueOf(size));
        m2.j(d05.o.TAG, "reportLoadData, extraInfoMap = " + linkedHashMap, null);
        d dVar = new d(e.f364444e, new u(jCurrentTimeMillis, linkedHashMap));
        ft4.f fVarJ3 = vVar.J3();
        if (fVarJ3 != null) {
            fVarJ3.v(dVar);
        }
        if (fVar == null) {
            m2.s(d05.o.TAG, "Get Restore Conversation Failed!", null);
            d2 d2Var = new d2(vVar.getString(R.string.mvj), null, vVar.getString(R.string.aby), new o(vVar));
            ft4.f fVarJ32 = vVar.J3();
            if (fVarJ32 != null) {
                fVarJ32.v(d2Var);
            }
        } else {
            v vVar2 = this.f364518e;
            d05.e.launch$default(vVar2, null, null, new n(fVar, vVar2, null), 3, null);
        }
        this.f364519f.dismiss();
        return oh5.f0.f319900a;
    }
}
