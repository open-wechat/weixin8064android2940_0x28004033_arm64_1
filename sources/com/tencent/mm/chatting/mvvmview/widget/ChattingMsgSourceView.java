package com.tencent.mm.chatting.mvvmview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.widget.MMTextView;
import hl.p;
import is4.a;
import ju0.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u0004\u001a\u00020\u0003R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/chatting/mvvmview/widget/ChattingMsgSourceView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/n;", "Lcom/tencent/mm/ui/widget/MMTextView;", "getSourceTextView", "Lhl/p;", "g", "Lhl/p;", "getHolder", "()Lhl/p;", "setHolder", "(Lhl/p;)V", "holder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingMsgSourceView extends MvvmView<n> {

    /* renamed from: f */
    public final int f61667f;

    /* renamed from: g, reason: from kotlin metadata */
    public p holder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingMsgSourceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e0_, (ViewGroup) this, false);
        setHolder(new p(viewInflate));
        o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0212  */
    /* JADX WARN: Type inference failed for: r14v17, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r14v46, types: [android.view.View] */
    @Override // com.tencent.mm.mvvm.MvvmView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(yw0.p r14, yw0.p r15) {
        /*
            Method dump skipped, instructions count: 987
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatting.mvvmview.widget.ChattingMsgSourceView.c(yw0.p, yw0.p):void");
    }

    public final p getHolder() {
        p pVar = this.holder;
        if (pVar != null) {
            return pVar;
        }
        o.o("holder");
        throw null;
    }

    public final MMTextView getSourceTextView() {
        MMTextView mMTextViewC = getHolder().c();
        o.f(mMTextViewC, "getChattingItemSourceTv(...)");
        return mMTextViewC;
    }

    public final void setHolder(p pVar) {
        o.g(pVar, "<set-?>");
        this.holder = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingMsgSourceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f61667f = a.b(context, 14);
    }
}
