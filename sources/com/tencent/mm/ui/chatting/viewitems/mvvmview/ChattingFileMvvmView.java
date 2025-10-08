package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import hl.j;
import hl.n;
import ju0.h;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFileMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/h;", "Lhl/j;", "f", "Lhl/j;", "getHolder", "()Lhl/j;", "setHolder", "(Lhl/j;)V", "holder", "Lhl/n;", "g", "Lhl/n;", "getSourceHolder", "()Lhl/n;", "setSourceHolder", "(Lhl/n;)V", "sourceHolder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingFileMvvmView extends MvvmView<h> {

    /* renamed from: f, reason: from kotlin metadata */
    public j holder;

    /* renamed from: g, reason: from kotlin metadata */
    public n sourceHolder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingFileMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dz5, (ViewGroup) this, false);
        j jVar = new j(viewInflate);
        setHolder(jVar);
        setSourceHolder(new n(jVar.d()));
        o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0379  */
    @Override // com.tencent.mm.mvvm.MvvmView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(yw0.p r13, yw0.p r14) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1146
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFileMvvmView.c(yw0.p, yw0.p):void");
    }

    public final void d() {
        getHolder().c().setVisibility(8);
        getHolder().f().setHasPause(true);
        getHolder().f().setVisibility(0);
    }

    public final void e() {
        getHolder().f().setHasPause(false);
        getHolder().f().setVisibility(0);
        getHolder().c().setVisibility(0);
        getHolder().c().setImageResource(R.raw.app_attach_file_arrow_down);
    }

    public final j getHolder() {
        j jVar = this.holder;
        if (jVar != null) {
            return jVar;
        }
        o.o("holder");
        throw null;
    }

    public final n getSourceHolder() {
        n nVar = this.sourceHolder;
        if (nVar != null) {
            return nVar;
        }
        o.o("sourceHolder");
        throw null;
    }

    public final void setHolder(j jVar) {
        o.g(jVar, "<set-?>");
        this.holder = jVar;
    }

    public final void setSourceHolder(n nVar) {
        o.g(nVar, "<set-?>");
        this.sourceHolder = nVar;
    }

    public /* synthetic */ ChattingFileMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingFileMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
