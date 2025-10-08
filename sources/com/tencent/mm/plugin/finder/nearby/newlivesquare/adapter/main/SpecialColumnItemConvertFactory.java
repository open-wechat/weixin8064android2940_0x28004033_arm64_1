package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main;

import c75.r;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.b3;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.i3;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.o1;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.p4;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.u2;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rg2.j;
import tg2.p;
import tg2.q;
import wq4.al2;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0017\u001a\u00020\u00168\u0006\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001b\u0010\u000e\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/SpecialColumnItemConvertFactory;", "Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/BaseFactory;", "", "type", "Lc75/r;", "getItemConvert", "Lcom/tencent/mm/ui/MMActivity;", "context", "Lcom/tencent/mm/ui/MMActivity;", "", "isForceNightMode", "Z", "isLocalCityPage", "commentScene", "I", "Lrg2/j;", "outsideOperator", "Lrg2/j;", "Lwq4/al2;", "contextObj", "Lwq4/al2;", "livingWidth", "", "aspectRatio", "F", "getAspectRatio", "()F", "specialColumnCellWidth", "<init>", "(Lcom/tencent/mm/ui/MMActivity;ZZILrg2/j;Lwq4/al2;IF)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class SpecialColumnItemConvertFactory extends BaseFactory {
    private final float aspectRatio;
    private final int commentScene;
    private final MMActivity context;
    private final al2 contextObj;
    private final boolean isForceNightMode;
    private final boolean isLocalCityPage;
    private final int livingWidth;
    private final j outsideOperator;
    private final int specialColumnCellWidth;

    public /* synthetic */ SpecialColumnItemConvertFactory(MMActivity mMActivity, boolean z16, boolean z17, int i16, j jVar, al2 al2Var, int i17, float f16, int i18, i iVar) {
        this(mMActivity, z16, z17, i16, jVar, al2Var, i17, (i18 & 128) != 0 ? 1.7776f : f16);
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.BaseFactory, c75.s
    public r getItemConvert(int type) {
        if (type == -1000) {
            return new u2(this.outsideOperator);
        }
        if (type == 4) {
            return new q2(true, this.specialColumnCellWidth, this.aspectRatio, this.outsideOperator, new p(this));
        }
        if (type != 5) {
            return type != 6 ? type != 7 ? createFinderEmptyConvert() : new o1(this.outsideOperator) : new p4(true, this.specialColumnCellWidth, this.aspectRatio, this.outsideOperator, new q(this));
        }
        return (this.aspectRatio > 1.3333334f ? 1 : (this.aspectRatio == 1.3333334f ? 0 : -1)) == 0 ? new i3(this.contextObj) : new b3(this.contextObj);
    }

    public SpecialColumnItemConvertFactory(MMActivity context, boolean z16, boolean z17, int i16, j outsideOperator, al2 contextObj, int i17, float f16) {
        o.g(context, "context");
        o.g(outsideOperator, "outsideOperator");
        o.g(contextObj, "contextObj");
        this.context = context;
        this.isForceNightMode = z16;
        this.isLocalCityPage = z17;
        this.commentScene = i16;
        this.outsideOperator = outsideOperator;
        this.contextObj = contextObj;
        this.livingWidth = i17;
        this.aspectRatio = f16;
        this.specialColumnCellWidth = (int) Math.ceil(i17 * 0.92f);
    }
}
