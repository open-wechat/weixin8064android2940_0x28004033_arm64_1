package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.templateview.ChattingMultiCoverView;
import ju0.p;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ku0.b;
import lu0.c;
import yw0.r;
import yw0.t;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00018\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingRecordMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/p;", "Llu0/c;", "f", "Lcom/tencent/mm/mvvm/MvvmView;", "getHolder", "()Lcom/tencent/mm/mvvm/MvvmView;", "setHolder", "(Lcom/tencent/mm/mvvm/MvvmView;)V", "holder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingRecordMvvmView extends MvvmView<p> {

    /* renamed from: f, reason: from kotlin metadata */
    public MvvmView holder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingRecordMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        m mVarC = n0.c(r.class);
        o.f(mVarC, "getService(...)");
        ((t) ((r) mVarC)).da();
        ChattingMultiCoverView chattingMultiCoverView = new ChattingMultiCoverView(context, null, 0, 6, null);
        setHolder(chattingMultiCoverView);
        return chattingMultiCoverView;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(yw0.p pVar, yw0.p pVar2) {
        p pVar3 = (p) pVar2;
        if (pVar3 == null) {
            return;
        }
        c cVar = new c();
        String str = pVar3.f284247d;
        if (str != null) {
            if (!(!wk5.n0.K(str))) {
                str = null;
            }
            if (str != null) {
                cVar.f300562d = pVar3.f284247d;
            }
        }
        String str2 = pVar3.f284248e;
        if (str2 != null) {
            if ((wk5.n0.K(str2) ^ true ? str2 : null) != null) {
                cVar.f300564f = pVar3.f284248e;
            }
        }
        int i16 = pVar3.f284249f;
        if (i16 != 0) {
            cVar.f300566h = i16;
        }
        b bVar = new b();
        String string = getContext().getString(R.string.mjb);
        o.f(string, "getString(...)");
        bVar.f294050d = string;
        cVar.f300568m = bVar;
        getHolder().setViewModel(cVar);
        View.OnClickListener onClickListener = pVar3.f284250g;
        if (onClickListener != null) {
            setOnClickListener(onClickListener);
        }
        View.OnLongClickListener onLongClickListener = pVar3.f284251h;
        if (onLongClickListener != null) {
            setOnLongClickListener(onLongClickListener);
        }
        View.OnTouchListener onTouchListener = pVar3.f284252i;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
    }

    public final MvvmView<c> getHolder() {
        MvvmView<c> mvvmView = this.holder;
        if (mvvmView != null) {
            return mvvmView;
        }
        o.o("holder");
        throw null;
    }

    public final void setHolder(MvvmView<c> mvvmView) {
        o.g(mvvmView, "<set-?>");
        this.holder = mvvmView;
    }

    public /* synthetic */ ChattingRecordMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingRecordMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
