package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.templateview.ChattingSingleCoverView;
import ju0.q;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ku0.b;
import lu0.d;
import yw0.p;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingUrlMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/q;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingUrlMvvmView extends MvvmView<q> {

    /* renamed from: f, reason: collision with root package name */
    public ChattingSingleCoverView f191834f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingUrlMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        ChattingSingleCoverView chattingSingleCoverView = new ChattingSingleCoverView(context, null, 0, 6, null);
        this.f191834f = chattingSingleCoverView;
        return chattingSingleCoverView;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        q qVar = (q) pVar2;
        ChattingSingleCoverView chattingSingleCoverView = this.f191834f;
        if (chattingSingleCoverView == null) {
            o.o("holder");
            throw null;
        }
        if (qVar != null) {
            d dVar = new d();
            String str = qVar.f284253d;
            if (str == null) {
                str = "";
            }
            dVar.f300569d = str;
            String str2 = qVar.f284254e;
            dVar.f300570e = str2 != null ? str2 : "";
            dVar.f300571f = qVar.f284255f;
            b bVar = new b();
            bVar.f294051e = qVar.f284256g;
            dVar.f300577o = bVar;
            dVar.f300576n = qVar.f284257h;
            View.OnClickListener onClickListener = qVar.f284258i;
            if (onClickListener != null) {
                setOnClickListener(onClickListener);
            }
            chattingSingleCoverView.setViewModel(dVar);
        }
    }

    public /* synthetic */ ChattingUrlMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingUrlMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
