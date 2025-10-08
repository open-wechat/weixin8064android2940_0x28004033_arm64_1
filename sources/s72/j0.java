package s72;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFeedExptCommentRecyclerView;
import com.tencent.mm.plugin.finder.live.widget.manager.FinderLiveMsgLinearLayoutManager;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import wq4.an0;
import wq4.g21;
import wq4.p36;
import wq4.v61;

/* loaded from: classes2.dex */
public final class j0 extends u42.c implements u42.h {

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f353022e;

    /* renamed from: f, reason: collision with root package name */
    public FinderLiveFeedExptCommentRecyclerView f353023f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f353024g;

    /* renamed from: h, reason: collision with root package name */
    public od2.i2 f353025h;

    /* renamed from: i, reason: collision with root package name */
    public long f353026i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f353027m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f353028n;

    /* renamed from: o, reason: collision with root package name */
    public int f353029o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353028n = true;
    }

    public static final void M3(j0 j0Var) {
        View view;
        v42.g gVar;
        j0Var.getClass();
        Intent intent = new Intent();
        c75.s0 s0Var = j0Var.f369882d.f369890i;
        if (s0Var == null || (view = s0Var.itemView) == null || (gVar = (v42.g) j0Var.B3(v42.g.class)) == null) {
            return;
        }
        ((v32.o) gVar).M3(view, intent);
    }

    @Override // u42.c
    public void C3() {
        c75.s0 s0Var = this.f369882d.f369890i;
        ViewGroup viewGroup = s0Var != null ? (ViewGroup) s0Var.n(R.id.djv) : null;
        this.f353022e = viewGroup;
        this.f353023f = viewGroup != null ? (FinderLiveFeedExptCommentRecyclerView) viewGroup.findViewById(R.id.dju) : null;
        ViewGroup viewGroup2 = this.f353022e;
        this.f353024g = viewGroup2 != null ? (ViewGroup) viewGroup2.findViewById(R.id.djx) : null;
    }

    @Override // u42.c
    public void D3() {
        FinderItem feedObject;
        an0 styleInfo;
        p36 p36Var;
        FinderItem feedObject2;
        an0 styleInfo2;
        p36 p36Var2;
        Context context;
        this.f353028n = true;
        b2 b2Var = (b2) A3(b2.class);
        int integer = 0;
        boolean z16 = b2Var != null ? b2Var.f352809i : false;
        this.f353027m = z16;
        if (!z16) {
            ViewGroup viewGroup = this.f353022e;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = this.f353022e;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        u uVar = (u) A3(u.class);
        od2.i2 i2Var = new od2.i2(uVar != null ? uVar.f353358o : null);
        i2Var.f318258n = new e0(this);
        this.f353025h = i2Var;
        FinderLiveFeedExptCommentRecyclerView finderLiveFeedExptCommentRecyclerView = this.f353023f;
        u42.g gVar = this.f369882d;
        if (finderLiveFeedExptCommentRecyclerView != null) {
            finderLiveFeedExptCommentRecyclerView.setAdapter(i2Var);
            c75.s0 s0Var = gVar.f369890i;
            finderLiveFeedExptCommentRecyclerView.setLayoutManager((s0Var == null || (context = s0Var.f20431e) == null) ? null : new FinderLiveMsgLinearLayoutManager(context));
            finderLiveFeedExptCommentRecyclerView.setMaxHeight(is4.a.b(finderLiveFeedExptCommentRecyclerView.getContext(), 112));
        }
        FinderLiveFeedExptCommentRecyclerView finderLiveFeedExptCommentRecyclerView2 = this.f353023f;
        if (finderLiveFeedExptCommentRecyclerView2 != null) {
            s65.a1.h(finderLiveFeedExptCommentRecyclerView2, new f0(this));
        }
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        int integer2 = ((baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null || (styleInfo2 = feedObject2.getStyleInfo()) == null || (p36Var2 = (p36) styleInfo2.getCustom(3)) == null) ? 0 : p36Var2.getInteger(2)) * 1000;
        com.tencent.mm.sdk.platformtools.m2.j("LiveConvertCommentUIController", "delayShowMs:" + integer2, null);
        if (integer2 > 0) {
            ViewGroup viewGroup3 = this.f353022e;
            if (viewGroup3 != null) {
                viewGroup3.setAlpha(0.0f);
            }
            u uVar2 = (u) A3(u.class);
            if (uVar2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j(uVar2.f353351e, "setBarrier true", null);
                uVar2.f353357n = true;
            }
            kotlinx.coroutines.x0 x0Var = gVar.f369888g;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new g0(integer2, this, null), 3, null);
                return;
            }
            return;
        }
        ViewGroup viewGroup4 = this.f353022e;
        if (viewGroup4 != null) {
            viewGroup4.setAlpha(1.0f);
        }
        if (this.f353028n) {
            this.f353028n = false;
            w0 w0Var = (w0) A3(w0.class);
            if (w0Var != null) {
                BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
                if (baseFinderFeed2 != null && (feedObject = baseFinderFeed2.getFeedObject()) != null && (styleInfo = feedObject.getStyleInfo()) != null && (p36Var = (p36) styleInfo.getCustom(3)) != null) {
                    integer = p36Var.getInteger(2);
                }
                w0Var.M3(3L, integer * 1000, "{comment_msg_cnt:" + this.f353029o + '}');
            }
        }
    }

    @Override // u42.c
    public void I3() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewGroup viewGroup = this.f353024g;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.f353027m = false;
        FinderLiveFeedExptCommentRecyclerView finderLiveFeedExptCommentRecyclerView = this.f353023f;
        if (finderLiveFeedExptCommentRecyclerView == null || (viewPropertyAnimatorAnimate = finderLiveFeedExptCommentRecyclerView.animate()) == null) {
            return;
        }
        viewPropertyAnimatorAnimate.cancel();
    }

    public final void N3() {
        Context context;
        Resources resources;
        String string;
        u uVar;
        boolean z16 = this.f353027m;
        if (z16) {
            String str = null;
            if (z16 && (uVar = (u) A3(u.class)) != null) {
                int i16 = uVar.f353353g;
                od2.i2 i2Var = this.f353025h;
                ArrayList arrayList = i2Var != null ? i2Var.f318257m : null;
                List list = uVar.f353354h;
                this.f353029o = list.size();
                if ((arrayList != null ? arrayList.size() : 0) < i16) {
                    int iMin = Math.min(list.size(), i16);
                    int size = arrayList != null ? arrayList.size() : 0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    List listI0 = ph5.n0.I0(list, iMin);
                    if (arrayList != null) {
                        arrayList.addAll(listI0);
                    }
                    od2.i2 i2Var2 = this.f353025h;
                    if (i2Var2 != null) {
                        i2Var2.notifyItemRangeInserted(size, Math.max(iMin - size, 0));
                    }
                    FinderLiveFeedExptCommentRecyclerView finderLiveFeedExptCommentRecyclerView = this.f353023f;
                    if (finderLiveFeedExptCommentRecyclerView != null) {
                        finderLiveFeedExptCommentRecyclerView.post(new h0(this));
                    }
                }
            }
            if (this.f353027m) {
                u uVar2 = (u) A3(u.class);
                List list2 = uVar2 != null ? uVar2.f353354h : null;
                int size2 = (list2 != null ? list2.size() : 0) - (uVar2 != null ? uVar2.f353353g : 5);
                if (size2 <= 0) {
                    return;
                }
                ViewGroup viewGroup = this.f353024g;
                TextView textView = viewGroup != null ? (TextView) viewGroup.findViewById(R.id.djw) : null;
                if (textView != null) {
                    sj.a(textView);
                }
                String strValueOf = size2 <= 99 ? String.valueOf(size2) : "99+";
                if (textView != null) {
                    c75.s0 s0Var = this.f369882d.f369890i;
                    if (s0Var != null && (context = s0Var.f20431e) != null && (resources = context.getResources()) != null && (string = resources.getString(R.string.dzs)) != null) {
                        str = String.format(string, Arrays.copyOf(new Object[]{strValueOf}, 1));
                        kotlin.jvm.internal.o.f(str, "format(...)");
                    }
                    textView.setText(str);
                }
                ViewGroup viewGroup2 = this.f353024g;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                ViewGroup viewGroup3 = this.f353024g;
                if (viewGroup3 != null) {
                    viewGroup3.setOnClickListener(new i0(this));
                }
            }
        }
    }

    @Override // u42.h
    public void onLiveMsg(g21 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        N3();
    }

    @Override // u42.h
    public void onLiveStart(v61 v61Var) {
        N3();
    }
}
