package k72;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.v6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import od2.o1;
import qb2.ee;
import tw4.u7;
import zd2.d6;
import zd2.e6;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class a extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ o1 f286730d;

    /* renamed from: e */
    public final /* synthetic */ int f286731e;

    /* renamed from: f */
    public final /* synthetic */ f f286732f;

    /* renamed from: g */
    public final /* synthetic */ String f286733g;

    /* renamed from: h */
    public final /* synthetic */ String f286734h;

    /* renamed from: i */
    public final /* synthetic */ Integer f286735i;

    /* renamed from: m */
    public final /* synthetic */ ee f286736m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(o1 o1Var, int i16, f fVar, String str, String str2, Integer num, ee eeVar) {
        super(3);
        this.f286730d = o1Var;
        this.f286731e = i16;
        this.f286732f = fVar;
        this.f286733g = str;
        this.f286734h = str2;
        this.f286735i = num;
        this.f286736m = eeVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        Integer num;
        int iIntValue = ((Number) obj).intValue();
        List songInfoList = (List) obj2;
        LinkedList unComplianceList = (LinkedList) obj3;
        kotlin.jvm.internal.o.g(songInfoList, "songInfoList");
        kotlin.jvm.internal.o.g(unComplianceList, "unComplianceList");
        f fVar = this.f286732f;
        if (iIntValue == 0) {
            o1 o1Var = this.f286730d;
            ArrayList arrayList = o1Var.f318422h;
            int i16 = this.f286731e;
            arrayList.remove(i16);
            o1Var.notifyDataSetChanged();
            v6 v6Var = fVar.f286764p;
            if (v6Var != null) {
                int itemCount = o1Var.getItemCount();
                TextView textView = v6Var.R;
                if (textView != null) {
                    Context context = v6Var.f111497e;
                    textView.setText(itemCount > 0 ? context.getResources().getString(R.string.eiu, String.valueOf(itemCount)) : context.getResources().getString(R.string.eiu, "-"));
                }
            }
            if (kotlin.jvm.internal.o.b(this.f286733g, this.f286734h) && (num = this.f286735i) != null && i16 == num.intValue()) {
                jd2.d.a(jd2.d.f279352a, fVar.B3(), this.f286733g, 2, ((x0) fVar.business(x0.class)).f444313m, ((x0) fVar.business(x0.class)).f444317q.getLong(0), ((v0) fVar.business(v0.class)).f444185n, null, 64, null);
            }
            if (!unComplianceList.isEmpty()) {
                e6 e6Var = (e6) fVar.business(e6.class);
                e6Var.getClass();
                LinkedList linkedList = e6Var.f443756n;
                linkedList.clear();
                linkedList.addAll(unComplianceList);
                u7.g(fVar.B3(), fVar.B3().getResources().getString(R.string.efh));
            }
            qb2.s sVar = ((e6) fVar.business(e6.class)).f443751f;
            sVar.getClass();
            ee item = this.f286736m;
            kotlin.jvm.internal.o.g(item, "item");
            ArrayList arrayList2 = sVar.f334879b;
            try {
                Object obj4 = arrayList2.get(i16);
                kotlin.jvm.internal.o.f(obj4, "get(...)");
                ee eeVar = (ee) obj4;
                boolean zB = kotlin.jvm.internal.o.b(item.f334311a, eeVar.f334311a);
                androidx.lifecycle.j0 j0Var = sVar.f334878a;
                if (zB) {
                    Integer num2 = (Integer) j0Var.getValue();
                    int i17 = -1;
                    if (num2 == null) {
                        num2 = -1;
                    }
                    int iIntValue2 = num2.intValue();
                    arrayList2.remove(i16);
                    if (iIntValue2 > i16 && iIntValue2 != -1) {
                        i17 = iIntValue2 - 1;
                    } else if (iIntValue2 != i16) {
                        i17 = iIntValue2;
                    }
                    j0Var.postValue(Integer.valueOf(i17));
                }
                m2.j("FinderLiveAnchorMusicData", "deletesongItem item:" + item + " songList size:" + arrayList2.size() + ", locsongItem:" + eeVar + " , curPlayPos:" + j0Var, null);
            } catch (Exception e16) {
                j42.c.a(e16, "FinderLiveAnchorMusicData deletesongItem");
            }
            e6 e6Var2 = (e6) fVar.business(e6.class);
            String songName = item.f334311a;
            e6Var2.getClass();
            kotlin.jvm.internal.o.g(songName, "songName");
            ah0.v.c0(e6Var2.f443756n, new d6(songName));
            ArrayList arrayList3 = ((e6) fVar.business(e6.class)).f443751f.f334879b;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                v6 v6Var2 = fVar.f286764p;
                if (v6Var2 != null) {
                    v6Var2.R(false);
                }
            } else {
                o1Var.A(false);
            }
        } else {
            u7.g(fVar.B3(), fVar.B3().getResources().getString(R.string.ef4));
        }
        return oh5.f0.f319900a;
    }
}
