package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes.dex */
public final class cd extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public di5.a f109837h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f109838i;

    /* renamed from: m, reason: collision with root package name */
    public di5.a f109839m;

    /* renamed from: n, reason: collision with root package name */
    public View f109840n;

    /* renamed from: o, reason: collision with root package name */
    public View f109841o;

    /* JADX WARN: Illegal instructions before constructor call */
    public cd(Context context, md2.n4 n4Var, int i16, kotlin.jvm.internal.i iVar) {
        md2.n4 uiMode = (i16 & 2) != 0 ? md2.n4.f304134d : n4Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        super(context, false, uiMode, false, 8, null);
        this.f111735g.f389042c.b().setGravity(80);
        this.f111735g.f389042c.b().setWindowAnimations(R.style.f49604dp);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dwd;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int k() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        TextView textView = (TextView) rootView.findViewById(R.id.f43527s90);
        if (textView != null) {
            sj.a(textView);
        }
        View viewFindViewById = rootView.findViewById(R.id.f40186b02);
        View view = null;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new zc(this));
        } else {
            viewFindViewById = null;
        }
        this.f109840n = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.rel);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new ad(this));
            view = viewFindViewById2;
        }
        this.f109841o = view;
        TextView textView2 = (TextView) rootView.findViewById(R.id.ord);
        if (textView2 != null) {
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            Context context = this.f111732d;
            String string = context.getResources().getString(R.string.mhg);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = context.getResources().getString(R.string.mhh);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            int I = wk5.n0.I(string, string2, 0, false, 6, null);
            int length = string2.length() + I;
            if (I < 0 || length > string.length()) {
                return;
            }
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.FG_1)), 0, spannableString.length(), 17);
            spannableString.setSpan(new bd(this), I, length, 33);
            textView2.setText(spannableString);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        di5.a aVar = this.f109837h;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
