package com.tencent.mm.plugin.finder.shortcuts;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import bl2.k;
import bl2.l;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import com.tencent.mm.view.drawer.RecyclerViewDrawerSquares;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/shortcuts/FinderShortcutsDrawer;", "Lcom/tencent/mm/view/drawer/RecyclerViewDrawer;", "Lw65/d;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderShortcutsDrawer extends RecyclerViewDrawer {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f118925z = 0;

    /* renamed from: y, reason: collision with root package name */
    public final View f118926y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderShortcutsDrawer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.view.drawer.RecyclerViewDrawer, w65.d
    public void a(float f16) {
        super.a(f16);
    }

    @Override // com.tencent.mm.view.drawer.RecyclerViewDrawer, w65.d
    public void b() {
        super.b();
    }

    @Override // com.tencent.mm.view.drawer.RecyclerViewDrawer, w65.d
    public void c(boolean z16, boolean z17, int i16) {
        super.c(z16, z17, i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderShortcutsDrawer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View viewInflate = ad.b(context).inflate(R.layout.f44879e24, getHeaderLayout());
        o.f(viewInflate, "inflate(...)");
        this.f118926y = viewInflate;
        Button btnCancel = (Button) viewInflate.findViewById(R.id.f40186b02);
        View btnAdd = (Button) viewInflate.findViewById(R.id.azw);
        TextView tvTitle = (TextView) viewInflate.findViewById(R.id.oqh);
        TextView tvDesc = (TextView) viewInflate.findViewById(R.id.f43638u34);
        TextView tvChannel = (TextView) viewInflate.findViewById(R.id.u2e);
        setId(R.id.svn);
        o.f(tvTitle, "tvTitle");
        sj.b(tvTitle);
        o.f(tvDesc, "tvDesc");
        sj.c(tvDesc);
        o.f(btnCancel, "btnCancel");
        sj.b(btnCancel);
        o.f(tvChannel, "tvChannel");
        sj.b(tvChannel);
        o.f(btnAdd, "btnAdd");
        k(btnAdd);
        k(btnCancel);
        Point pointB = nk.b(a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = z.f182616a;
        if (!z16) {
            i18 = i18 >= i17 ? i18 : i17;
        }
        setTopOffset(i18 - ((int) getContext().getResources().getDimension(R.dimen.anc)));
        setSquaresBackgroundResource(R.drawable.cyv);
        setEnableClickBackgroundToCloseDrawer(true);
        setBackgroundColorRes(R.color.a9e);
        setBackgroundResource(getBackgroundColorRes());
        setChangeBackgroundAlpha(false);
        RecyclerViewDrawerSquares squares = getSquares();
        ViewGroup.LayoutParams layoutParams = getSquares().getLayoutParams();
        layoutParams.height = -2;
        squares.setLayoutParams(layoutParams);
        btnAdd.setBackgroundResource(R.drawable.f37860jk);
        btnAdd.setOnClickListener(new k(this));
        btnCancel.setOnClickListener(new l(this));
    }

    public /* synthetic */ FinderShortcutsDrawer(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }
}
