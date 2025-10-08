package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderHighLightTopicEditView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FinderHighLightTopicEditView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final View f123347d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f123348e;

    /* renamed from: f, reason: collision with root package name */
    public final MMEditText f123349f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f123350g;

    /* renamed from: h, reason: collision with root package name */
    public final View f123351h;

    /* renamed from: i, reason: collision with root package name */
    public di5.l f123352i;

    /* renamed from: m, reason: collision with root package name */
    public di5.a f123353m;

    /* renamed from: n, reason: collision with root package name */
    public String f123354n;

    public FinderHighLightTopicEditView(Context context) {
        super(context);
        this.f123354n = "";
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.dlp, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R.id.qsb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123347d = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.qse);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f123348e = textView;
        View viewFindViewById3 = viewInflate.findViewById(R.id.qsg);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        h12.f fVar = h12.f.f257991a;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        textView2.setTextSize(1, fVar.c(context2, 15.0f, false));
        Context context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        textView.setTextSize(1, fVar.c(context3, 16.0f, false));
        vc4.c cVar = vc4.c.f380935a;
        cVar.f(textView2);
        cVar.f(textView);
        cVar.f(viewFindViewById);
        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
        View viewFindViewById4 = viewInflate.findViewById(R.id.qsd);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById4;
        this.f123349f = mMEditText;
        View viewFindViewById5 = viewInflate.findViewById(R.id.qsc);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f123350g = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.qsa);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f123351h = viewFindViewById6;
        viewFindViewById.setOnClickListener(new ba(this));
        viewFindViewById6.setOnClickListener(new ca(this));
        textView.setOnClickListener(new da(this));
        mMEditText.addTextChangedListener(new ea(this));
    }

    public FinderHighLightTopicEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f123354n = "";
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.dlp, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R.id.qsb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123347d = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.qse);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f123348e = textView;
        View viewFindViewById3 = viewInflate.findViewById(R.id.qsg);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        h12.f fVar = h12.f.f257991a;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        textView2.setTextSize(1, fVar.c(context2, 15.0f, false));
        Context context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        textView.setTextSize(1, fVar.c(context3, 16.0f, false));
        vc4.c cVar = vc4.c.f380935a;
        cVar.f(textView2);
        cVar.f(textView);
        cVar.f(viewFindViewById);
        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
        View viewFindViewById4 = viewInflate.findViewById(R.id.qsd);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById4;
        this.f123349f = mMEditText;
        View viewFindViewById5 = viewInflate.findViewById(R.id.qsc);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f123350g = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.qsa);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f123351h = viewFindViewById6;
        viewFindViewById.setOnClickListener(new ba(this));
        viewFindViewById6.setOnClickListener(new ca(this));
        textView.setOnClickListener(new da(this));
        mMEditText.addTextChangedListener(new ea(this));
    }

    public FinderHighLightTopicEditView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f123354n = "";
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.dlp, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R.id.qsb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123347d = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.qse);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f123348e = textView;
        View viewFindViewById3 = viewInflate.findViewById(R.id.qsg);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        h12.f fVar = h12.f.f257991a;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        textView2.setTextSize(1, fVar.c(context2, 15.0f, false));
        Context context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        textView.setTextSize(1, fVar.c(context3, 16.0f, false));
        vc4.c cVar = vc4.c.f380935a;
        cVar.f(textView2);
        cVar.f(textView);
        cVar.f(viewFindViewById);
        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
        View viewFindViewById4 = viewInflate.findViewById(R.id.qsd);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById4;
        this.f123349f = mMEditText;
        View viewFindViewById5 = viewInflate.findViewById(R.id.qsc);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f123350g = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.qsa);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f123351h = viewFindViewById6;
        viewFindViewById.setOnClickListener(new ba(this));
        viewFindViewById6.setOnClickListener(new ca(this));
        textView.setOnClickListener(new da(this));
        mMEditText.addTextChangedListener(new ea(this));
    }
}
