package rm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wq4.os4;
import wq4.ps4;
import wq4.u84;

/* loaded from: classes4.dex */
public final class v0 extends c2 {

    /* renamed from: d */
    public ArrayList f347093d;

    /* renamed from: e */
    public ArrayList f347094e;

    /* renamed from: f */
    public ArrayList f347095f;

    /* renamed from: g */
    public w0 f347096g;

    /* renamed from: h */
    public w0 f347097h;

    /* renamed from: i */
    public w0 f347098i;

    /* renamed from: m */
    public final boolean f347099m;

    public v0(boolean z16) {
        this.f347099m = z16;
    }

    public final void A(String title) {
        kotlin.jvm.internal.o.g(title, "title");
        if (x8.K0(title)) {
            this.f347096g = null;
            return;
        }
        if (this.f347096g == null) {
            w0 w0Var = new w0();
            this.f347096g = w0Var;
            w0Var.f347101a = 0;
        }
        w0 w0Var2 = this.f347096g;
        kotlin.jvm.internal.o.d(w0Var2);
        w0Var2.f347102b = title;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        int size = this.f347096g != null ? 1 : 0;
        ArrayList arrayList = this.f347095f;
        if (arrayList != null) {
            size += arrayList.size();
        }
        ArrayList arrayList2 = this.f347093d;
        if (arrayList2 != null) {
            size += arrayList2.size();
        }
        if (this.f347097h != null) {
            size++;
        }
        ArrayList arrayList3 = this.f347094e;
        if (arrayList3 != null) {
            size += arrayList3.size();
        }
        return this.f347098i != null ? size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        int iHashCode;
        w0 w0VarV = v(i16);
        if (w0VarV == null) {
            m2.e("MicroMsg.CardTicketAdapter", "[getItemId] position=" + i16 + " itemCount=" + getItemCount() + " }", null);
            return 0L;
        }
        String str = w0VarV.f347102b;
        if (str == null) {
            str = "";
        }
        os4 os4Var = w0VarV.f347104d;
        String str2 = os4Var != null ? os4Var.f406771d : null;
        if (str2 == null) {
            str2 = "";
        }
        ps4 ps4Var = w0VarV.f347103c;
        String str3 = ps4Var != null ? ps4Var.f407604d : null;
        if (str3 == null) {
            str3 = "";
        }
        u84 u84Var = w0VarV.f347105e;
        String str4 = u84Var != null ? u84Var.f411404d : null;
        String str5 = str + str2 + str3 + (str4 != null ? str4 : "");
        if (str5 == null || str5.length() == 0) {
            iHashCode = w0VarV.hashCode();
        } else {
            iHashCode = (str5 + i16 + w0VarV.f347101a).hashCode();
        }
        return iHashCode;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        w0 w0VarV = v(i16);
        if (w0VarV != null) {
            return w0VarV.f347101a;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x01a6  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r14, int r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rm1.v0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? 0 : R.layout.qd : R.layout.rh : R.layout.qe : R.layout.ri, parent, false);
        if (this.f347099m) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.6f));
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v2/CardTicketAdapter", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tencent/mm/plugin/card/ui/v2/CardTicketVH;", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewInflate.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/card/ui/v2/CardTicketAdapter", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tencent/mm/plugin/card/ui/v2/CardTicketVH;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        kotlin.jvm.internal.o.d(viewInflate);
        return new r1(viewInflate, i16);
    }

    public final w0 v(int i16) {
        int size;
        ArrayList arrayList = this.f347095f;
        if (arrayList != null) {
            arrayList.size();
        }
        ArrayList arrayList2 = this.f347093d;
        if (arrayList2 != null) {
            arrayList2.size();
        }
        ArrayList arrayList3 = this.f347094e;
        if (arrayList3 != null) {
            arrayList3.size();
        }
        w0 w0Var = this.f347096g;
        if (w0Var == null) {
            size = -1;
        } else {
            if (i16 == 0) {
                return w0Var;
            }
            size = 0;
        }
        ArrayList arrayList4 = this.f347095f;
        if (arrayList4 != null) {
            if (i16 > size && i16 <= arrayList4.size() + size) {
                return (w0) arrayList4.get((i16 - size) - 1);
            }
            size += arrayList4.size();
        }
        ArrayList arrayList5 = this.f347093d;
        if (arrayList5 != null) {
            if (i16 > size && i16 <= arrayList5.size() + size) {
                return (w0) arrayList5.get((i16 - size) - 1);
            }
            size += arrayList5.size();
        }
        w0 w0Var2 = this.f347097h;
        if (w0Var2 != null && i16 == (size = size + 1)) {
            return w0Var2;
        }
        ArrayList arrayList6 = this.f347094e;
        if (arrayList6 != null) {
            if (i16 > size && i16 <= arrayList6.size() + size) {
                return (w0) arrayList6.get((i16 - size) - 1);
            }
            size += arrayList6.size();
        }
        w0 w0Var3 = this.f347098i;
        if (w0Var3 == null || i16 != size + 1) {
            return null;
        }
        return w0Var3;
    }

    public final int w(String cardId, int i16) {
        kotlin.jvm.internal.o.g(cardId, "cardId");
        if (i16 != 1) {
            ArrayList arrayList = this.f347094e;
            if (arrayList == null) {
                return 0;
            }
            Iterator it = arrayList.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                int i18 = i17 + 1;
                os4 os4Var = ((w0) it.next()).f347104d;
                if (kotlin.jvm.internal.o.b(os4Var != null ? os4Var.f406771d : null, cardId)) {
                    return i17;
                }
                i17 = i18;
            }
            return 0;
        }
        ArrayList arrayList2 = this.f347095f;
        int size = arrayList2 != null ? arrayList2.size() + 0 : 0;
        ArrayList arrayList3 = this.f347093d;
        if (arrayList3 == null) {
            return 0;
        }
        Iterator it5 = arrayList3.iterator();
        int i19 = 0;
        while (it5.hasNext()) {
            int i26 = i19 + 1;
            os4 os4Var2 = ((w0) it5.next()).f347104d;
            if (kotlin.jvm.internal.o.b(os4Var2 != null ? os4Var2.f406771d : null, cardId)) {
                return i19 + size;
            }
            i19 = i26;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "cardId"
            kotlin.jvm.internal.o.g(r8, r0)
            java.util.ArrayList r0 = r7.f347095f
            if (r0 == 0) goto Lc
            r0.size()
        Lc:
            java.util.ArrayList r0 = r7.f347093d
            r1 = 2
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L50
            java.util.Iterator r4 = r0.iterator()
        L17:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L4d
            java.lang.Object r5 = r4.next()
            rm1.w0 r5 = (rm1.w0) r5
            wq4.os4 r6 = r5.f347104d
            if (r6 == 0) goto L2a
            java.lang.String r6 = r6.f406771d
            goto L2b
        L2a:
            r6 = r3
        L2b:
            boolean r6 = wk5.i0.o(r6, r8, r2, r1, r3)
            if (r6 == 0) goto L17
            r0.remove(r5)
            boolean r8 = r0.isEmpty()
            if (r8 == 0) goto L49
            java.util.ArrayList r8 = r7.f347095f
            if (r8 == 0) goto L47
            kotlin.jvm.internal.o.d(r8)
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L49
        L47:
            r7.f347096g = r3
        L49:
            r7.notifyDataSetChanged()
            return
        L4d:
            r0.size()
        L50:
            java.util.ArrayList r0 = r7.f347094e
            if (r0 == 0) goto L84
            java.util.Iterator r4 = r0.iterator()
        L58:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L84
            java.lang.Object r5 = r4.next()
            rm1.w0 r5 = (rm1.w0) r5
            wq4.os4 r6 = r5.f347104d
            if (r6 == 0) goto L6b
            java.lang.String r6 = r6.f406771d
            goto L6c
        L6b:
            r6 = r3
        L6c:
            boolean r6 = wk5.i0.o(r6, r8, r2, r1, r3)
            if (r6 == 0) goto L58
            r0.remove(r5)
            boolean r8 = r0.isEmpty()
            if (r8 == 0) goto L81
            rm1.w0 r8 = r7.f347098i
            if (r8 != 0) goto L81
            r7.f347097h = r3
        L81:
            r7.notifyDataSetChanged()
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rm1.v0.x(java.lang.String):void");
    }

    public final void y(String title) {
        kotlin.jvm.internal.o.g(title, "title");
        if (x8.K0(title)) {
            this.f347097h = null;
            return;
        }
        if (this.f347097h == null) {
            w0 w0Var = new w0();
            this.f347097h = w0Var;
            w0Var.f347101a = 0;
        }
        w0 w0Var2 = this.f347097h;
        kotlin.jvm.internal.o.d(w0Var2);
        w0Var2.f347102b = title;
    }
}
