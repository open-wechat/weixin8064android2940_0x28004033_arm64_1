package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import au.a;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.viewitems.i1;
import hl.g;
import ju0.c;
import ju0.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wk5.i0;
import wu0.f;
import wz4.e;
import xp4.m0;
import xp4.v;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingAskShareMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/d;", "Lhl/g;", "f", "Lhl/g;", "getHolder", "()Lhl/g;", "setHolder", "(Lhl/g;)V", "holder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingAskShareMvvmView extends MvvmView<d> {

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public g holder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingAskShareMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44531dz0, (ViewGroup) this, false);
        setHolder(new g(viewInflate));
        o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0212  */
    @Override // com.tencent.mm.mvvm.MvvmView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(yw0.p r7, yw0.p r8) {
        /*
            Method dump skipped, instructions count: 765
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingAskShareMvvmView.c(yw0.p, yw0.p):void");
    }

    public final void d(Bitmap bitmap) {
        d viewModel = getViewModel();
        c cVar = viewModel != null ? viewModel.f284158d : null;
        int i16 = cVar == null ? -1 : wz4.d.f418576a[cVar.ordinal()];
        if (i16 == 1 || i16 == 2) {
            if (bitmap != null && !bitmap.isRecycled()) {
                getHolder().b().setVisibility(0);
                getHolder().b().setImageBitmap(bitmap);
                getHolder().d().setVisibility(8);
                return;
            } else {
                d viewModel2 = getViewModel();
                ImageView imageViewB = getHolder().b();
                o.f(imageViewB, "getPictureAreaIv(...)");
                ImageView imageViewD = getHolder().d();
                o.f(imageViewD, "getPicturePlaceholder(...)");
                e(viewModel2, imageViewB, imageViewD);
                return;
            }
        }
        if (i16 != 3) {
            return;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            getHolder().f().setVisibility(0);
            getHolder().f().setImageBitmap(bitmap);
            getHolder().g().setVisibility(8);
        } else {
            d viewModel3 = getViewModel();
            ImageView imageViewF = getHolder().f();
            o.f(imageViewF, "getVideoCoverIv(...)");
            ImageView imageViewG = getHolder().g();
            o.f(imageViewG, "getVideoCoverPlaceholder(...)");
            e(viewModel3, imageViewF, imageViewG);
        }
    }

    public final void e(d dVar, ImageView imageView, ImageView imageView2) {
        if (dVar == null) {
            return;
        }
        String str = dVar.f284162h;
        f fVar = new f();
        fVar.f417303x = i1.j();
        fVar.f417282c = true;
        fVar.f417286g = a.a();
        fVar.f417305z = new m0(0);
        fVar.A = new v(0);
        int iB = is4.a.b(a3.f181960a, dVar.f284169r);
        int iB2 = is4.a.b(a3.f181960a, dVar.f284170s);
        fVar.f417289j = iB;
        fVar.f417290k = iB2;
        fVar.f417280a = true;
        fVar.f417299t = true;
        fVar.f417300u = is4.a.b(a3.f181960a, 1);
        if (i0.x(str, "http", false, 2, null)) {
            vu0.a.b().j(str, imageView, fVar.a(), new e(imageView, imageView2));
            return;
        }
        if (!(str.length() > 0)) {
            m2.e("MicroMsg.ChattingAskShareMvvmView", "[loadThumbFromUrl] thumburl is null, so bitmap is null", null);
            imageView.setVisibility(8);
            imageView2.setVisibility(0);
            return;
        }
        Bitmap bitmapC = com.tencent.mm.graphics.e.c(str);
        if (bitmapC == null || bitmapC.isRecycled()) {
            m2.e("MicroMsg.ChattingAskShareMvvmView", "[loadThumbFromUrl] load from file, bitmap is null", null);
            imageView.setVisibility(8);
            imageView2.setVisibility(0);
        } else {
            imageView.setVisibility(0);
            imageView.setImageBitmap(bitmapC);
            imageView2.setVisibility(8);
        }
    }

    public final g getHolder() {
        g gVar = this.holder;
        if (gVar != null) {
            return gVar;
        }
        o.o("holder");
        throw null;
    }

    public final void setHolder(g gVar) {
        o.g(gVar, "<set-?>");
        this.holder = gVar;
    }

    public /* synthetic */ ChattingAskShareMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingAskShareMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
