package com.tencent.mm.plugin.finder.nearby.ui.special.factory;

import ai2.b;
import ai2.c;
import ai2.d;
import android.content.Context;
import c75.r;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.BaseFactory;
import com.tencent.mm.ui.nk;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rg2.j;
import rg2.y2;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 '2\u00020\u0001:\u0001(B!\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b%\u0010&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\u00020\u001f8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028DX\u0084\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u000e\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/ui/special/factory/ThemeLivingItemConvertFactory;", "Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/BaseFactory;", "", "screenWidth", "Loh5/f0;", "updateLivingWidth", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "commentScene", "I", "getCommentScene", "()I", "", "aspectRatio", "F", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "bottomExtraInfo", "getBottomExtraInfo", "setBottomExtraInfo", "(I)V", "Lrg2/y2;", "autoPlayChecker", "Lrg2/y2;", "getAutoPlayChecker", "()Lrg2/y2;", "Lrg2/j;", "outsideOperator", "Lrg2/j;", "getOutsideOperator", "()Lrg2/j;", "getScreenWidth", "<init>", "(Landroid/content/Context;IF)V", "Companion", "ai2/b", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class ThemeLivingItemConvertFactory extends BaseFactory {
    public static final b Companion = new b(null);
    private static final String TAG = "ThemeLargeLivingItemCon";
    private float aspectRatio;
    private final y2 autoPlayChecker;
    private int bottomExtraInfo;
    private final int commentScene;
    private final Context context;
    private final j outsideOperator;

    public /* synthetic */ ThemeLivingItemConvertFactory(Context context, int i16, float f16, int i17, i iVar) {
        this(context, i16, (i17 & 4) != 0 ? 1.7776f : f16);
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final y2 getAutoPlayChecker() {
        return this.autoPlayChecker;
    }

    public final int getBottomExtraInfo() {
        return this.bottomExtraInfo;
    }

    public final int getCommentScene() {
        return this.commentScene;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.BaseFactory, c75.s
    public abstract /* synthetic */ r getItemConvert(int i16);

    public final j getOutsideOperator() {
        return this.outsideOperator;
    }

    public final int getScreenWidth() {
        return nk.b(this.context).x;
    }

    public final void setAspectRatio(float f16) {
        this.aspectRatio = f16;
    }

    public final void setBottomExtraInfo(int i16) {
        this.bottomExtraInfo = i16;
    }

    public void updateLivingWidth(int i16) {
    }

    public ThemeLivingItemConvertFactory(Context context, int i16, float f16) {
        o.g(context, "context");
        this.context = context;
        this.commentScene = i16;
        this.aspectRatio = f16;
        this.autoPlayChecker = new c();
        this.outsideOperator = new d(this);
    }
}
