package dq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.tencent.mm.R;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import java.util.List;

/* loaded from: classes10.dex */
public final class y extends gq.r0 {

    /* renamed from: f */
    public final h f215409f;

    /* renamed from: g */
    public final Guideline f215410g;

    /* renamed from: h */
    public final List f215411h;

    /* renamed from: i */
    public final ImageView f215412i;

    /* renamed from: m */
    public final View f215413m;

    /* JADX WARN: Illegal instructions before constructor call */
    public y(ViewGroup parent, gq.j0 j0Var, h hVar) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a71, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        super(viewInflate, j0Var);
        this.f215409f = hVar;
        this.f215410g = (Guideline) this.itemView.findViewById(R.id.dcq);
        this.f215411h = ph5.c0.i((ImageView) this.itemView.findViewById(R.id.dcl), (ImageView) this.itemView.findViewById(R.id.dcm), (ImageView) this.itemView.findViewById(R.id.dcn));
        this.f215412i = (ImageView) this.itemView.findViewById(R.id.dco);
        View viewFindViewById = this.itemView.findViewById(R.id.dcj);
        this.f215413m = viewFindViewById;
        this.itemView.setOnClickListener(null);
        viewFindViewById.setOnClickListener(new x(this));
    }

    @Override // gq.r0
    public void h(u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        Guideline guideline = this.f215410g;
        ViewGroup.LayoutParams layoutParams = guideline.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = this.f215413m.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        h hVar = this.f215409f;
        if (hVar != null && hVar.f215350n) {
            layoutParams2.f6554a = is4.a.b(guideline.getContext(), 120);
            layoutParams4.f6574k = 0;
            layoutParams4.f6570i = -1;
        } else {
            layoutParams2.f6554a = is4.a.b(guideline.getContext(), 48);
            layoutParams4.f6574k = -1;
            layoutParams4.f6570i = R.id.dcp;
        }
        guideline.setLayoutParams(layoutParams2);
        w wVar = (w) this.f255256e;
        if (wVar != null) {
            ij0.f fVar = new ij0.f();
            fVar.f270468b = true;
            ij0.i iVarA = fVar.a();
            fj0.e eVar = fj0.e.f229621a;
            fj0.a aVar = fj0.e.f229622b;
            v vVar = wVar.f215405b;
            gj0.c cVarA = aVar.a(vVar.f215404c.d());
            cVarA.f247284c = iVarA;
            ImageView imageView = this.f215412i;
            kotlin.jvm.internal.o.d(imageView);
            ((gj0.b) cVarA).c(imageView);
            int i16 = 0;
            for (Object obj : this.f215411h) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ImageView imageView2 = (ImageView) obj;
                EmojiGroupInfo emojiGroupInfo = (EmojiGroupInfo) ph5.n0.Y(vVar.f215404c.f215400c, i16);
                if (emojiGroupInfo != null) {
                    imageView2.setVisibility(0);
                    fj0.e eVar2 = fj0.e.f229621a;
                    fj0.a aVar2 = fj0.e.f229622b;
                    String str = emojiGroupInfo.field_packGrayIconUrl;
                    kotlin.jvm.internal.o.f(str, "getGrayPackIconUrl(...)");
                    gj0.c cVarA2 = aVar2.a(str);
                    cVarA2.f247284c = iVarA;
                    ((gj0.b) cVarA2).c(imageView2);
                } else {
                    imageView2.setVisibility(8);
                }
                i16 = i17;
            }
        }
    }
}
