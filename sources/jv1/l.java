package jv1;

import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import hv1.t;
import kotlin.jvm.internal.q;
import oh5.f0;
import wm4.k4;

/* loaded from: classes10.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerPreviewView f284346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ou4.j f284347e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(StickerPreviewView stickerPreviewView, ou4.j jVar) {
        super(0);
        this.f284346d = stickerPreviewView;
        this.f284347e = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f284346d.E;
        k4 k4Var = tVar.f265318w;
        ou4.j jVar = this.f284347e;
        if (k4Var != null) {
            k4Var.i(jVar);
        }
        tVar.f265319x = jVar;
        return f0.f319900a;
    }
}
