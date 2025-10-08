package jv1;

import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerPreviewView f284335d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(StickerPreviewView stickerPreviewView) {
        super(0);
        this.f284335d = stickerPreviewView;
    }

    @Override // di5.a
    public Object invoke() {
        this.f284335d.f93251w.requestLayout();
        return f0.f319900a;
    }
}
