package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveVisitorFansTaskView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveVisitorFansTaskView extends FrameLayout {

    /* renamed from: d */
    public final View f123460d;

    /* renamed from: e */
    public final TextView f123461e;

    /* renamed from: f */
    public final TextView f123462f;

    /* renamed from: g */
    public final TextView f123463g;

    /* renamed from: h */
    public final od2.i3 f123464h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorFansTaskView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.aqo, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f123460d = viewInflate;
        this.f123461e = (TextView) viewInflate.findViewById(R.id.qiu);
        this.f123462f = (TextView) viewInflate.findViewById(R.id.dqz);
        this.f123463g = (TextView) viewInflate.findViewById(R.id.dsn);
        od2.i3 i3Var = new od2.i3();
        this.f123464h = i3Var;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.drc);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        recyclerView.setAdapter(i3Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorFansTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.aqo, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f123460d = viewInflate;
        this.f123461e = (TextView) viewInflate.findViewById(R.id.qiu);
        this.f123462f = (TextView) viewInflate.findViewById(R.id.dqz);
        this.f123463g = (TextView) viewInflate.findViewById(R.id.dsn);
        od2.i3 i3Var = new od2.i3();
        this.f123464h = i3Var;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.drc);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        recyclerView.setAdapter(i3Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorFansTaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.aqo, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f123460d = viewInflate;
        this.f123461e = (TextView) viewInflate.findViewById(R.id.qiu);
        this.f123462f = (TextView) viewInflate.findViewById(R.id.dqz);
        this.f123463g = (TextView) viewInflate.findViewById(R.id.dsn);
        od2.i3 i3Var = new od2.i3();
        this.f123464h = i3Var;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.drc);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        recyclerView.setAdapter(i3Var);
    }
}
