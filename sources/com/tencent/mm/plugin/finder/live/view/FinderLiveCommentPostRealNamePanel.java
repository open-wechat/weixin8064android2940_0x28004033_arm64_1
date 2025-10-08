package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.z10;
import java.util.Arrays;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B!\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\t\u00a2\u0006\u0004\b\u0012\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J*\u0010\u000b\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00040\u0006J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCommentPostRealNamePanel;", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "tv", "Loh5/f0;", "setLicenseText", "Lkotlin/Function3;", "Landroid/content/Context;", "Landroid/content/Intent;", "", "callback", "setWebviewForwardCallback", "", "height", "setDialogHeight", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveCommentPostRealNamePanel extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public di5.q f109483d;

    /* renamed from: e, reason: collision with root package name */
    public di5.l f109484e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.o3 f109485f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f109486g;

    /* renamed from: h, reason: collision with root package name */
    public final IListener f109487h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCommentPostRealNamePanel(Context context) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f109487h = new IListener<WalletRealNameResultNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.view.FinderLiveCommentPostRealNamePanel$realnameNotifyListener$1
            {
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                WalletRealNameResultNotifyEvent event = (WalletRealNameResultNotifyEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dead();
                StringBuilder sb6 = new StringBuilder("realnameNotifyListener ");
                z10 z10Var = event.f52314g;
                sb6.append(z10Var.f214693a);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCommentPostRealNamePanel", sb6.toString(), null);
                if (z10Var.f214693a == -1) {
                    FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel = this.f109488d;
                    di5.l lVar = finderLiveCommentPostRealNamePanel.f109484e;
                    if (lVar != null) {
                        lVar.invoke(Boolean.TRUE);
                    }
                    com.tencent.mm.ui.widget.dialog.o3 o3Var = finderLiveCommentPostRealNamePanel.f109485f;
                    if (o3Var == null) {
                        kotlin.jvm.internal.o.o("bottomDialog");
                        throw null;
                    }
                    o3Var.z();
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Re(yc2.s3.f434503g);
                } else {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Re(yc2.s3.f434504h);
                }
                return false;
            }
        };
        a(context);
    }

    private final void setLicenseText(TextView textView) throws Resources.NotFoundException {
        String string = textView.getContext().getResources().getString(R.string.d4l);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = textView.getContext().getResources().getString(R.string.dab, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str, "format(...)");
        int I = wk5.n0.I(str, string, 0, false, 6, null);
        int length = string.length() + I;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new s5(this), I, length, 33);
        textView.setHighlightColor(textView.getContext().getResources().getColor(android.R.color.transparent));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }

    public final void a(Context context) throws Resources.NotFoundException {
        View viewInflate = View.inflate(context, R.layout.ape, this);
        View viewFindViewById = viewInflate.findViewById(R.id.f41956i11);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((CheckBox) viewFindViewById).setOnCheckedChangeListener(new q5(this));
        View viewFindViewById2 = viewInflate.findViewById(R.id.f41957i12);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        setLicenseText((TextView) viewFindViewById2);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 1);
        this.f109485f = o3Var;
        o3Var.w(context.getResources().getString(R.string.gcs));
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = this.f109485f;
        if (o3Var2 == null) {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
        o3Var2.F = new r5(this, context);
        o3Var2.v(1);
        com.tencent.mm.ui.widget.dialog.o3 o3Var3 = this.f109485f;
        if (o3Var3 != null) {
            o3Var3.j(this);
        } else {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
    }

    public final void setDialogHeight(double d16) {
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f109485f;
        if (o3Var != null) {
            o3Var.t((int) d16);
        } else {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
    }

    public final void setWebviewForwardCallback(di5.q callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f109483d = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCommentPostRealNamePanel(Context context, AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f109487h = new IListener<WalletRealNameResultNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.view.FinderLiveCommentPostRealNamePanel$realnameNotifyListener$1
            {
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                WalletRealNameResultNotifyEvent event = (WalletRealNameResultNotifyEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dead();
                StringBuilder sb6 = new StringBuilder("realnameNotifyListener ");
                z10 z10Var = event.f52314g;
                sb6.append(z10Var.f214693a);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCommentPostRealNamePanel", sb6.toString(), null);
                if (z10Var.f214693a == -1) {
                    FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel = this.f109488d;
                    di5.l lVar = finderLiveCommentPostRealNamePanel.f109484e;
                    if (lVar != null) {
                        lVar.invoke(Boolean.TRUE);
                    }
                    com.tencent.mm.ui.widget.dialog.o3 o3Var = finderLiveCommentPostRealNamePanel.f109485f;
                    if (o3Var == null) {
                        kotlin.jvm.internal.o.o("bottomDialog");
                        throw null;
                    }
                    o3Var.z();
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Re(yc2.s3.f434503g);
                } else {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Re(yc2.s3.f434504h);
                }
                return false;
            }
        };
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCommentPostRealNamePanel(Context context, AttributeSet attrs, int i16) throws Resources.NotFoundException {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f109487h = new IListener<WalletRealNameResultNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.view.FinderLiveCommentPostRealNamePanel$realnameNotifyListener$1
            {
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                WalletRealNameResultNotifyEvent event = (WalletRealNameResultNotifyEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dead();
                StringBuilder sb6 = new StringBuilder("realnameNotifyListener ");
                z10 z10Var = event.f52314g;
                sb6.append(z10Var.f214693a);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCommentPostRealNamePanel", sb6.toString(), null);
                if (z10Var.f214693a == -1) {
                    FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel = this.f109488d;
                    di5.l lVar = finderLiveCommentPostRealNamePanel.f109484e;
                    if (lVar != null) {
                        lVar.invoke(Boolean.TRUE);
                    }
                    com.tencent.mm.ui.widget.dialog.o3 o3Var = finderLiveCommentPostRealNamePanel.f109485f;
                    if (o3Var == null) {
                        kotlin.jvm.internal.o.o("bottomDialog");
                        throw null;
                    }
                    o3Var.z();
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Re(yc2.s3.f434503g);
                } else {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Re(yc2.s3.f434504h);
                }
                return false;
            }
        };
        a(context);
    }
}
