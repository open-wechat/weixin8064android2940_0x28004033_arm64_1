package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.templateview.ChattingSingleCoverView;
import ju0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ku0.b;
import lu0.d;
import pe0.k;
import yw0.p;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingAppBrandFakeNativeMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingAppBrandFakeNativeMvvmView extends MvvmView<a> {

    /* renamed from: f, reason: collision with root package name */
    public ChattingSingleCoverView f191818f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingAppBrandFakeNativeMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        ChattingSingleCoverView chattingSingleCoverView = new ChattingSingleCoverView(context, null, 0, 6, null);
        this.f191818f = chattingSingleCoverView;
        return chattingSingleCoverView;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        String strT;
        String strY;
        String strZ;
        a aVar = (a) pVar2;
        ChattingSingleCoverView chattingSingleCoverView = this.f191818f;
        if (aVar == null || chattingSingleCoverView == null) {
            return;
        }
        d dVar = new d();
        Context context = chattingSingleCoverView.getContext();
        zm4.d dVar2 = aVar.f284133f;
        if (dVar2 == null || (strT = dVar2.t()) == null) {
            strT = "";
        }
        String str = aVar.f284132e;
        if (str == null) {
            str = "";
        }
        zm4.a aVar2 = aVar.f284141q;
        if (aVar2 == null || (strY = aVar2.k()) == null) {
            zm4.d dVar3 = aVar.f284133f;
            strY = dVar3 != null ? dVar3.y() : null;
            if (strY == null) {
                strY = "";
            }
        }
        int iH = is4.a.h(context, R.dimen.f36490c9);
        k kVar = new k(iH, iH);
        kVar.f326714d = 0.5f;
        kVar.f326715e = R.drawable.bhm;
        b bVar = new b();
        bVar.f294051e = new wz4.a(context, strY, kVar, str);
        dVar.f300577o = bVar;
        dVar.f300576n = aVar.f284136i;
        dVar.f300573h = null;
        zm4.d dVar4 = aVar.f284133f;
        if (dVar4 == null || (strZ = dVar4.z()) == null) {
            strZ = "";
        }
        dVar.f300574i = strZ;
        dVar.f300575m = aVar.f284134g;
        dVar.f300572g = wt0.a.h();
        String str2 = aVar.f284131d;
        if (str2 == null) {
            str2 = "";
        }
        dVar.f300569d = str2;
        String str3 = aVar.f284135h;
        dVar.f300570e = str3 != null ? str3 : "";
        dVar.f300571f = aVar.f284137m;
        dVar.f300578p = new wz4.b(aVar, strT, context);
        chattingSingleCoverView.setViewModel(dVar);
    }

    public /* synthetic */ ChattingAppBrandFakeNativeMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingAppBrandFakeNativeMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
