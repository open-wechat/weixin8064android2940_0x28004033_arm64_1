package com.tencent.mm.plugin.finder.nearby.ui.special.factory;

import ai2.e;
import ai2.f;
import android.content.Context;
import c75.r;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.t3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\n\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/ui/special/factory/ThemeSmallLivingItemConvertFactory;", "Lcom/tencent/mm/plugin/finder/nearby/ui/special/factory/ThemeLivingItemConvertFactory;", "", "type", "Lc75/r;", "getItemConvert", "screenWidth", "Loh5/f0;", "updateLivingWidth", "leftRightMargin", "I", "livingWidth", "Landroid/content/Context;", "context", "commentScene", "", "aspectRatio", "<init>", "(Landroid/content/Context;IF)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ThemeSmallLivingItemConvertFactory extends ThemeLivingItemConvertFactory {
    private final int leftRightMargin;
    private int livingWidth;

    public /* synthetic */ ThemeSmallLivingItemConvertFactory(Context context, int i16, float f16, int i17, i iVar) {
        this(context, i16, (i17 & 4) != 0 ? 1.7776f : f16);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLivingItemConvertFactory, com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.BaseFactory, c75.s
    public r getItemConvert(int type) {
        return type != 4 ? type != 13 ? createFinderEmptyConvert() : new t3(this.livingWidth, getAspectRatio(), getOutsideOperator(), new f(this)) : new q2(true, this.livingWidth, getAspectRatio(), getOutsideOperator(), new e(this));
    }

    @Override // com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLivingItemConvertFactory
    public void updateLivingWidth(int i16) {
        this.livingWidth = i16 - (this.leftRightMargin * 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeSmallLivingItemConvertFactory(Context context, int i16, float f16) {
        super(context, i16, f16);
        o.g(context, "context");
        int iA = lk.a(a3.f181960a, 12);
        this.leftRightMargin = iA;
        this.livingWidth = (getScreenWidth() - (iA * 3)) / 2;
    }
}
