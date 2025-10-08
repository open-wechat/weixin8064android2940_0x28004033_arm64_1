package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.ad;
import ju0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wz4.h;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFinderLiveMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/j;", "Lwz4/h;", "f", "Lwz4/h;", "getHolder", "()Lwz4/h;", "setHolder", "(Lwz4/h;)V", "holder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingFinderLiveMvvmView extends MvvmView<j> {

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public h holder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingFinderLiveMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = ad.b(context).inflate(R.layout.f45465cn0, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        h hVar = new h(viewInflate);
        setHolder(hVar);
        return hVar.f418583a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0324  */
    @Override // com.tencent.mm.mvvm.MvvmView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(yw0.p r26, yw0.p r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFinderLiveMvvmView.c(yw0.p, yw0.p):void");
    }

    public final h getHolder() {
        h hVar = this.holder;
        if (hVar != null) {
            return hVar;
        }
        o.o("holder");
        throw null;
    }

    public final void setHolder(h hVar) {
        o.g(hVar, "<set-?>");
        this.holder = hVar;
    }

    public /* synthetic */ ChattingFinderLiveMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingFinderLiveMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
