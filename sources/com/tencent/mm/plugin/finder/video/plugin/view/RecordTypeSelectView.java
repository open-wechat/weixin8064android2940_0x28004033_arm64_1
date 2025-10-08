package com.tencent.mm.plugin.finder.video.plugin.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import di5.l;
import en2.b;
import en2.e;
import en2.f;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0019\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0006\u001a\u00020\u00042\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/plugin/view/RecordTypeSelectView;", "Landroid/widget/RelativeLayout;", "Lkotlin/Function1;", "", "Loh5/f0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setSelectChangeListener", "bgDrawable", "setIndicatorBg", "", "isSelectBold", "setSelectToBold", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "en2/b", "en2/e", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RecordTypeSelectView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f123017d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f123018e;

    /* renamed from: f, reason: collision with root package name */
    public int f123019f;

    /* renamed from: g, reason: collision with root package name */
    public final e f123020g;

    /* renamed from: h, reason: collision with root package name */
    public final FinderFilterLayoutManager f123021h;

    /* renamed from: i, reason: collision with root package name */
    public l f123022i;

    /* renamed from: m, reason: collision with root package name */
    public final l f123023m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f123024n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordTypeSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f123018e = new ArrayList();
        e eVar = new e(this, context);
        this.f123020g = eVar;
        FinderFilterLayoutManager finderFilterLayoutManager = new FinderFilterLayoutManager(context);
        this.f123021h = finderFilterLayoutManager;
        b bVar = new b(this);
        this.f123023m = new f(this);
        LayoutInflater.from(context).inflate(R.layout.f45140b83, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.mka);
        o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.lpv);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f123017d = (TextView) viewFindViewById2;
        recyclerView.setLayoutManager(finderFilterLayoutManager);
        recyclerView.setAdapter(eVar);
        bVar.b(recyclerView);
    }

    public final void setIndicatorBg(int i16) {
        this.f123017d.setBackgroundResource(i16);
    }

    public final void setSelectChangeListener(l lVar) {
        this.f123022i = lVar;
    }

    public final void setSelectToBold(boolean z16) {
        this.f123024n = z16;
    }
}
