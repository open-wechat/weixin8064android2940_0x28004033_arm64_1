package cc2;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f22072e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(p8 p8Var, int i16) {
        super(1);
        this.f22071d = p8Var;
        this.f22072e = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [cc2.p8] */
    /* JADX WARN: Type inference failed for: r2v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.os.BaseBundle, android.os.Bundle] */
    @Override // di5.l
    public Object invoke(Object obj) {
        ?? arrayList;
        List list = (List) obj;
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (wk5.i0.m((String) obj2, "@chatroom", false, 2, null)) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = ph5.p0.f327427d;
        }
        arrayList2.addAll(arrayList);
        if (!arrayList2.isEmpty()) {
            aj0.b bVar = aj0.b.K4;
            ?? bundle = new Bundle();
            bundle.putInt("requestCode", this.f22072e);
            bundle.putBoolean("is_share_success", ph5.n0.X(arrayList2) != null);
            bundle.putStringArrayList("current_group_select", arrayList2);
            this.f22071d.j(bVar, bundle);
        }
        return oh5.f0.f319900a;
    }
}
