package tz2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.f1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.searchLabel.LabelSearchUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import oz2.w4;

/* loaded from: classes10.dex */
public class v extends c2 implements a0 {
    public u A;

    /* renamed from: h, reason: collision with root package name */
    public final Context f368293h;

    /* renamed from: i, reason: collision with root package name */
    public p f368294i;

    /* renamed from: m, reason: collision with root package name */
    public f1 f368295m;

    /* renamed from: s, reason: collision with root package name */
    public final h3 f368301s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f368302t;

    /* renamed from: u, reason: collision with root package name */
    public final String f368303u;

    /* renamed from: v, reason: collision with root package name */
    public View.OnTouchListener f368304v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f368305w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f368306x;

    /* renamed from: y, reason: collision with root package name */
    public long f368307y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f368308z;

    /* renamed from: d, reason: collision with root package name */
    public boolean f368289d = true;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f368290e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f368291f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final List f368292g = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public int f368296n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f368297o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f368298p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f368299q = -1;

    /* renamed from: r, reason: collision with root package name */
    public HashMap f368300r = new HashMap();

    public v(Context context) {
        h3 h3Var = new h3();
        this.f368301s = h3Var;
        this.f368302t = false;
        this.f368303u = a3.j(R.string.f48203g90);
        this.f368304v = null;
        this.f368305w = false;
        this.f368306x = false;
        this.f368308z = true;
        this.A = null;
        this.f368293h = context;
        h3Var.field_labelID = -2000000;
        h3Var.field_isTemporary = true;
    }

    @Override // tz2.a0
    public void a() {
    }

    @Override // tz2.a0
    public void g() {
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ArrayList arrayList = this.f368290e;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        h3 h3Var = (h3) this.f368290e.get(i16);
        if (h3Var != null && h3Var.field_labelID == -1000000) {
            return 2;
        }
        if (h3Var != null && h3Var.field_labelID == -2000000) {
            return 3;
        }
        if (h3Var != null && h3Var.field_labelID == -3000000) {
            return 4;
        }
        HashMap map = this.f368300r;
        return (map == null || !map.containsKey(Integer.valueOf(h3Var.field_labelID)) || ((Integer) this.f368300r.get(Integer.valueOf(h3Var.field_labelID))).intValue() <= 0) ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x02ca  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r40, int r41) {
        /*
            Method dump skipped, instructions count: 1190
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tz2.v.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        if (i16 == 3) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44079d7, viewGroup, false);
            q qVar = new q(this, viewInflate);
            viewInflate.setTag(qVar);
            return qVar;
        }
        if (i16 == 2) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.a2d, viewGroup, false);
            r rVar = new r(this, viewInflate2);
            viewInflate2.setTag(rVar);
            return rVar;
        }
        if (i16 == 0) {
            View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.a2c, viewGroup, false);
            w4 w4Var = new w4(viewInflate3);
            viewInflate3.setTag(w4Var);
            return w4Var;
        }
        if (i16 == 1) {
            View viewInflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.a2e, viewGroup, false);
            t tVar = new t(this, viewInflate4);
            viewInflate4.setTag(tVar);
            return tVar;
        }
        if (i16 != 4) {
            return null;
        }
        View viewInflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.a2f, viewGroup, false);
        s sVar = new s(this, viewInflate5);
        viewInflate5.setTag(sVar);
        return sVar;
    }

    public h3 v(int i16) {
        ArrayList arrayList = this.f368290e;
        if (arrayList == null || i16 > arrayList.size()) {
            return null;
        }
        return (h3) this.f368290e.get(i16);
    }

    public void w() {
        if (this.A != null) {
            Intent intent = new Intent(this.f368293h, (Class<?>) LabelSearchUI.class);
            int i16 = this.f368296n;
            if (i16 == 1 || i16 == 3) {
                intent.putExtra("edit_mode_state", 1);
            } else {
                intent.putExtra("edit_mode_state", 0);
            }
            intent.putExtra("contact_has_choose_label_list", x8.c1(this.f368291f, ","));
            if (this.f368296n == 3) {
                intent.putExtra("contact_search_label_need_toast_after_choose", false);
                intent.putExtra("contact_search_label_enable_choose_empty_label", false);
                intent.putExtra("contact_search_label_choose_duplicate", true);
                intent.putExtra("contact_search_label_show_member_count", true);
            }
            this.A.a(intent);
            m2.j("MicroMsg.LabelAdapter", "gotoSearchPage: showSelectStatus:%d", Integer.valueOf(this.f368296n));
        }
    }

    public void x() {
        m2.j("MicroMsg.LabelAdapter", "resetStatus: ", null);
        ArrayList arrayList = this.f368291f;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f368297o = 0;
        this.f368298p = -1;
    }
}
