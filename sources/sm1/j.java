package sm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.br;

/* loaded from: classes4.dex */
public final class j extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f357369d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f357370e;

    public j(boolean z16) {
        this.f357369d = z16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ArrayList arrayList = this.f357370e;
        if (arrayList != null) {
            return 0 + arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        int iHashCode;
        a aVarV = v(i16);
        if (aVarV == null) {
            m2.e("MicroMsg.CouponAndGiftCardListAdapter", "[getItemId] position=" + i16 + " itemCount=" + getItemCount() + " }", null);
            return 0L;
        }
        String str = aVarV.f357318b;
        if (str == null) {
            str = "";
        }
        br brVar = aVarV.f357319c;
        String str2 = brVar != null ? brVar.f395851d : null;
        String strConcat = str.concat(str2 != null ? str2 : "");
        if (strConcat == null || strConcat.length() == 0) {
            iHashCode = aVarV.hashCode();
        } else {
            iHashCode = (strConcat + i16).hashCode();
        }
        return iHashCode;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        a aVarV = v(i16);
        if (aVarV != null) {
            return aVarV.f357317a;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015c  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r23, int r24) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sm1.j.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i16 != 0 ? (i16 == 1 || !(i16 == 2 || i16 == 3 || i16 == 4 || i16 != 5)) ? R.layout.f44390p7 : R.layout.f44406pn : R.layout.f44473ri, parent, false);
        if (this.f357369d) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.6f));
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v4/CardsAndOffersAdapter", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tencent/mm/plugin/card/ui/v4/CardsAndOffersAdapter$CardTicketVH;", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewInflate.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/card/ui/v4/CardsAndOffersAdapter", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tencent/mm/plugin/card/ui/v4/CardsAndOffersAdapter$CardTicketVH;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        kotlin.jvm.internal.o.d(viewInflate);
        return new i(viewInflate, i16);
    }

    public final a v(int i16) {
        ArrayList arrayList = this.f357370e;
        if (arrayList == null) {
            return null;
        }
        boolean z16 = false;
        if (i16 >= 0 && i16 < arrayList.size()) {
            z16 = true;
        }
        if (z16) {
            return (a) arrayList.get(i16);
        }
        return null;
    }
}
