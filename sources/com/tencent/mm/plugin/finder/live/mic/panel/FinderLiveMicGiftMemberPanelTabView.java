package com.tencent.mm.plugin.finder.live.mic.panel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.i;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m92.e;
import m92.h;
import md2.k4;
import y92.q2;
import zd2.v0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicGiftMemberPanelTabView;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "d", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "getContributorRv", "()Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "contributorRv", "Lm92/h;", "n", "Lm92/h;", "getMemberAdapter", "()Lm92/h;", "setMemberAdapter", "(Lm92/h;)V", "memberAdapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveMicGiftMemberPanelTabView extends LinearLayout {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f105820q = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final WxRecyclerView contributorRv;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f105822e;

    /* renamed from: f, reason: collision with root package name */
    public final ProgressBar f105823f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f105824g;

    /* renamed from: h, reason: collision with root package name */
    public final View f105825h;

    /* renamed from: i, reason: collision with root package name */
    public final View f105826i;

    /* renamed from: m, reason: collision with root package name */
    public final e f105827m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public h memberAdapter;

    /* renamed from: o, reason: collision with root package name */
    public i f105829o;

    /* renamed from: p, reason: collision with root package name */
    public q2 f105830p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveMicGiftMemberPanelTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final boolean a() {
        if (!k4.f304092a.A1()) {
            i iVar = this.f105829o;
            if (iVar == null) {
                o.o("basePlugin");
                throw null;
            }
            if (!((v0) iVar.P0(v0.class)).Q) {
                return false;
            }
        }
        return true;
    }

    public final WxRecyclerView getContributorRv() {
        return this.contributorRv;
    }

    public final h getMemberAdapter() {
        return this.memberAdapter;
    }

    public final void setMemberAdapter(h hVar) {
        this.memberAdapter = hVar;
    }

    public /* synthetic */ FinderLiveMicGiftMemberPanelTabView(Context context, AttributeSet attributeSet, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveMicGiftMemberPanelTabView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dmi, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.qyz);
        o.f(viewFindViewById, "findViewById(...)");
        this.contributorRv = (WxRecyclerView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.dhl);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f105824g = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.imn);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f105823f = (ProgressBar) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.qgx);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f105822e = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.r0p);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f105825h = viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.l67);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f105826i = viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.f41827qz2);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f105827m = new e(viewFindViewById7);
    }
}
