package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderExtendReadingEditView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderExtendReadingEditView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public di5.l f123249d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f123250e;

    /* renamed from: f, reason: collision with root package name */
    public final View f123251f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f123252g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f123253h;

    /* renamed from: i, reason: collision with root package name */
    public final MMEditText f123254i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f123255m;

    /* renamed from: n, reason: collision with root package name */
    public final View f123256n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f123257o;

    /* renamed from: p, reason: collision with root package name */
    public final LinearLayout f123258p;

    public FinderExtendReadingEditView(Context context) {
        super(context);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.agp, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R.id.ecq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123251f = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.eco);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f123252g = textView;
        View viewFindViewById3 = viewInflate.findViewById(R.id.odf);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.f123253h = textView2;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ecn);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123258p = (LinearLayout) viewFindViewById4;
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
        View viewFindViewById5 = findViewById(R.id.ljs);
        viewFindViewById5.post(new e8(viewFindViewById5, this));
        viewFindViewById5.setOnClickListener(f8.f124186d);
        View viewFindViewById6 = viewInflate.findViewById(R.id.ecr);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById6;
        this.f123254i = mMEditText;
        View viewFindViewById7 = viewInflate.findViewById(R.id.ecs);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123255m = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.ecp);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123256n = viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.ect);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f123257o = (TextView) viewFindViewById9;
        viewFindViewById.setOnClickListener(new g8(this));
        viewFindViewById8.setOnClickListener(new h8(this));
        mMEditText.addTextChangedListener(new i8(this));
        b();
        a();
    }

    public final void a() {
        String string = this.f123254i.getText().toString();
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(string);
        TextView textView = this.f123252g;
        if (zK0) {
            textView.setOnClickListener(null);
            textView.setTextColor(getResources().getColor(R.color.f35820mq));
            textView.setBackgroundResource(R.drawable.f38361wh);
        } else {
            textView.setOnClickListener(new j8(this, string));
            textView.setTextColor(getResources().getColor(R.color.f35393an));
            textView.setBackgroundResource(R.drawable.f38363wj);
        }
    }

    public final void b() {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0("");
        TextView textView = this.f123257o;
        MMEditText mMEditText = this.f123254i;
        TextView textView2 = this.f123255m;
        if (zK0 || !(!com.tencent.mm.sdk.platformtools.x8.K0(""))) {
            textView2.setVisibility(8);
            if (mMEditText.getVisibility() == 0) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.o.b(mMEditText.getText().toString(), "")) {
            textView2.setVisibility(8);
            return;
        }
        if (getVisibility() == 0) {
            textView2.setVisibility(0);
            textView.setVisibility(8);
        }
        textView2.setText(getContext().getString(R.string.cu8, ""));
        textView2.setOnClickListener(new k8(this, ""));
    }

    public FinderExtendReadingEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.agp, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R.id.ecq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123251f = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.eco);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f123252g = textView;
        View viewFindViewById3 = viewInflate.findViewById(R.id.odf);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.f123253h = textView2;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ecn);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123258p = (LinearLayout) viewFindViewById4;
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
        View viewFindViewById5 = findViewById(R.id.ljs);
        viewFindViewById5.post(new e8(viewFindViewById5, this));
        viewFindViewById5.setOnClickListener(f8.f124186d);
        View viewFindViewById6 = viewInflate.findViewById(R.id.ecr);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById6;
        this.f123254i = mMEditText;
        View viewFindViewById7 = viewInflate.findViewById(R.id.ecs);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123255m = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.ecp);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123256n = viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.ect);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f123257o = (TextView) viewFindViewById9;
        viewFindViewById.setOnClickListener(new g8(this));
        viewFindViewById8.setOnClickListener(new h8(this));
        mMEditText.addTextChangedListener(new i8(this));
        b();
        a();
    }

    public FinderExtendReadingEditView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.agp, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R.id.ecq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123251f = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.eco);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f123252g = textView;
        View viewFindViewById3 = viewInflate.findViewById(R.id.odf);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.f123253h = textView2;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ecn);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123258p = (LinearLayout) viewFindViewById4;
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
        View viewFindViewById5 = findViewById(R.id.ljs);
        viewFindViewById5.post(new e8(viewFindViewById5, this));
        viewFindViewById5.setOnClickListener(f8.f124186d);
        View viewFindViewById6 = viewInflate.findViewById(R.id.ecr);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById6;
        this.f123254i = mMEditText;
        View viewFindViewById7 = viewInflate.findViewById(R.id.ecs);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123255m = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.ecp);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123256n = viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.ect);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f123257o = (TextView) viewFindViewById9;
        viewFindViewById.setOnClickListener(new g8(this));
        viewFindViewById8.setOnClickListener(new h8(this));
        mMEditText.addTextChangedListener(new i8(this));
        b();
        a();
    }
}
