package com.tencent.mm.emoji.panel;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.k0;
import di5.a;
import dq.h;
import fq.d;
import fq.e;
import fq.f;
import fq.g;
import fq.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B\u001b\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0018\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/emoji/panel/SmileyPanelView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tencent/mm/pluginsdk/ui/k0;", "C", "Lcom/tencent/mm/pluginsdk/ui/k0;", "getTextOperationListener", "()Lcom/tencent/mm/pluginsdk/ui/k0;", "setTextOperationListener", "(Lcom/tencent/mm/pluginsdk/ui/k0;)V", "textOperationListener", "Ldq/h;", "D", "Ldq/h;", "getConfig", "()Ldq/h;", "setConfig", "(Ldq/h;)V", "config", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SmileyPanelView extends ConstraintLayout {
    public final a A;
    public final i B;

    /* renamed from: C, reason: from kotlin metadata */
    public k0 textOperationListener;

    /* renamed from: D, reason: from kotlin metadata */
    public h config;

    /* renamed from: v, reason: collision with root package name */
    public final RecyclerView f61814v;

    /* renamed from: w, reason: collision with root package name */
    public final ImageView f61815w;

    /* renamed from: x, reason: collision with root package name */
    public final View f61816x;

    /* renamed from: y, reason: collision with root package name */
    public final Button f61817y;

    /* renamed from: z, reason: collision with root package name */
    public final Rect f61818z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmileyPanelView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f61818z = new Rect();
        i iVar = new i();
        this.B = iVar;
        View.inflate(context, R.layout.a76, this);
        View viewFindViewById = findViewById(R.id.dcg);
        o.f(viewFindViewById, "findViewById(...)");
        this.f61814v = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dcd);
        o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f61815w = imageView;
        View viewFindViewById3 = findViewById(R.id.dce);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f61816x = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.dcw);
        o.f(viewFindViewById4, "findViewById(...)");
        Button button = (Button) viewFindViewById4;
        this.f61817y = button;
        imageView.setOnClickListener(new d(this));
        button.setOnClickListener(new e(this));
        imageView.setOnTouchListener(iVar);
        this.A = new f(this);
    }

    public final h getConfig() {
        return this.config;
    }

    public final k0 getTextOperationListener() {
        return this.textOperationListener;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        post(new g(this));
    }

    public final void setConfig(h hVar) {
        this.config = hVar;
    }

    public final void setTextOperationListener(k0 k0Var) {
        this.textOperationListener = k0Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SmileyPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
