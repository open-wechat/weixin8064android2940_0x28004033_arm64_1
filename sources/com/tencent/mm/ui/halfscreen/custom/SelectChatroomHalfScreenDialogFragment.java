package com.tencent.mm.ui.halfscreen.custom;

import android.content.Context;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l15.a;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/custom/SelectChatroomHalfScreenDialogFragment;", "Lcom/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment;", "Landroid/content/Context;", "activityContext", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SelectChatroomHalfScreenDialogFragment extends MMHalfScreenDialogFragment {

    /* renamed from: v, reason: collision with root package name */
    public final double f195686v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectChatroomHalfScreenDialogFragment(Context activityContext, a halfScreenParam) {
        super(activityContext, halfScreenParam);
        o.g(activityContext, "activityContext");
        o.g(halfScreenParam, "halfScreenParam");
        this.f195686v = getIntent().getDoubleExtra("INTENT_KEY_HALFSCREEN_HEIGHT_RATIO", 0.85d);
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public int T() {
        return (int) (Y() * this.f195686v);
    }
}
