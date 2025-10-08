package com.tencent.mm.view.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import vs4.c;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B-\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/view/recyclerview/WxLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class WxLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final Context f200361v;

    public WxLinearLayoutManager(Context context) {
        super(context);
        this.f200361v = context;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void P(int i16, int i17) {
        super.P(i16, i17);
        m2.o("MicroMsg.WxLinearLayoutManager", "scrollToPositionWithOffset:" + i16 + " offset:" + i17, new Object[0]);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) throws Exception {
        Context context = this.f200361v;
        try {
            super.onLayoutChildren(w2Var, e3Var);
        } catch (IllegalArgumentException e16) {
            StringBuilder sb6 = new StringBuilder("onLayoutChildren ");
            sb6.append(context != null ? context.getClass().getName() : null);
            m2.n("MicroMsg.WxLinearLayoutManager", e16, sb6.toString(), new Object[0]);
        } catch (IndexOutOfBoundsException unused) {
            m2.e("MicroMsg.WxLinearLayoutManager", "meet a IOOBE in RecyclerView", null);
        } catch (Exception e17) {
            StringBuilder sb7 = new StringBuilder("onLayoutChildren ");
            sb7.append(context != null ? context.getClass().getName() : null);
            m2.n("MicroMsg.WxLinearLayoutManager", e17, sb7.toString(), new Object[0]);
            int i16 = z.f182623h;
            if ((i16 == 788529167 || i16 == 788529166) || c.a()) {
                throw e17;
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        super.scrollToPosition(i16);
        m2.o("MicroMsg.WxLinearLayoutManager", "scrollToPosition:" + i16, new Object[0]);
    }

    public WxLinearLayoutManager(Context context, int i16, boolean z16) {
        super(context, i16, z16);
        this.f200361v = context;
    }

    public WxLinearLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.f200361v = context;
    }
}
