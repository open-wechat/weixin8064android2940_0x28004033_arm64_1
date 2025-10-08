package com.tencent.mm.plugin.finder.live.plugin.view.gift;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.f0;
import ph5.n0;
import qb2.nc;
import wq4.tf1;
import zd2.v0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveLevelProgressView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveLevelProgressView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f108736d;

    /* renamed from: e, reason: collision with root package name */
    public Context f108737e;

    /* renamed from: f, reason: collision with root package name */
    public View f108738f;

    /* renamed from: g, reason: collision with root package name */
    public View f108739g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressBar f108740h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f108741i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f108742m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f108743n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f108744o;

    /* renamed from: p, reason: collision with root package name */
    public View f108745p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLevelProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f108736d = "FinderLiveLevelProgressView";
        b(context);
    }

    public final void a(TextView textView) {
        LinkedList linkedList;
        String string;
        v0 v0Var = (v0) nc.f334681a.i(v0.class);
        f0 f0Var = null;
        if (v0Var != null && (linkedList = v0Var.f444155h) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                tf1 tf1Var = (tf1) next;
                if (tf1Var.getInteger(0) == 8 || tf1Var.getInteger(0) == 10) {
                    arrayList.add(next);
                }
            }
            tf1 tf1Var2 = (tf1) n0.i0(arrayList);
            if (tf1Var2 != null) {
                textView.setVisibility(0);
                int integer = tf1Var2.getInteger(0);
                if (integer == 8) {
                    Context context = this.f108737e;
                    if (context == null) {
                        o.o("mContext");
                        throw null;
                    }
                    string = context.getString(R.string.f47707ec0);
                } else if (integer != 10) {
                    textView.setVisibility(8);
                    string = "";
                } else {
                    Context context2 = this.f108737e;
                    if (context2 == null) {
                        o.o("mContext");
                        throw null;
                    }
                    string = context2.getString(R.string.f47708ec1);
                }
                o.d(string);
                textView.setText(string);
                f0Var = f0.f319900a;
            }
        }
        if (f0Var == null) {
            textView.setVisibility(8);
        }
    }

    public final void b(Context context) {
        this.f108737e = context;
        View viewInflate = View.inflate(context, R.layout.arn, this);
        o.f(viewInflate, "inflate(...)");
        this.f108738f = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.f0x);
        o.f(viewFindViewById, "findViewById(...)");
        this.f108739g = viewFindViewById;
        View view = this.f108738f;
        if (view == null) {
            o.o("root");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.f41210f31);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f108740h = (ProgressBar) viewFindViewById2;
        View view2 = this.f108738f;
        if (view2 == null) {
            o.o("root");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.f41212f33);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f108741i = (TextView) viewFindViewById3;
        View view3 = this.f108738f;
        if (view3 == null) {
            o.o("root");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.f0y);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f108742m = (TextView) viewFindViewById4;
        View view4 = this.f108738f;
        if (view4 == null) {
            o.o("root");
            throw null;
        }
        View viewFindViewById5 = view4.findViewById(R.id.f3f);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f108743n = (TextView) viewFindViewById5;
        View view5 = this.f108738f;
        if (view5 == null) {
            o.o("root");
            throw null;
        }
        View viewFindViewById6 = view5.findViewById(R.id.f41215f40);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f108744o = (TextView) viewFindViewById6;
        View view6 = this.f108738f;
        if (view6 == null) {
            o.o("root");
            throw null;
        }
        View viewFindViewById7 = view6.findViewById(R.id.f0z);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f108745p = viewFindViewById7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLevelProgressView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f108736d = "FinderLiveLevelProgressView";
        b(context);
    }
}
