package hw2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class t implements dw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f265434a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dw2.x f265435b;

    public t(List list, dw2.x xVar) {
        this.f265434a = list;
        this.f265435b = xVar;
    }

    @Override // dw2.x
    public final void a(Map map) {
        StringBuilder sb6 = new StringBuilder("[getContact] usernameList=");
        sb6.append(this.f265434a);
        sb6.append(" result=");
        kotlin.jvm.internal.o.d(map);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(((String) entry.getKey()) + '=' + ((m) ((dw2.u) entry.getValue())).field_nickname);
        }
        sb6.append(arrayList);
        m2.j("GameLife.ContactService", sb6.toString(), null);
        this.f265435b.a(map);
    }
}
