package ot1;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.s0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import wq4.gg0;
import wq4.rf0;

/* loaded from: classes10.dex */
public class m extends pt1.b {

    /* renamed from: i */
    public final boolean f322280i;

    /* renamed from: m */
    public final boolean f322281m;

    /* renamed from: n */
    public final List f322282n;

    /* renamed from: o */
    public final String f322283o;

    public m(Context context, String str) {
        super(context);
        this.f322280i = true;
        this.f322281m = true;
        this.f322282n = new LinkedList();
        this.f322283o = "";
        this.f322283o = str;
    }

    @Override // pt1.b
    public void a() {
        super.a();
    }

    @Override // pt1.b
    public int c() {
        return 0;
    }

    @Override // pt1.b
    public int f() {
        return 0;
    }

    @Override // pt1.b
    public boolean g(int i16) {
        return true;
    }

    @Override // pt1.b
    public View j(int i16, View view, ViewGroup viewGroup) {
        boolean z16;
        gg0 gg0Var;
        l lVar = (l) view.getTag();
        pt1.i item = getItem(i16);
        if (lVar != null && item != null) {
            item.f330610i = this.f322281m;
            rf0 rf0Var = item.f330605d;
            if (rf0Var == null) {
                lVar.k(0);
                z16 = false;
            } else {
                lVar.f322232h.setText(rf0Var.f409004e);
                lVar.j(rf0Var.f409010n);
                if (!x8.K0(rf0Var.f409009m)) {
                    vu0.a aVarB = vu0.a.b();
                    String str = rf0Var.f409009m;
                    aVarB.h(str, lVar.f322230f, cu1.f.b("", str));
                }
                if (x8.K0(rf0Var.f409012p)) {
                    lVar.f322231g.setVisibility(8);
                } else {
                    vu0.a aVarB2 = vu0.a.b();
                    String str2 = rf0Var.f409012p;
                    aVarB2.h(str2, lVar.f322231g, cu1.f.b("", str2));
                    lVar.f322231g.setVisibility(0);
                }
                lVar.k(8);
                z16 = true;
            }
            if (!z16 && (gg0Var = item.f330603b) != null) {
                lVar.f322232h.setText(gg0Var.f399873f);
                if (ru1.k.c(gg0Var)) {
                    vu0.a.b().g("", lVar.f322230f);
                    lVar.f322230f.setImageResource(R.drawable.icon_002_cover);
                } else {
                    vu0.a aVarB3 = vu0.a.b();
                    String str3 = gg0Var.f399872e;
                    aVarB3.h(str3, lVar.f322230f, cu1.f.b(gg0Var.f399871d, str3));
                }
                boolean zB = pt1.g.b(gg0Var.f399877m, 2);
                if (!TextUtils.isEmpty(gg0Var.f399889y)) {
                    lVar.f322231g.setImageDrawable(null);
                    lVar.f322231g.setVisibility(0);
                    vu0.a aVarB4 = vu0.a.b();
                    String str4 = gg0Var.f399889y;
                    aVarB4.h(str4, lVar.f322231g, cu1.f.b("", str4));
                } else if (zB) {
                    lVar.f322231g.setVisibility(0);
                    lVar.f322231g.setImageResource(R.drawable.bhy);
                } else {
                    lVar.f322231g.setVisibility(8);
                }
                View view2 = lVar.f322233i;
                int i17 = ((LinkedList) this.f322282n).contains(gg0Var.f399871d) ? 0 : 8;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreMainAdapter", "getItemView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreMainAdapter", "getItemView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                lVar.j(!x8.K0(gg0Var.f399890z) ? gg0Var.f399890z : gg0Var.f399888x);
                String str5 = this.f322283o;
                if (!x8.K0(str5)) {
                    kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
                    View view3 = lVar.A;
                    aVar.pe(view3, "emoticon_album_cell");
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).xd(view3, 40, 10, false);
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(lVar.f322239o, "emoticon_album_cell_add");
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).xd(lVar.f322239o, 8, 10, false);
                    HashMap map = new HashMap();
                    map.put("pid", gg0Var.f399871d);
                    map.put("emoticon_type", 2);
                    map.put("emoticon_enter_scene", 0);
                    map.put("pos_id", Integer.valueOf(i16));
                    map.put("requestid", str5);
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Xd(view3, map);
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Xd(lVar.f322239o, map);
                }
            }
        }
        return view;
    }

    @Override // pt1.b
    public int k() {
        return 0;
    }

    @Override // pt1.b
    public c l(Context context, View view) {
        l lVar = new l(this, context, view);
        s0 s0Var = this.f330589f;
        WeButton weButton = lVar.f322239o;
        if (weButton != null) {
            weButton.setOnClickListener(new a(lVar, s0Var));
        }
        WeButton weButton2 = lVar.f322241q;
        if (weButton2 != null) {
            weButton2.setOnClickListener(new b(lVar, s0Var));
        }
        return lVar;
    }

    @Override // pt1.b
    public void o(int i16) {
    }

    @Override // pt1.b
    public void p(int i16) {
    }

    @Override // pt1.b
    public void q(int i16) {
    }

    public m(Context context) {
        super(context);
        this.f322280i = true;
        this.f322281m = true;
        this.f322282n = new LinkedList();
        this.f322283o = "";
    }
}
