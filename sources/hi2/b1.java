package hi2;

import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.model.s9;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class b1 implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f261776a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f261777b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f261778c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.d f261779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f261780e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f261781f;

    public b1(ArrayList arrayList, c1 c1Var, int i16, com.tencent.mm.plugin.finder.feed.model.d dVar, Intent intent, di5.a aVar) {
        this.f261776a = arrayList;
        this.f261777b = c1Var;
        this.f261778c = i16;
        this.f261779d = dVar;
        this.f261780e = intent;
        this.f261781f = aVar;
    }

    @Override // hi2.u
    public void a(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f261776a.addAll(dataList);
        ArrayList arrayList = this.f261776a;
        c1 c1Var = this.f261777b;
        c1Var.f261785b.b(new s9(arrayList, c1Var.f261785b.f102644a, this.f261778c, this.f261779d, null, 16, null), this.f261780e);
        di5.a aVar = this.f261781f;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
