package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import bv4.m;
import bv4.n0;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.templateview.ChattingMultiCoverView;
import ju0.o;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import yw0.r;
import yw0.t;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingNoteMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/o;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingNoteMvvmView extends MvvmView<o> {

    /* renamed from: f */
    public MvvmView f191831f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingNoteMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m mVarC = n0.c(r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((t) ((r) mVarC)).da();
        ChattingMultiCoverView chattingMultiCoverView = new ChattingMultiCoverView(context, null, 0, 6, null);
        this.f191831f = chattingMultiCoverView;
        return chattingMultiCoverView;
    }

    /* JADX WARN: Removed duplicated region for block: B:387:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x00dc A[SYNTHETIC] */
    @Override // com.tencent.mm.mvvm.MvvmView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(yw0.p r25, yw0.p r26) {
        /*
            Method dump skipped, instructions count: 1610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingNoteMvvmView.c(yw0.p, yw0.p):void");
    }

    public final String d(int i16) {
        if (i16 < 10) {
            return "0" + i16;
        }
        return i16 + "";
    }

    public /* synthetic */ ChattingNoteMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingNoteMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
