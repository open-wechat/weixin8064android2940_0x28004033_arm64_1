package k72;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.widget.h7;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import org.json.JSONException;
import qb2.be;
import wq4.j47;
import wq4.sm1;
import wq4.su1;
import zd2.v0;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f286771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f286772e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f286773f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f286774g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j47 f286775h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ sm1 f286776i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f286777m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i16, m mVar, int i17, String str, j47 j47Var, sm1 sm1Var, di5.l lVar) {
        super(0);
        this.f286771d = i16;
        this.f286772e = mVar;
        this.f286773f = i17;
        this.f286774g = str;
        this.f286775h = j47Var;
        this.f286776i = sm1Var;
        this.f286777m = lVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        ArrayList arrayList;
        m mVar = this.f286772e;
        int i16 = this.f286771d;
        if (i16 < 0) {
            k4.f304092a.e3(mVar.B3(), "(DEBUG)\u83b7\u53d6 Tab \u5931\u8d25 " + i16);
        }
        StringBuilder sb6 = new StringBuilder("[getTabList onCgiBack] errType=");
        sb6.append(this.f286773f);
        sb6.append(" errCode=");
        sb6.append(i16);
        sb6.append(" errMsg=");
        sb6.append(this.f286774g);
        sb6.append(" tab type = ");
        j47 type = this.f286775h;
        sb6.append(type);
        sb6.append(" list size=");
        sm1 sm1Var = this.f286776i;
        sb6.append(sm1Var.getList(1).size());
        sb6.append(" hide recommend=");
        sb6.append(sm1Var.getBoolean(4));
        m2.j("FinderLiveAnchorSearchMusicController", sb6.toString(), null);
        List list = (List) ((v0) mVar.business(v0.class)).N3().f334762m.get(type);
        int size = list != null ? list.size() : 0;
        qb2.p pVarN3 = ((v0) mVar.business(v0.class)).N3();
        pVarN3.getClass();
        kotlin.jvm.internal.o.g(type, "type");
        List list2 = (List) pVarN3.f334762m.get(type);
        LinkedList<su1> list3 = sm1Var.getList(1);
        if (list3 != null) {
            arrayList = new ArrayList(ph5.d0.q(list3, 10));
            for (su1 su1Var : list3) {
                kotlin.jvm.internal.o.d(su1Var);
                arrayList.add(new be(su1Var, 0, pVarN3.h(su1Var) ? 51 : 0, 0, false, 24, null));
            }
        } else {
            arrayList = null;
        }
        StringBuilder sb7 = new StringBuilder("updateMusicListData size:");
        sb7.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        m2.j("FinderLiveAnchorMusicData", sb7.toString(), null);
        if (arrayList != null && list2 != null) {
            list2.addAll(arrayList);
        }
        pVarN3.f334761l.put(type, sm1Var.getByteString(2));
        pVarN3.f334760k.put(type, Integer.valueOf(sm1Var.getInteger(3)));
        boolean z16 = !sm1Var.getBoolean(4);
        int size2 = sm1Var.getList(1).size();
        List list4 = (List) ((v0) mVar.business(v0.class)).N3().f334762m.get(type);
        if (list4 == null || list4.isEmpty()) {
            h7 h7Var = mVar.f286821m;
            if (h7Var != null) {
                h7Var.W(list4 == null ? ph5.p0.f327427d : list4, type, z16);
            }
            m2.j("FinderLiveAnchorSearchMusicController", "updateMusicListView, musicList:" + list4, null);
        } else {
            h7 h7Var2 = mVar.f286821m;
            if (h7Var2 != null) {
                h7Var2.W(list4, type, z16);
            }
            od2.y yVar = (od2.y) ((LinkedHashMap) mVar.f286823o).get(type);
            if (yVar != null) {
                Integer num = (Integer) ((LinkedHashMap) ((v0) mVar.business(v0.class)).N3().f334760k).get(type);
                yVar.y(list4, num == null || num.intValue() != 0);
                yVar.notifyItemRangeInserted(size, size2);
            }
        }
        di5.l lVar = this.f286777m;
        if (lVar != null) {
            LinkedList list5 = sm1Var.getList(1);
            lVar.invoke(Integer.valueOf(list5 != null ? list5.size() : 0));
        }
        return oh5.f0.f319900a;
    }
}
