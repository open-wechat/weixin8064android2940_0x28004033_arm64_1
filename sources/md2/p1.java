package md2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.qa;
import java.util.ArrayList;
import pp2.k9;

/* loaded from: classes2.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.g4 f304149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f304150e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f304151f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f304152g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(tw4.g4 g4Var, BaseFinderFeed baseFinderFeed, Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(1);
        this.f304149d = g4Var;
        this.f304150e = baseFinderFeed;
        this.f304151f = context;
        this.f304152g = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.o it = (oh5.o) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ((ArrayList) this.f304149d.f367632d).clear();
        BaseFinderFeed baseFinderFeed = this.f304150e;
        boolean z16 = !baseFinderFeed.getFeedObject().checkIsEnableShare(103);
        if (z16) {
            this.f304149d.j(103, (CharSequence) it.f319916e, R.raw.bottomsheet_icon_moment, 0, z16);
        } else {
            tw4.g4 g4Var = this.f304149d;
            Context context = this.f304151f;
            g4Var.j(103, context.getString(R.string.f47933f54), R.raw.bottomsheet_icon_moment, 0, z16);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            yc2.r1 r1Var = yc2.r1.f434441n;
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((f12.a1) qaVar).lb(r1Var, baseFinderFeed, ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3());
        }
        this.f304152g.j();
        return oh5.f0.f319900a;
    }
}
