package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusRecentStatusView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "d", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "Lcom/tencent/mm/plugin/textstatus/convert/dowhat/v;", "h", "Lcom/tencent/mm/plugin/textstatus/convert/dowhat/v;", "getOnItemClickListener", "()Lcom/tencent/mm/plugin/textstatus/convert/dowhat/v;", "setOnItemClickListener", "(Lcom/tencent/mm/plugin/textstatus/convert/dowhat/v;)V", "onItemClickListener", "Lkotlin/Function0;", "Loh5/f0;", "i", "Ldi5/a;", "getOnRemoveListener", "()Ldi5/a;", "setOnRemoveListener", "(Ldi5/a;)V", "onRemoveListener", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class TextStatusRecentStatusView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Context mContext;

    /* renamed from: e, reason: collision with root package name */
    public View f163748e;

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f163749f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f163750g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public com.tencent.mm.plugin.textstatus.convert.dowhat.v onItemClickListener;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public di5.a onRemoveListener;

    /* renamed from: m, reason: collision with root package name */
    public o55.r f163753m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStatusRecentStatusView(Context mContext, AttributeSet attributeSet) {
        this(mContext, attributeSet, 0);
        kotlin.jvm.internal.o.g(mContext, "mContext");
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final com.tencent.mm.plugin.textstatus.convert.dowhat.v getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final di5.a getOnRemoveListener() {
        return this.onRemoveListener;
    }

    public final void setOnItemClickListener(com.tencent.mm.plugin.textstatus.convert.dowhat.v vVar) {
        this.onItemClickListener = vVar;
    }

    public final void setOnRemoveListener(di5.a aVar) {
        this.onRemoveListener = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStatusRecentStatusView(Context mContext, AttributeSet attributeSet, int i16) {
        super(mContext, attributeSet, i16);
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.mContext = mContext;
        ArrayList arrayList = new ArrayList();
        this.f163750g = arrayList;
        List listC = p64.r.f325408a.c();
        arrayList.clear();
        arrayList.addAll(listC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusRecentUseView", "initData: size:%s", Integer.valueOf(arrayList.size()));
        if (arrayList.isEmpty()) {
            setVisibility(8);
            return;
        }
        View viewInflate = LayoutInflater.from(mContext).inflate(R.layout.f45558d03, this);
        this.f163748e = viewInflate;
        if (viewInflate != null) {
            this.f163749f = (RecyclerView) viewInflate.findViewById(R.id.f42989m92);
        }
        RecyclerView recyclerView = this.f163749f;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        RecyclerView recyclerView2 = this.f163749f;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(mContext, 0, false));
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusRecentStatusView$buildItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new com.tencent.mm.plugin.textstatus.convert.dowhat.x(this.this$0.getOnItemClickListener());
            }
        }, arrayList, false);
        RecyclerView recyclerView3 = this.f163749f;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(wxRecyclerAdapter);
        }
        wxRecyclerAdapter.f20415n = new ye(this);
    }
}
