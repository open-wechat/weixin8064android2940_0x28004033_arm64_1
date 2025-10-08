package mu1;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import wq4.af0;

/* loaded from: classes10.dex */
public final class e0 extends m {

    /* renamed from: f, reason: collision with root package name */
    public final String f306996f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f306997g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f306998h;

    /* renamed from: i, reason: collision with root package name */
    public final int f306999i;

    /* JADX WARN: Illegal instructions before constructor call */
    public e0(Context context, View itemView, o0 o0Var, di5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        o0Var = (i16 & 4) != 0 ? null : o0Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        super(itemView, o0Var);
        this.f306996f = "MicroMsg.EmojiStoreV3SingleProductHolder";
        this.f306997g = (ImageView) itemView.findViewById(R.id.hht);
        this.f306998h = (TextView) itemView.findViewById(R.id.hiq);
        this.f306999i = is4.a.h(context, R.dimen.f37203wh);
    }

    @Override // mu1.m
    public void h(n0 dataItem, List payloads) {
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.h(dataItem, payloads);
        a1 a1Var = dataItem instanceof a1 ? (a1) dataItem : null;
        af0 af0Var = a1Var != null ? a1Var.f306973a : null;
        String str = this.f306996f;
        if (af0Var == null) {
            m2.j(str, "onBind Failed, EmojiInfo null", null);
            return;
        }
        this.f306998h.setText(af0Var.f394728v);
        ImageView imageView = this.f306997g;
        imageView.setImageResource(R.drawable.emoji_download_icon);
        boolean zK0 = x8.K0(af0Var.f394715f);
        int i16 = this.f306999i;
        if (!zK0) {
            String strD = lq.s.f299225a.d(af0Var.f394713d);
            vu0.a aVarB = vu0.a.b();
            String str2 = af0Var.f394715f;
            aVarB.h(str2, imageView, cu1.f.a(str2, strD, i16, new Object[0]));
            imageView.setImportantForAccessibility(1);
            imageView.setContentDescription(a3.j(R.string.bvt));
            return;
        }
        if (x8.K0(af0Var.f394714e)) {
            imageView.setImportantForAccessibility(4);
            m2.s(str, "this emoji has no thumb url and url. download faild", null);
            return;
        }
        String strP = EmojiLogic.p(ru1.m.g(), "", af0Var.f394713d);
        vu0.a aVarGa = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ga();
        String str3 = af0Var.f394714e;
        aVarGa.h(str3, imageView, cu1.f.a(str3, strP, i16, new Object[0]));
        imageView.setImportantForAccessibility(1);
        imageView.setContentDescription(a3.j(R.string.bvt));
    }
}
