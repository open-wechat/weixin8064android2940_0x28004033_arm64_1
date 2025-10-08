package jv1;

import ah0.v;
import android.graphics.Rect;
import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import hv1.s;
import hv1.t;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ StickerPreviewView f284336d;

    /* renamed from: e */
    public final /* synthetic */ int f284337e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(StickerPreviewView stickerPreviewView, int i16) {
        super(0);
        this.f284336d = stickerPreviewView;
        this.f284337e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        StickerPreviewView stickerPreviewView = this.f284336d;
        t tVar = stickerPreviewView.E;
        tVar.getClass();
        Rect previewRect = stickerPreviewView.H;
        o.g(previewRect, "previewRect");
        int i16 = tVar.f265315t;
        int i17 = this.f284337e;
        if (i16 != i17) {
            tVar.f265315t = i17;
            tVar.B.set(previewRect);
            rm0.a aVar = tVar.f265316u;
            if (aVar != null) {
                aVar.n();
            }
            s sVar = tVar.f265317v;
            if (sVar != null) {
                sVar.n();
            }
            lm0.c cVar = tVar.f265320y;
            if (cVar != null) {
                cVar.close();
            }
            tVar.w();
            tVar.f328715g = tVar.f();
            rm0.a aVar2 = tVar.f265316u;
            if (aVar2 != null) {
                aVar2.w(tVar.f328709a, tVar.f328710b);
            }
            rm0.a aVar3 = tVar.f265316u;
            if (aVar3 != null) {
                aVar3.u(tVar.f265321z, tVar.A);
            }
            rm0.a aVar4 = tVar.f265316u;
            if (aVar4 != null) {
                aVar4.f346944n = tVar.f328722n;
            }
            if (aVar4 != null) {
                aVar4.f346946p = tVar.f328723o;
            }
            s sVar2 = tVar.f265317v;
            if (sVar2 != null) {
                sVar2.w(tVar.f265321z, tVar.A);
            }
            s sVar3 = tVar.f265317v;
            if (sVar3 != null) {
                sVar3.u(tVar.f328711c, tVar.f328712d);
            }
            tVar.v();
        }
        v.V(new e(stickerPreviewView));
        return f0.f319900a;
    }
}
