package com.tencent.mm.plugin.scanner.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.view.MultiRectView;
import com.tencent.mm.sdk.platformtools.m2;
import fo3.i1;
import fo3.k1;
import fo3.l1;
import fo3.o1;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0005\u001a\u001b\u001c\u0002\u0006B\u001d\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017B%\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0018\u001a\u00020\t\u00a2\u0006\u0004\b\u0016\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\tR\"\u0010\u0011\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/widget/ScanProductMaskDecorView;", "Landroid/widget/FrameLayout;", "Lfo3/k1;", "callBack", "Loh5/f0;", "setScanProductCallBack", "Lfo3/l1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setScanProductOnItemClickListener", "", "getTotalProductCount", "m", "I", "getLastId", "()I", "setLastId", "(I)V", "lastId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "fo3/e1", "fo3/i1", "fo3/j1", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ScanProductMaskDecorView extends FrameLayout {

    /* renamed from: n, reason: collision with root package name */
    public static final HashMap f150407n = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public RecyclerView f150408d;

    /* renamed from: e, reason: collision with root package name */
    public ScanProductListLayout f150409e;

    /* renamed from: f, reason: collision with root package name */
    public i1 f150410f;

    /* renamed from: g, reason: collision with root package name */
    public float f150411g;

    /* renamed from: h, reason: collision with root package name */
    public k1 f150412h;

    /* renamed from: i, reason: collision with root package name */
    public int f150413i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int lastId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanProductMaskDecorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.d(context);
        this.lastId = -1;
        a();
    }

    public final void a() {
        m2.j("MicroMsg.ScanProductMaskDecorView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.boy, this);
        ScanProductListLayout scanProductListLayout = (ScanProductListLayout) viewInflate.findViewById(R.id.m_u);
        this.f150409e = scanProductListLayout;
        if (scanProductListLayout != null) {
            scanProductListLayout.setProductListCallBack(new o1(this));
        }
        this.f150408d = (RecyclerView) viewInflate.findViewById(R.id.f42992m95);
        Context context = getContext();
        o.f(context, "getContext(...)");
        RecyclerView recyclerView = this.f150408d;
        o.d(recyclerView);
        i1 i1Var = new i1(context, recyclerView);
        this.f150410f = i1Var;
        RecyclerView recyclerView2 = this.f150408d;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(i1Var);
        }
        RecyclerView recyclerView3 = this.f150408d;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        addView(new MultiRectView(getContext()), new FrameLayout.LayoutParams(-1, -1));
        setWillNotDraw(false);
        this.f150411g = a.b(getContext(), 16);
        i1 i1Var2 = this.f150410f;
        if (i1Var2 != null) {
            i1Var2.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e8, code lost:
    
        if (r18 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ea, code lost:
    
        if (r4 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ec, code lost:
    
        r7 = r9.f425601c;
        r8 = r9.f425612n;
        r11 = r9.f425609k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f2, code lost:
    
        if (r11 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f8, code lost:
    
        if (r11.isEmpty() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00fa, code lost:
    
        if (r8 != 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00fc, code lost:
    
        r8 = 100000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0100, code lost:
    
        if (r8 <= 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0102, code lost:
    
        r8 = 99999;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0106, code lost:
    
        r8 = 99998;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0109, code lost:
    
        r4.c(r7, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010c, code lost:
    
        r8 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(java.util.List r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView.b(java.util.List, boolean):int");
    }

    public final boolean c() {
        ScanProductListLayout scanProductListLayout = this.f150409e;
        if (scanProductListLayout == null || !scanProductListLayout.f150398r) {
            return false;
        }
        RecyclerView recyclerView = scanProductListLayout.f150389f;
        if (recyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanProductListLayout", "onBackPressed", "()Z", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/scanner/ui/widget/ScanProductListLayout", "onBackPressed", "()Z", "Undefined", "scrollToPosition", "(I)V");
        }
        scanProductListLayout.i();
        scanProductListLayout.f150398r = false;
        return true;
    }

    public final void d(int i16) {
        ScanProductListLayout scanProductListLayout = this.f150409e;
        if (scanProductListLayout == null) {
            return;
        }
        o.d(scanProductListLayout);
        ViewGroup.LayoutParams layoutParams = scanProductListLayout.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.height = getHeight() / 2;
        layoutParams2.setMargins(0, 0, 0, i16);
        ScanProductListLayout scanProductListLayout2 = this.f150409e;
        o.d(scanProductListLayout2);
        scanProductListLayout2.setLayoutParams(layoutParams2);
    }

    public final int getLastId() {
        return this.lastId;
    }

    public final int getTotalProductCount() {
        ArrayList arrayList;
        i1 i1Var = this.f150410f;
        if (i1Var == null || (arrayList = i1Var.f232414i) == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void setLastId(int i16) {
        this.lastId = i16;
    }

    public final void setScanProductCallBack(k1 callBack) {
        o.g(callBack, "callBack");
        this.f150412h = callBack;
    }

    public final void setScanProductOnItemClickListener(l1 listener) {
        o.g(listener, "listener");
        i1 i1Var = this.f150410f;
        if (i1Var != null) {
            i1Var.f232416n = listener;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanProductMaskDecorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.d(context);
        this.lastId = -1;
        a();
    }
}
