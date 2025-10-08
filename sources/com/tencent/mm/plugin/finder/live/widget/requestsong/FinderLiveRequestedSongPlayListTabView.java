package com.tencent.mm.plugin.finder.live.widget.requestsong;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.bv;
import k72.r0;
import ke2.s0;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import od2.y7;
import wq4.iq1;
import zd2.f5;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestedSongPlayListTabView;", "Landroid/widget/LinearLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "d", "Landroidx/recyclerview/widget/RecyclerView;", "getSongRv", "()Landroidx/recyclerview/widget/RecyclerView;", "songRv", "", "m", "Z", "getMarkNeedRefresh", "()Z", "setMarkNeedRefresh", "(Z)V", "markNeedRefresh", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveRequestedSongPlayListTabView extends LinearLayout {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f113045n = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final RecyclerView songRv;

    /* renamed from: e, reason: collision with root package name */
    public bv f113047e;

    /* renamed from: f, reason: collision with root package name */
    public r0 f113048f;

    /* renamed from: g, reason: collision with root package name */
    public y7 f113049g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f113050h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f113051i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean markNeedRefresh;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveRequestedSongPlayListTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public static final void a(FinderLiveRequestedSongPlayListTabView finderLiveRequestedSongPlayListTabView, r0 r0Var, iq1 iq1Var) {
        finderLiveRequestedSongPlayListTabView.getClass();
        ((g3) ((f5) r0Var.business(f5.class)).f443776g).i(iq1Var);
    }

    public final void b(x0 x0Var, boolean z16) {
        bv bvVar;
        r0 r0Var = this.f113048f;
        if (r0Var == null) {
            return;
        }
        if (z16 && (bvVar = this.f113047e) != null) {
            bvVar.e();
        }
        if (x0Var != null) {
            l.d(x0Var, null, null, new s0(this, r0Var, null), 3, null);
        }
    }

    public final boolean getMarkNeedRefresh() {
        return this.markNeedRefresh;
    }

    public final RecyclerView getSongRv() {
        return this.songRv;
    }

    public final void setMarkNeedRefresh(boolean z16) {
        this.markNeedRefresh = z16;
    }

    public /* synthetic */ FinderLiveRequestedSongPlayListTabView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveRequestedSongPlayListTabView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.dsl, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.f43276s71);
        o.f(viewFindViewById, "findViewById(...)");
        this.songRv = (RecyclerView) viewFindViewById;
    }
}
