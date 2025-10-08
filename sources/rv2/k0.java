package rv2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class k0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f349863d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f349864e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f349865f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f349866g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f349867h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f349868i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public me1.p f349869m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ n0 f349870n;

    public k0(n0 n0Var, Context context) {
        this.f349870n = n0Var;
        this.f349863d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f349868i.size() + (!this.f349866g.isEmpty() ? 1 : 0) + (!this.f349867h.isEmpty() ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 >= 0 && i16 < getItemCount()) {
            LinkedList linkedList = this.f349866g;
            if (i16 == 0 && !linkedList.isEmpty()) {
                return Integer.MAX_VALUE;
            }
            if (i16 == getItemCount() - 1 && !this.f349867h.isEmpty()) {
                return 2147483646;
            }
            int i17 = i16 - (!linkedList.isEmpty() ? 1 : 0);
            if (i17 >= 0) {
                LinkedList linkedList2 = this.f349868i;
                if (i17 < linkedList2.size()) {
                    yt2.l lVar = (yt2.l) linkedList2.get(i17);
                    if (lVar != null && lVar.f439441e) {
                        return 1;
                    }
                    if (lVar != null && lVar.f439442f) {
                        return 2;
                    }
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r10, int r11) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rv2.k0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        if (i16 == Integer.MAX_VALUE) {
            if (this.f349864e == null) {
                this.f349864e = (ViewGroup) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cxf, viewGroup, false);
            }
            this.f349864e.removeAllViews();
            Iterator it = this.f349866g.iterator();
            while (it.hasNext()) {
                this.f349864e.addView((View) it.next());
            }
            return new m0(this.f349864e);
        }
        if (i16 != 2147483646) {
            Context context = this.f349863d;
            return i16 == 1 ? new m0(LayoutInflater.from(context).inflate(R.layout.f45211bi2, viewGroup, false)) : i16 == 2 ? new m0(LayoutInflater.from(context).inflate(R.layout.bg7, viewGroup, false)) : new m0(LayoutInflater.from(context).inflate(R.layout.f45209bi0, viewGroup, false));
        }
        if (this.f349865f == null) {
            this.f349865f = (ViewGroup) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cxf, viewGroup, false);
        }
        this.f349865f.removeAllViews();
        Iterator it5 = this.f349867h.iterator();
        while (it5.hasNext()) {
            this.f349865f.addView((View) it5.next());
        }
        return new m0(this.f349865f);
    }

    public final int v(int i16) {
        if (i16 >= 0) {
            LinkedList linkedList = this.f349868i;
            if (i16 < linkedList.size()) {
                int i17 = 0;
                for (int i18 = 0; i18 < i16 + 1; i18++) {
                    yt2.l lVar = (yt2.l) linkedList.get(i18);
                    if (!lVar.f439441e && !lVar.f439442f) {
                        i17++;
                    }
                }
                return i17;
            }
        }
        return i16;
    }

    public final void w(int i16, int i17, String str, String str2) {
        n0 n0Var = this.f349870n;
        int i18 = n0Var.U1 == 8762 ? 7 : 6;
        HashMap map = new HashMap();
        map.put("videoid", str2);
        com.tencent.mm.game.report.l.f(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, n0Var.U1, i16, i17, str, n0Var.V1, vd0.a.a(i18, map));
    }
}
