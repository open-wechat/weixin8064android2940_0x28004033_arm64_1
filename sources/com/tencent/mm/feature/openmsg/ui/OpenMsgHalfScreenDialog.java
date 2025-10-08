package com.tencent.mm.feature.openmsg.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.ui.halfscreen.MMHalfScreenMaxHeightDialogFragment;
import j15.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l15.a;
import oh5.g;
import oh5.h;
import oh5.n;
import w60.f;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/feature/openmsg/ui/OpenMsgHalfScreenDialog;", "Lcom/tencent/mm/ui/halfscreen/MMHalfScreenMaxHeightDialogFragment;", "Landroid/content/Context;", "context", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "feature-openmsg_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class OpenMsgHalfScreenDialog extends MMHalfScreenMaxHeightDialogFragment {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f63374w = 0;

    /* renamed from: v, reason: collision with root package name */
    public final g f63375v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenMsgHalfScreenDialog(Context context, a halfScreenParam) {
        super(context, halfScreenParam);
        o.g(context, "context");
        o.g(halfScreenParam, "halfScreenParam");
        this.f63375v = h.a(new f(this, context));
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
        return ((Number) ((n) this.f63375v).getValue()).intValue();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        S().setBackgroundResource(R.color.f35331b);
    }
}
