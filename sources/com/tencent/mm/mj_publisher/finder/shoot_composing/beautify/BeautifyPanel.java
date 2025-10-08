package com.tencent.mm.mj_publisher.finder.shoot_composing.beautify;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import di5.a;
import fj3.f;
import fj3.u;
import gj3.d;
import gj3.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import x61.b0;
import yq0.b;
import yq0.c;
import yq0.e;
import yq0.g;
import yq0.l;
import yq0.m;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000eB'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautifyPanel;", "Landroid/widget/FrameLayout;", "Lkotlin/Function0;", "Loh5/f0;", "onDismiss", "setOnDismissListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "yq0/g", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class BeautifyPanel extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public a f65484d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f65485e;

    /* renamed from: f, reason: collision with root package name */
    public final u f65486f;

    /* renamed from: g, reason: collision with root package name */
    public g f65487g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BeautifyPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final void a() throws Resources.NotFoundException {
        setVisibility(0);
        setEnabled(false);
        u uVar = this.f65486f;
        uVar.l(-uVar.edgeAttached, false);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public final void setOnDismissListener(a onDismiss) {
        o.g(onDismiss, "onDismiss");
        this.f65484d = onDismiss;
    }

    public /* synthetic */ BeautifyPanel(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautifyPanel(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f65484d = m.f438562d;
        this.f65487g = g.f438509d;
        float fB = is4.a.b(context, b0.CTRL_INDEX);
        h hVar = new h(context, 0, 0, 0, false, 30, null);
        LinearLayout linearLayout = new LinearLayout(context);
        LayoutInflater.from(context).inflate(R.layout.dwh, linearLayout);
        d dVar = new d(linearLayout);
        l lVar = new l(this);
        f fVar = new f();
        fVar.f229798a = fB;
        fVar.f229799b = hVar;
        fVar.f229800c = dVar;
        fVar.a(lVar);
        ((ArrayList) fVar.f229804g).add(new yq0.a(hVar));
        this.f65486f = fVar.b(this);
        setOnClickListener(new b(this));
        View viewFindViewById = findViewById(R.id.f40081rd5);
        o.f(viewFindViewById, "findViewById(...)");
        viewFindViewById.setOnClickListener(new c(this));
        View viewFindViewById2 = findViewById(R.id.rd8);
        o.f(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setOnClickListener(new yq0.d(this));
        View viewFindViewById3 = findViewById(R.id.rd7);
        o.f(viewFindViewById3, "findViewById(...)");
        viewFindViewById3.setOnClickListener(new e(this));
        View viewFindViewById4 = findViewById(R.id.rd6);
        o.f(viewFindViewById4, "findViewById(...)");
        viewFindViewById4.setOnClickListener(new yq0.f(this));
    }
}
