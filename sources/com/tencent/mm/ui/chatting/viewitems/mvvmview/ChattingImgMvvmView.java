package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.gt;
import hl.m;
import ju0.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingImgMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/l;", "Landroid/widget/ImageView;", "getMainContentIv", "Lcom/tencent/mm/ui/chatting/viewitems/gt;", "tag", "Loh5/f0;", "setItemTag", "Lhl/m;", "f", "Lhl/m;", "getHolder", "()Lhl/m;", "setHolder", "(Lhl/m;)V", "holder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingImgMvvmView extends MvvmView<l> {

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public m holder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingImgMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dz9, (ViewGroup) this, false);
        setHolder(new m(viewInflate));
        o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x025b  */
    @Override // com.tencent.mm.mvvm.MvvmView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(yw0.p r20, yw0.p r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingImgMvvmView.c(yw0.p, yw0.p):void");
    }

    public final m getHolder() {
        m mVar = this.holder;
        if (mVar != null) {
            return mVar;
        }
        o.o("holder");
        throw null;
    }

    public final ImageView getMainContentIv() {
        ImageView imageViewB = getHolder().b();
        o.f(imageViewB, "getChattingContentIv(...)");
        return imageViewB;
    }

    public final void setHolder(m mVar) {
        o.g(mVar, "<set-?>");
        this.holder = mVar;
    }

    public final void setItemTag(gt tag) {
        o.g(tag, "tag");
        getHolder().a().setTag(tag);
    }

    public /* synthetic */ ChattingImgMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingImgMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
