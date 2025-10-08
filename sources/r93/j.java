package r93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f343589d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f343590e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f343591f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f343592g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e0 e0Var, String str, int i16, MultiTaskInfo multiTaskInfo) {
        super(0);
        this.f343589d = e0Var;
        this.f343590e = str;
        this.f343591f = i16;
        this.f343592g = multiTaskInfo;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar;
        e0 e0Var = this.f343589d;
        String str = this.f343590e;
        int i16 = this.f343591f;
        int iO3 = e0Var.O3(str, i16);
        ArrayList arrayList = e0Var.f343566g;
        if (iO3 >= 0) {
            arrayList.remove(iO3);
            WxRecyclerAdapter wxRecyclerAdapter = e0Var.f343576t;
            int iX = (wxRecyclerAdapter != null ? wxRecyclerAdapter.X() : 1) + iO3;
            WxRecyclerAdapter wxRecyclerAdapter2 = e0Var.f343576t;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyItemRemoved(iX);
            }
            int i17 = 0;
            if (arrayList.size() == 1) {
                e0Var.R3(((m93.a) arrayList.get(0)).f303648d, false, false);
            } else {
                e0Var.R3(null, true, false);
            }
            e0Var.L3();
            MultiTaskInfo multiTaskInfo = this.f343592g;
            if (multiTaskInfo == null) {
                if (str != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        m93.a aVar = (m93.a) next;
                        if (kotlin.jvm.internal.o.b(aVar.f303648d.field_id, str)) {
                            MultiTaskInfo multiTaskInfo2 = aVar.f303648d;
                            if (multiTaskInfo2.field_type == i16) {
                                multiTaskInfo = multiTaskInfo2;
                                break;
                            }
                        }
                        i17 = i18;
                    }
                    multiTaskInfo = null;
                } else {
                    multiTaskInfo = null;
                }
            }
            if (multiTaskInfo != null && (fVar = e0Var.f343573q) != null) {
                q93.i iVar = (q93.i) fVar;
                h93.h hVarC = iVar.c(multiTaskInfo);
                if (hVarC != null) {
                    hVarC.D3(multiTaskInfo, iO3);
                }
                String field_id = multiTaskInfo.field_id;
                kotlin.jvm.internal.o.f(field_id, "field_id");
                iVar.g(field_id);
                m2.j("MicroMsg.MultiTask.MinusScreenPanel", "onGridItemDelete, id:%s", multiTaskInfo.field_id);
            }
        }
        m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "DELETE, curSize: " + arrayList.size(), null);
        return oh5.f0.f319900a;
    }
}
