package jv1;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerPreviewView f284338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o9.i f284339e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(StickerPreviewView stickerPreviewView, o9.i iVar) {
        super(1);
        this.f284338d = stickerPreviewView;
        this.f284339e = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        StickerPreviewView stickerPreviewView = this.f284338d;
        ViewGroup.LayoutParams layoutParams = stickerPreviewView.f93251w.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = stickerPreviewView.C.getLayoutParams();
        o.e(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        Rect rect = stickerPreviewView.H;
        if (iIntValue == 0) {
            int i16 = stickerPreviewView.F;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = i16;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i16;
            int i17 = stickerPreviewView.G;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i17;
            int width = (stickerPreviewView.getWidth() - i16) / 2;
            rect.set(width, i17, width + i16, i16 + i17);
            layoutParams4.f6574k = 0;
            layoutParams4.f6570i = -1;
        } else if (iIntValue == 1) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
            if (stickerPreviewView.getWidth() * 16 > stickerPreviewView.getHeight() * 9) {
                int width2 = (stickerPreviewView.getWidth() - ((stickerPreviewView.getHeight() * 9) / 16)) / 2;
                rect.set(width2, 0, stickerPreviewView.getWidth() - width2, stickerPreviewView.getHeight());
            } else {
                int height = (stickerPreviewView.getHeight() - ((stickerPreviewView.getWidth() * 16) / 9)) / 2;
                rect.set(0, height, stickerPreviewView.getWidth(), stickerPreviewView.getHeight() - height);
            }
            layoutParams4.f6574k = -1;
            layoutParams4.f6570i = R.id.nj8;
        } else if (iIntValue == 2) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
            rect.set(0, 0, stickerPreviewView.getWidth(), stickerPreviewView.getHeight());
            layoutParams4.f6574k = -1;
            layoutParams4.f6570i = R.id.nj8;
        }
        stickerPreviewView.f93252x.t(new f(stickerPreviewView, iIntValue));
        this.f284339e.dismiss();
        return f0.f319900a;
    }
}
