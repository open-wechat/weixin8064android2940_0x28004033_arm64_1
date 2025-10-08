package f72;

import android.graphics.RectF;
import com.tencent.mm.plugin.finder.live.controller.gamependant.GamePendantContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GamePendantContainer f226248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f226249e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f226250f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(GamePendantContainer gamePendantContainer, List list, List list2) {
        super(0);
        this.f226248d = gamePendantContainer;
        this.f226249e = list;
        this.f226250f = list2;
    }

    @Override // di5.a
    public Object invoke() {
        GamePendantContainer gamePendantContainer = this.f226248d;
        String str = gamePendantContainer.f105721d;
        StringBuilder sb6 = new StringBuilder("updateRect vertical from:");
        ArrayList arrayList = gamePendantContainer.f105722e;
        sb6.append(ph5.n0.e0(arrayList, ",", null, null, 0, null, null, 62, null));
        sb6.append(", horizontal from:");
        ArrayList arrayList2 = gamePendantContainer.f105723f;
        sb6.append(ph5.n0.e0(arrayList2, ",", null, null, 0, null, null, 62, null));
        m2.j(str, sb6.toString(), null);
        arrayList.clear();
        arrayList2.clear();
        List list = this.f226249e;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(gamePendantContainer.a((RectF) it.next()));
        }
        arrayList.addAll(arrayList3);
        List list2 = this.f226250f;
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(list2, 10));
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            arrayList4.add(gamePendantContainer.a((RectF) it5.next()));
        }
        arrayList2.addAll(arrayList4);
        m2.j(gamePendantContainer.f105721d, "updateRect vertical to:" + ph5.n0.e0(arrayList, ",", null, null, 0, null, null, 62, null) + ", horizontal to:" + ph5.n0.e0(arrayList2, ",", null, null, 0, null, null, 62, null), null);
        return oh5.f0.f319900a;
    }
}
