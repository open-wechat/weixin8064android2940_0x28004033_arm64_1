package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.lh4;

/* loaded from: classes9.dex */
public final class t6 extends UIComponent implements f8 {

    /* renamed from: d, reason: collision with root package name */
    public lh4 f142644d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f142645e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerView f142646f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f142647g;

    /* renamed from: h, reason: collision with root package name */
    public int f142648h;

    /* renamed from: i, reason: collision with root package name */
    public final int f142649i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f142650m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f142651n;

    /* renamed from: o, reason: collision with root package name */
    public f8 f142652o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142645e = new ArrayList();
        this.f142647g = new LinkedList();
        this.f142648h = -1;
        this.f142649i = is4.a.f(activity, R.dimen.f36535df);
        this.f142650m = oh5.h.a(new o6(this));
        this.f142651n = oh5.h.a(new r6(activity));
    }

    public final WxRecyclerAdapter B3() {
        return (WxRecyclerAdapter) ((oh5.n) this.f142650m).getValue();
    }

    public final void C3(int i16) {
        ArrayList arrayList = this.f142645e;
        l6 l6Var = (l6) ph5.n0.Y(arrayList, this.f142648h);
        if (l6Var != null) {
            l6Var.f142463g = false;
            B3().notifyItemChanged(this.f142648h + B3().X(), 1);
        }
        l6 l6Var2 = (l6) ph5.n0.Y(arrayList, i16);
        if (l6Var2 != null) {
            l6Var2.f142464h = 0.0f;
            l6Var2.f142463g = true;
            B3().notifyItemChanged(B3().X() + i16, 1);
        }
        WxRecyclerView wxRecyclerView = this.f142646f;
        if (wxRecyclerView != null) {
            int iX = B3().X() + i16;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(iX));
            Collections.reverse(arrayList2);
            ie0.a.d(wxRecyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC", "selectMedia", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerView.b1(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC", "selectMedia", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        this.f142648h = i16;
    }

    @Override // com.tencent.mm.plugin.mv.ui.uic.f8
    public void select(int i16) {
        C3(i16);
        f8 f8Var = this.f142652o;
        if (f8Var != null) {
            f8Var.select(i16);
        }
    }
}
