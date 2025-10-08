package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.view.Window;
import com.tencent.mm.ui.halfscreen.MMHalfScreenMaxHeightDialogFragment;
import j15.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l15.a;
import oh5.g;
import oh5.h;
import oh5.n;
import yf3.rb;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/SayHiPictureHalfScreenDialogFragment;", "Lcom/tencent/mm/ui/halfscreen/MMHalfScreenMaxHeightDialogFragment;", "Landroidx/lifecycle/x;", "Landroid/content/Context;", "context", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SayHiPictureHalfScreenDialogFragment extends MMHalfScreenMaxHeightDialogFragment {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f145041w = 0;

    /* renamed from: v, reason: collision with root package name */
    public final g f145042v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SayHiPictureHalfScreenDialogFragment(Context context, a halfScreenParam) {
        super(context, halfScreenParam);
        o.g(context, "context");
        o.g(halfScreenParam, "halfScreenParam");
        this.f145042v = h.a(new rb(this));
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public i O(Context context) {
        o.g(context, "context");
        i iVarO = super.O(context);
        Window window = iVarO.getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        return iVarO;
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenMaxHeightDialogFragment
    public int d0() {
        return ((Number) ((n) this.f145042v).getValue()).intValue();
    }
}
