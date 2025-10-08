package pb3;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class o0 implements ws4.a {

    /* renamed from: a, reason: collision with root package name */
    public final List f326466a;

    /* renamed from: b, reason: collision with root package name */
    public final int f326467b;

    /* renamed from: c, reason: collision with root package name */
    public final List f326468c;

    /* renamed from: d, reason: collision with root package name */
    public final List f326469d;

    /* renamed from: e, reason: collision with root package name */
    public final int f326470e;

    public o0(List latestList, int i16, List diffActionList, List submitTypeList, int i17) {
        kotlin.jvm.internal.o.g(latestList, "latestList");
        kotlin.jvm.internal.o.g(diffActionList, "diffActionList");
        kotlin.jvm.internal.o.g(submitTypeList, "submitTypeList");
        this.f326466a = latestList;
        this.f326467b = i16;
        this.f326468c = diffActionList;
        this.f326469d = submitTypeList;
        this.f326470e = i17;
    }

    @Override // ws4.a
    public String getKey() {
        return "MvvmListPendingData";
    }

    @Override // ws4.a
    public ws4.a mergeEvent(ws4.a newEvent) {
        kotlin.jvm.internal.o.g(newEvent, "newEvent");
        o0 o0Var = (o0) newEvent;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f326469d);
        arrayList.addAll(o0Var.f326469d);
        return new o0(o0Var.f326466a, o0Var.f326467b, o0Var.f326468c, arrayList, this.f326470e + 1);
    }

    public /* synthetic */ o0(List list, int i16, List list2, List list3, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(list, i16, list2, list3, (i18 & 16) != 0 ? 0 : i17);
    }
}
